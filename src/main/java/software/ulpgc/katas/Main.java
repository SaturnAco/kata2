package software.ulpgc.katas;

import software.ulpgc.katas.io.EmployeeReader;
import software.ulpgc.katas.io.UrlEmployeeReader;
import software.ulpgc.katas.model.Employee;

import java.io.*;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class Main {
    static void main() throws IOException {
        URL url = URI.create("https://raw.githubusercontent.com/sachin365123/CSV-files-for-Data-Science-and-Machine-Learning/refs/heads/main/Employee%20Dataset%20-%20TSV.txt").toURL();
        EmployeeReader reader = new UrlEmployeeReader(url);
        for (Employee employee : reader.readAll()) {
            System.out.println(employee);
        }
    }
}