package software.ulpgc.katas;

import software.ulpgc.katas.io.*;
import software.ulpgc.katas.model.Employee;
import software.ulpgc.katas.model.Gender;
import software.ulpgc.katas.model.GenderSummary;

import java.io.*;
import java.net.URI;
import java.util.List;
import java.util.Map;

public class Main {
    static void main(String[] args) {
        String source = args.length > 0 ? args[0] : "employees.tsv";
        try {
            List<Employee> employees = readerFor(source).readAll();
            Map<Gender, Long> summary = GenderSummary.countByGender(employees);
            SummaryWriter writer = new SummaryWriter();
            writer.write(summary, System.out);
            try (OutputStream file = new FileOutputStream("summary.txt")) {
                writer.write(summary, file);
            }
        } catch (IOException | IllegalArgumentException e) {
            System.err.println("Error con " + source + ": " + e.getMessage());
        }
    }

    private static EmployeeReader readerFor(String source) throws IOException {
        return source.startsWith("http")
                ? new UrlEmployeeReader(URI.create(source).toURL())
                : new FileEmployeeReader(new File(source));
    }
}