package software.ulpgc.katas;

import software.ulpgc.katas.io.SummaryWriter;
import software.ulpgc.katas.io.TsvEmployeeParser;
import software.ulpgc.katas.model.Employee;
import software.ulpgc.katas.model.GenderSummary;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class MemoryDemo {
    static void main() throws IOException {
        String ana = "Anaa\t30\t-\tR&D\tMasters\tFemale\n";
        String luis = "Luis\t40\t-\tSales\tMasters\tMale\n";
        String first = summaryOf("header\n" + ana + luis);
        String reordered = summaryOf("header\n" + luis + ana);
        System.out.print(first);
        System.out.println("Mismo resumen al reordenar: " + first.equals(reordered));
    }

    private static String summaryOf(String tsv) throws IOException {
        List<Employee> employees = new TsvEmployeeParser()
                .parse(new ByteArrayInputStream(tsv.getBytes(StandardCharsets.UTF_8)));
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        new SummaryWriter().write(GenderSummary.countByGender(employees), out);
        return out.toString(StandardCharsets.UTF_8);
    }
}