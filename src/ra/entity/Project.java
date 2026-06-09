package ra.entity;

import java.time.LocalDate;
import java.util.Scanner;

public class Project {
    private String projectId;
    private String projectName;
    private LocalDate startDate;
    private LocalDate endDate;
    private Employee[] employees = new Employee[100];
    private int employeeCount = 0;
    private ProjectStatus status;

    public void inputData(Scanner scanner, Project[] projects, int projectIndex) {
        this.projectId = inputProjectId(scanner, projects, projectIndex);
        this.projectName = inputProjectName(scanner, projects, projectIndex);
        this.startDate = inputStartDate(scanner);
        this.endDate = inputEndDate(scanner, startDate);
        this.status = inputStatus(scanner);
    }

    public String inputProjectId(Scanner scanner, Project[] projects, int projectIndex) {
        while (true) {
            System.out.print("Enter project ID: ");
            String projectId = scanner.nextLine();

            if (!projectId.matches("^P\\w{4}$")) {
                System.err.println("Project ID must start with P and have 5 characters");
                continue;
            }

            boolean isDuplicate = false;
            for (int i = 0; i < projectIndex; i++) {
                if (projects[i].getProjectId().equalsIgnoreCase(projectId)) {
                    isDuplicate = true;
                    break;
                }
            }

            if (isDuplicate) {
                System.err.println("Project ID already exists");
            } else {
                return projectId;
            }
        }
    }

    public String inputProjectName(Scanner scanner, Project[] projects, int projectIndex) {
        while (true) {
            System.out.print("Enter project name: ");
            String projectName = scanner.nextLine();

            if (projectName.length() < 10 || projectName.length() > 50) {
                System.err.println("Project name must be from 10 to 50 characters");
                continue;
            }

            boolean isDuplicate = false;
            for (int i = 0; i < projectIndex; i++) {
                if (projects[i].getProjectName().equalsIgnoreCase(projectName)) {
                    isDuplicate = true;
                    break;
                }
            }

            if (isDuplicate) {
                System.err.println("Project name already exists");
            } else {
                return projectName;
            }
        }
    }

    public LocalDate inputStartDate(Scanner scanner) {
        while (true) {
            try {
                System.out.print("Enter start date yyyy-MM-dd: ");
                return LocalDate.parse(scanner.nextLine());
            } catch (Exception e) {
                System.err.println("Invalid date format");
            }
        }
    }

    public LocalDate inputEndDate(Scanner scanner, LocalDate startDate) {
        while (true) {
            try {
                System.out.print("Enter end date yyyy-MM-dd: ");
                LocalDate endDate = LocalDate.parse(scanner.nextLine());

                if (endDate.isBefore(startDate)) {
                    System.err.println("End date must be greater than or equal to start date");
                } else {
                    return endDate;
                }
            } catch (Exception e) {
                System.err.println("Invalid date format");
            }
        }
    }

    public ProjectStatus inputStatus(Scanner scanner) {
        while (true) {
            System.out.println("Choose status:");
            System.out.println("1. PLANNING");
            System.out.println("2. RUNNING");
            System.out.println("3. FINISHED");
            System.out.print("Enter number: ");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    return ProjectStatus.PLANNING;
                case 2:
                    return ProjectStatus.RUNNING;
                case 3:
                    return ProjectStatus.FINISHED;
                default:
                    System.err.println("Invalid choice");
            }
        }
    }

    public void addEmployee(Employee employee) {
        employees[employeeCount++] = employee;
    }

    public boolean hasEmployee() {
        return employeeCount > 0;
    }

    public void displayData() {
        System.out.println("Project ID: " + projectId);
        System.out.println("Project name: " + projectName);
        System.out.println("Start date: " + startDate);
        System.out.println("End date: " + endDate);
        System.out.println("Status: " + status);

        System.out.println("Employees:");
        if (employeeCount == 0) {
            System.out.println("No employee in this project");
        } else {
            for (int i = 0; i < employeeCount; i++) {
                employees[i].displayData();
                System.out.println("----------------");
            }
        }
    }

    public String getProjectId() {
        return projectId;
    }

    public void setProjectId(String projectId) {
        this.projectId = projectId;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public Employee[] getEmployees() {
        return employees;
    }

    public void setEmployees(Employee[] employees) {
        this.employees = employees;
    }

    public int getEmployeeCount() {
        return employeeCount;
    }

    public void setEmployeeCount(int employeeCount) {
        this.employeeCount = employeeCount;
    }

    public ProjectStatus getStatus() {
        return status;
    }

    public void setStatus(ProjectStatus status) {
        this.status = status;
    }
}
