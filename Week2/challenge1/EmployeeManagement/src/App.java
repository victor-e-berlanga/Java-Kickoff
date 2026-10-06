import com.employeemanagement.model.Employee;
import com.employeemanagement.service.EmployeeManagement;

import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {
        
        EmployeeManagement employeeManagement = new EmployeeManagement();
        
        employeeManagement.addEmployee(new Employee(0, "Victor", 7000, "Backend"));
        employeeManagement.addEmployee(new Employee(1, "Juan", 8000, "QA"));
        employeeManagement.addEmployee(new Employee(2, "Leonardo", 10000, "QA"));
        employeeManagement.addEmployee(new Employee(4, "Victor", 7000, "Backend"));

        IO.println("Initial employee list: ");
        for(Employee employee : employeeManagement.getEmployees()) {
            IO.println(employee.toString());
        }
        IO.println();

        IO.println("Removing duplicate employee: ");
        IO.println(employeeManagement.removeEmployee(4));
        IO.println();
        IO.println("Finding removed employee (id = 4): ");
        IO.println(employeeManagement.findEmployee(4));
        IO.println();
        IO.println("Finding existing employee (id = 0): ");
        IO.println(employeeManagement.findEmployee(0));
        IO.println();
        
        List<Employee> employeeByDepartment = employeeManagement.findByDepartment("QA");
        IO.println("Filtered employee list by QA: ");
        for(Employee employee : employeeByDepartment) {
            IO.println(employee.toString());
        }
        IO.println();
        
        IO.println("Average salary: ");
        IO.println(employeeManagement.calculateAverageSalary());


    }
}
