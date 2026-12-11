
package com.dec9;

import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;

// Custom Exception Classes

class EmployeeNotFoundException extends Exception {
    public EmployeeNotFoundException(String message) {
        super(message);
    }
}

class DuplicateEmployeeException extends Exception {
    public DuplicateEmployeeException(String message) {
        super(message);
    }
}

class InvalidSalaryException extends Exception {
    public InvalidSalaryException(String message) {
        super(message);
    }
}

class InvalidEmployeeIdException extends Exception {
    public InvalidEmployeeIdException(String message) {
        super(message);
    }
}

// Employee Class

class Employee {

    int empId;
    String empName;
    String department;
    double salary;

    // Parameterized Constructor
    Employee(int empId, String empName,
             String department, double salary) {

        this.empId = empId;
        this.empName = empName;
        this.department = department;
        this.salary = salary;
    }

    // Display Employee Details
    void display() {

        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Name: " + empName);
        System.out.println("Department: " + department);
        System.out.println("Salary: " + salary);
        System.out.println("------------------------");
    }
}

// Main Class

public class EmployeeManagement {

    static HashMap<Integer, Employee> employees =
            new HashMap<>();

    static Scanner sc = new Scanner(System.in);

    // Add Employee
    static void addEmployee() throws DuplicateEmployeeException,
            InvalidSalaryException, InvalidEmployeeIdException {

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (id <= 0) {
            throw new InvalidEmployeeIdException("Employee ID must be greater than zero!");
        }

        if (employees.containsKey(id)) {
            throw new DuplicateEmployeeException("Employee ID already exists!");
        }

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();

        if (salary <= 0) {
            throw new InvalidSalaryException("Salary must be greater than zero!");
        }

        Employee e = new Employee(id, name, department, salary);

        employees.put(id, e);

        System.out.println("Employee added successfully!");
    }

    // Display All Employees
    static void displayEmployees() {

        if (employees.isEmpty()) {
            System.out.println("No employees available!");
            return;
        }

        for (Map.Entry<Integer, Employee> entry :
                employees.entrySet()) {
            entry.getValue().display();
        }
    }

    // Search Employee
    static void searchEmployee() throws EmployeeNotFoundException {

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        if (!employees.containsKey(id)) {
            throw new EmployeeNotFoundException(
                    "Employee not found!");
        }

        employees.get(id).display();
    }

    // Update Employee
    static void updateEmployee() throws EmployeeNotFoundException,
            InvalidSalaryException {

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (!employees.containsKey(id)) {
            throw new EmployeeNotFoundException(
                    "Employee not found!");
        }

        Employee e = employees.get(id);

        System.out.print("Enter New Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter New Department: ");
        String department = sc.nextLine();

        System.out.print("Enter New Salary: ");
        double salary = sc.nextDouble();

        if (salary <= 0) {
            throw new InvalidSalaryException(
                    "Invalid salary! Salary must be greater than zero.");
        }

        e.empName = name;
        e.department = department;
        e.salary = salary;

        System.out.println("Employee updated successfully!");
    }

    // Delete Employee
    static void deleteEmployee() throws EmployeeNotFoundException {

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        if (!employees.containsKey(id)) {
            throw new EmployeeNotFoundException("Employee not found!");
        }

        employees.remove(id);

        System.out.println("Employee deleted successfully!");
    }

    

    // Main Method
    public static void main(String[] args) {

        int choice = 0;

        do {

            choice = 0;

            try {

                System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");

                System.out.println("1. Add Employee");
                System.out.println("2. Display All Employees");
                System.out.println("3. Search Employee");
                System.out.println("4. Update Employee");
                System.out.println("5. Delete Employee");
                System.out.println("6. Exit");

                System.out.print("Enter Choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:addEmployee();
                        break;

                    case 2:displayEmployees();
                        break;

                    case 3:searchEmployee();
                        break;

                    case 4:updateEmployee();
                        break;

                    case 5:deleteEmployee();
                        break;

                    case 6:System.out.println("Thank You!");
                        break;

                    default:System.out.println("Invalid Choice!");
                    	break;
                }

            }

            catch (EmployeeNotFoundException |
                   DuplicateEmployeeException |
                   InvalidSalaryException |
                   InvalidEmployeeIdException e) {

                System.out.println("Error: " + e.getMessage());

            }

            catch (InputMismatchException e) {

                System.out.println("Please enter valid input!");
                sc.nextLine();

            }

            catch (Exception e) {

                System.out.println("Error: " + e.getMessage());
                sc.nextLine();
            }

        } while (choice != 6);

        sc.close();
    }
   }