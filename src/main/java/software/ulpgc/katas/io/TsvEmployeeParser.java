package software.ulpgc.katas.io;

import software.ulpgc.katas.model.Employee;
import software.ulpgc.katas.model.Gender;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class TsvEmployeeParser {
    public List<Employee> parse(InputStream is) throws IOException {
        try (Reader reader = new InputStreamReader(is, StandardCharsets.UTF_8)) {
            return loadFrom(reader.readAllLines());
        }
    }

    private List<Employee> loadFrom(List<String> lines) {
        List<Employee> list = new ArrayList<>();
        for (int i = 1; i < lines.size(); i++) {
            list.add(loadFrom(lines.get(i), i + 1));
        }
        return list;
    }

    private Employee loadFrom(String line, int number) {
        String[] fields = line.split("\t");
        if (fields.length < 6) {
            throw new IllegalArgumentException("Fila " + number + " incompleta");
        }
        return new Employee(fields[0], genderOf(fields[5]));
    }

    private Gender genderOf(String field) {
        return field.isEmpty() ? Gender.Unknown : Gender.valueOf(field);
    }
}