import com.employeestreams.model.Employee;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class App {
    public static void main(String[] args) {
        Supplier<List<Employee>> sample = App::sampleEmployees;
        List<Employee> employees = sample.get();

        Set<Integer> seenIds = new HashSet<>();
        Map<Integer, Employee> employeesById = new LinkedHashMap<>();
        for (Employee employee : employees) {
            employeesById.putIfAbsent(employee.getId(), employee);
        }
        List<Employee> uniqueEmployees = employeesById.values().stream().collect(Collectors.toList());

        int highestWithLoop = 0;
        for (Employee employee : uniqueEmployees) {
            if (employee.getSalary() > highestWithLoop) {
                highestWithLoop = employee.getSalary();
            }
        }

        int highestWithStream = uniqueEmployees.stream()
                .mapToInt(Employee::getSalary)
                .max()
                .orElse(0);
        System.out.println("Mayor sueldo con bucle: " + highestWithLoop);
        System.out.println("Mayor sueldo con Stream: " + highestWithStream);

        Map<String, List<Employee>> byDepartment = uniqueEmployees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, TreeMap::new, Collectors.toList()));
        System.out.println("Empleados por departamento: " + byDepartment);

        double average = uniqueEmployees.stream().mapToInt(Employee::getSalary).average().orElse(0);
        System.out.printf("Sueldo promedio: %.2f%n", average);

        // La segunda aparición del mismo ID indica un registro duplicado.
        Set<Integer> duplicates = new TreeSet<>();
        for (Employee employee : employees) {
            if (!seenIds.add(employee.getId())) {
                duplicates.add(employee.getId());
            }
        }
        Set<Integer> duplicateIdsWithStream = employees.stream()
                .collect(Collectors.groupingBy(Employee::getId, Collectors.counting()))
                .entrySet().stream()
                .filter(entry -> entry.getValue() > 1)
                .map(Map.Entry::getKey)
                .collect(Collectors.toCollection(TreeSet::new));
        System.out.println("IDs duplicados con bucle: " + duplicates);
        System.out.println("IDs duplicados con Stream: " + duplicateIdsWithStream);

        Function<Employee, String> name = Employee::getName;
        Map<Integer, String> namesById = uniqueEmployees.stream()
                .collect(Collectors.toMap(Employee::getId, name, (first, second) -> first, TreeMap::new));
        System.out.println("Nombres por ID: " + namesById);

        Predicate<Employee> earnsAtLeast30000 = employee -> employee.getSalary() >= 30000;
        Map<Boolean, List<Employee>> bySalary = uniqueEmployees.stream()
                .collect(Collectors.partitioningBy(earnsAtLeast30000));
        System.out.println("Sueldo de 30000 o más: " + bySalary.get(true));
        System.out.println("Sueldo menor a 30000: " + bySalary.get(false));

        Consumer<Employee> printEmployee = System.out::println;
        System.out.println("Cinco mayores sueldos:");
        uniqueEmployees.stream()
                .sorted(Comparator.comparingInt(Employee::getSalary).reversed())
                .limit(5)
                .forEach(printEmployee);
    }

    private static List<Employee> sampleEmployees() {
        Employee ana = new Employee(1, "Ana", "Desarrollo", 38000);
        return Arrays.asList(
                ana,
                new Employee(2, "Luis", "Soporte", 26000),
                new Employee(3, "Marta", "Desarrollo", 48000),
                new Employee(4, "Diego", "Ventas", 32000),
                new Employee(5, "Elena", "Soporte", 30000),
                new Employee(6, "Omar", "Ventas", 24000),
                ana);
    }
}
