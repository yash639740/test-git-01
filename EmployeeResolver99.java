package streamapi;

import java.util.Arrays;
import java.util.List;

public class EmployeeResolver99 {
    public static void main(String[] args) {
        List<Employee99> employee99s =
                Arrays.asList(
                    new Employee99(1L, "Amit", 3000),
                    new Employee99(2L, "Sumit", 6000),
                    new Employee99(3L, "Shivam", 4000)
        );

        employee99s.sort((e1, e2) -> Double.compare(e1.getSalary(), e2.getSalary()));

        employee99s.forEach(System.out::println);
    }
}
