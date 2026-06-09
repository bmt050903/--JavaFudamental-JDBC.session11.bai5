package ra.entity;

import java.util.Scanner;

public class Employee {
    private String employeeId;
    private String employeeName;
    private Role role;
    private double salary;

    public Employee() {
    }

    public Employee(String employeeId, String employeeName, Role role, double salary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.role = role;
        this.salary = salary;
    }

    public void inputData(Scanner sc, Employee[] employees, int index) {

    }

    public String inputEmployeeId(Scanner sc, Employee[] employees, int index) {
        while (true) {
            System.out.println("Nhập employee Id: ");
            String employeeId = sc.nextLine();

            if(!employeeId.matches("^E\\w{4}$")) {
                System.out.println("ID bắt phải bắt đầu là E và 5 kí tự");
                continue;
            }

            boolean isDuplicate = false;
            for (int i = 0; i < index; i++) {
                if (employees[i].getEmployeeId().equalsIgnoreCase(employeeId)) {
                    isDuplicate = true;
                    break;
                }
            }

            if (isDuplicate) {
                System.err.println("Employee ID already exists");
            } else {
                return employeeId;
            }
        }
    }

    public String inputEmployeeName(Scanner scanner) {
        while (true) {
            System.out.print("Enter employee name: ");
            String employeeName = scanner.nextLine();

            if (employeeName.length() >= 6 && employeeName.length() <= 30) {
                return employeeName;
            }

            System.err.println("Employee name must be from 6 to 30 characters");
        }
    }

    public Role inputEmployeeRole(Scanner scanner) {
        while (true) {
            System.out.println("Choose role:");
            System.out.println("1. DEV");
            System.out.println("2. TESTER");
            System.out.println("3. PM");
            System.out.println("4. BA");
            System.out.print("Enter number: ");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    return Role.DEV;
                case 2:
                    return Role.TESTER;
                case 3:
                    return Role.PM;
                case 4:
                    return Role.BA;
                default:
                    System.err.println("Invalid choice");
            }
        }
    }

    public double inputSalary(Scanner scanner) {
        while (true) {
            System.out.print("Enter salary: ");
            double salary = Double.parseDouble(scanner.nextLine());

            if (salary > 0) {
                return salary;
            }

            System.err.println("Salary must be greater than 0");
        }
    }

    public void displayData() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee name: " + employeeName);
        System.out.println("Role: " + role);
        System.out.println("Salary: " + salary);
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }




}
