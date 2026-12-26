package software.ulpgc.katas.model;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GenderSummary {
    public static Map<Gender, Long> countByGender(List<Employee> employees) {
        return employees.stream().collect(Collectors.groupingBy(
                Employee::gender,
                () -> new EnumMap<>(Gender.class),
                Collectors.counting()));
    }
}