package software.ulpgc.katas.io;

import software.ulpgc.katas.model.Employee;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;

public class FileEmployeeReader implements EmployeeReader {
    private final File file;

    public FileEmployeeReader(File file) {
        this.file = file;
    }

    @Override
    public List<Employee> readAll() throws IOException {
        return new TsvEmployeeParser().parse(new FileInputStream(file));
    }
}