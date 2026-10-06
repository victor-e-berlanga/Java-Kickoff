package com.employeemanagement.service;
import com.employeemanagement.model.Employee;

import java.util.ArrayList;
import java.util.List;

public class EmployeeManagement {
    private List<Employee> employees;

    public EmployeeManagement() {
        employees = new ArrayList<>();
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public boolean removeEmployee(int id) {
        
        for(int i = 0 ; i < employees.size() ; i++) {
            if(employees.get(i).getId() == id) {
                employees.remove(i);
                return true;
            }
        }
        
        return false;
    }

    public Employee findEmployee(int id) {
        for(int i = 0 ; i < employees.size() ; i++) {
            Employee employee = employees.get(i);
            if(employee.getId() == id) {
                return employee;
            }
        }

        return null;
    }

    public List<Employee> findByDepartment(String department) {
        List<Employee> employeesFound = new ArrayList<>();

        
        for(int i = 0 ; i < employees.size() ; i++) {
            Employee employee = employees.get(i);
            if(employee.getDepartment().equals(department)) {
                employeesFound.add(employee);
            }
        }

        return employeesFound;
    }

    public double calculateAverageSalary() {
        if(employees.size() == 0) {
            return 0.0;
        }

        double sum = 0.0;

        for(Employee employee : employees) {
            sum += employee.getSalary();
        }
        
        return sum / employees.size();
    }

}
