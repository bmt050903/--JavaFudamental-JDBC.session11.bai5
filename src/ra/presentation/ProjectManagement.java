package ra.presentation;

import ra.entity.Employee;
import ra.entity.Project;
import ra.entity.ProjectStatus;
import ra.entity.Role;

import java.util.Scanner;

public class ProjectManagement {
    private static Employee[] employees = new Employee[1000];
    private static Project[] projects = new Project[1000];

    private static Scanner sc = new Scanner(System.in);

    private static int employeeIndex = 0;
    private static int projectIndex = 0;

    public static void main(String[] args) {
        do {
            System.out.println("=========== QUAN LY DU AN ============");
            System.out.println("1. Quan ly nhan vien");
            System.out.println("2. Quan ly du an");
            System.out.println("3. Thoat");
            System.out.print("Moi lua chon: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    employeeMenu();
                    break;
                case 2:
                    projectMenu();
                    break;
                case 3:
                    System.exit(0);
                default:
                    System.err.println("Invalid choice");
            }
        } while (true);
    }

    public static void employeeMenu() {
        do {
            System.out.println("=========== QUAN LY NHAN VIEN ============");
            System.out.println("1. Them nhan vien");
            System.out.println("2. Hien thi danh sach");
            System.out.println("3. Cap nhat thong tin");
            System.out.println("4. Xoa nhan vien");
            System.out.println("5. Tim kiem nhan vien theo ten");
            System.out.println("6. Sap xep nhan vien theo luong giam dan");
            System.out.println("7. Thoat");
            System.out.print("Moi lua chon: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    addEmployee();
                    break;
                case 2:
                    displayEmployees();
                    break;
                case 3:
                    updateEmployee();
                    break;
                case 4:
                    deleteEmployee();
                    break;
                case 5:
                    searchEmployeeByName();
                    break;
                case 6:
                    sortEmployeeBySalaryDesc();
                    break;
                case 7:
                    return;
                default:
                    System.err.println("Invalid choice");
            }
        } while (true);
    }

    public static void projectMenu() {
        do {
            System.out.println("=========== QUAN LY DU AN ============");
            System.out.println("1. Them du an");
            System.out.println("2. Hien thi danh sach du an");
            System.out.println("3. Cap nhat thong tin du an");
            System.out.println("4. Xoa du an");
            System.out.println("5. Them nhan vien vao du an");
            System.out.println("6. Tim du an theo ten");
            System.out.println("7. Thong ke so luong nhan vien theo vai tro trong tung du an");
            System.out.println("8. Tim du an dang chay va gan ket thuc nhat");
            System.out.println("9. Thoat");
            System.out.print("Moi lua chon: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    addProject();
                    break;
                case 2:
                    displayProjects();
                    break;
                case 3:
                    updateProject();
                    break;
                case 4:
                    deleteProject();
                    break;
                case 5:
                    addEmployeeToProject();
                    break;
                case 6:
                    searchProjectByName();
                    break;
                case 7:
                    statisticRoleInProject();
                    break;
                case 8:
                    findRunningProjectNearestEndDate();
                    break;
                case 9:
                    return;
                default:
                    System.err.println("Invalid choice");
            }
        } while (true);
    }

    public static void addEmployee() {
        Employee employee = new Employee();
        employee.inputData(sc, employees, employeeIndex);
        employees[employeeIndex++] = employee;
        System.out.println("Them moi thanh cong");
    }

    public static void displayEmployees() {
        if (employeeIndex == 0) {
            System.err.println("Danh sach nhan vien rong");
            return;
        }

        for (int i = 0; i < employeeIndex; i++) {
            employees[i].displayData();
            System.out.println("----------------");
        }
    }

    public static int findEmployeeIndexById(String employeeId) {
        for (int i = 0; i < employeeIndex; i++) {
            if (employees[i].getEmployeeId().equalsIgnoreCase(employeeId)) {
                return i;
            }
        }
        return -1;
    }

    public static void updateEmployee() {
        System.out.print("Nhap ma nhan vien can cap nhat: ");
        String employeeId = sc.nextLine();

        int index = findEmployeeIndexById(employeeId);

        if (index == -1) {
            System.err.println("Khong tim thay nhan vien");
            return;
        }

        System.out.print("Nhap ten moi: ");
        employees[index].setEmployeeName(sc.nextLine());

        System.out.println("Nhap role moi:");
        System.out.println("1. DEV");
        System.out.println("2. TESTER");
        System.out.println("3. PM");
        System.out.println("4. BA");
        int roleChoice = Integer.parseInt(sc.nextLine());

        switch (roleChoice) {
            case 1:
                employees[index].setRole(Role.DEV);
                break;
            case 2:
                employees[index].setRole(Role.TESTER);
                break;
            case 3:
                employees[index].setRole(Role.PM);
                break;
            case 4:
                employees[index].setRole(Role.BA);
                break;
            default:
                System.err.println("Role khong hop le");
                return;
        }

        System.out.print("Nhap luong moi: ");
        double salary = Double.parseDouble(sc.nextLine());

        if (salary <= 0) {
            System.err.println("Luong phai lon hon 0");
            return;
        }

        employees[index].setSalary(salary);
        System.out.println("Cap nhat thanh cong");
    }

    public static void deleteEmployee() {
        System.out.print("Nhap ma nhan vien can xoa: ");
        String employeeId = sc.nextLine();

        int deleteIndex = findEmployeeIndexById(employeeId);

        if (deleteIndex == -1) {
            System.err.println("Khong tim thay nhan vien");
            return;
        }

        for (int i = deleteIndex; i < employeeIndex - 1; i++) {
            employees[i] = employees[i + 1];
        }

        employees[--employeeIndex] = null;
        System.out.println("Xoa thanh cong");
    }

    public static void searchEmployeeByName() {
        System.out.print("Nhap ten can tim: ");
        String keyword = sc.nextLine();

        boolean found = false;

        for (int i = 0; i < employeeIndex; i++) {
            if (employees[i].getEmployeeName().toLowerCase().contains(keyword.toLowerCase())) {
                employees[i].displayData();
                System.out.println("----------------");
                found = true;
            }
        }

        if (!found) {
            System.err.println("Khong tim thay nhan vien");
        }
    }

    public static void sortEmployeeBySalaryDesc() {
        for (int i = 0; i < employeeIndex - 1; i++) {
            for (int j = 0; j < employeeIndex - 1 - i; j++) {
                if (employees[j].getSalary() < employees[j + 1].getSalary()) {
                    Employee temp = employees[j];
                    employees[j] = employees[j + 1];
                    employees[j + 1] = temp;
                }
            }
        }

        System.out.println("Sap xep thanh cong");
        displayEmployees();
    }

    public static void addProject() {
        Project project = new Project();
        project.inputData(sc, projects, projectIndex);
        projects[projectIndex++] = project;
        System.out.println("Them du an thanh cong");
    }

    public static void displayProjects() {
        if (projectIndex == 0) {
            System.err.println("Danh sach du an rong");
            return;
        }

        for (int i = 0; i < projectIndex; i++) {
            projects[i].displayData();
            System.out.println("================");
        }
    }

    public static int findProjectIndexById(String projectId) {
        for (int i = 0; i < projectIndex; i++) {
            if (projects[i].getProjectId().equalsIgnoreCase(projectId)) {
                return i;
            }
        }
        return -1;
    }

    public static void updateProject() {
        System.out.print("Nhap ma du an can cap nhat: ");
        String projectId = sc.nextLine();

        int index = findProjectIndexById(projectId);

        if (index == -1) {
            System.err.println("Khong tim thay du an");
            return;
        }

        System.out.print("Nhap ten du an moi: ");
        projects[index].setProjectName(sc.nextLine());

        System.out.println("Nhap trang thai moi:");
        System.out.println("1. PLANNING");
        System.out.println("2. RUNNING");
        System.out.println("3. FINISHED");

        int choice = Integer.parseInt(sc.nextLine());

        switch (choice) {
            case 1:
                projects[index].setStatus(ProjectStatus.PLANNING);
                break;
            case 2:
                projects[index].setStatus(ProjectStatus.RUNNING);
                break;
            case 3:
                projects[index].setStatus(ProjectStatus.FINISHED);
                break;
            default:
                System.err.println("Trang thai khong hop le");
                return;
        }

        System.out.println("Cap nhat du an thanh cong");
    }

    public static void deleteProject() {
        System.out.print("Nhap ma du an can xoa: ");
        String projectId = sc.nextLine();

        int deleteIndex = findProjectIndexById(projectId);

        if (deleteIndex == -1) {
            System.err.println("Khong tim thay du an");
            return;
        }

        if (projects[deleteIndex].hasEmployee()) {
            System.err.println("Khong duoc xoa vi du an dang co nhan vien tham gia");
            return;
        }

        for (int i = deleteIndex; i < projectIndex - 1; i++) {
            projects[i] = projects[i + 1];
        }

        projects[--projectIndex] = null;
        System.out.println("Xoa du an thanh cong");
    }

    public static void addEmployeeToProject() {
        System.out.print("Nhap ma du an: ");
        String projectId = sc.nextLine();

        int projectPosition = findProjectIndexById(projectId);

        if (projectPosition == -1) {
            System.err.println("Khong tim thay du an");
            return;
        }

        System.out.print("Nhap ma nhan vien: ");
        String employeeId = sc.nextLine();

        int employeePosition = findEmployeeIndexById(employeeId);

        if (employeePosition == -1) {
            System.err.println("Khong tim thay nhan vien");
            return;
        }

        projects[projectPosition].addEmployee(employees[employeePosition]);
        System.out.println("Them nhan vien vao du an thanh cong");
    }

    public static void searchProjectByName() {
        System.out.print("Nhap ten du an can tim: ");
        String keyword = sc.nextLine();

        boolean found = false;

        for (int i = 0; i < projectIndex; i++) {
            if (projects[i].getProjectName().toLowerCase().contains(keyword.toLowerCase())) {
                projects[i].displayData();
                found = true;
            }
        }

        if (!found) {
            System.err.println("Khong tim thay du an");
        }
    }

    public static void statisticRoleInProject() {
        for (int i = 0; i < projectIndex; i++) {
            Project project = projects[i];

            int dev = 0;
            int tester = 0;
            int pm = 0;
            int ba = 0;

            Employee[] projectEmployees = project.getEmployees();

            for (int j = 0; j < project.getEmployeeCount(); j++) {
                if (projectEmployees[j].getRole() == Role.DEV) {
                    dev++;
                } else if (projectEmployees[j].getRole() == Role.TESTER) {
                    tester++;
                } else if (projectEmployees[j].getRole() == Role.PM) {
                    pm++;
                } else if (projectEmployees[j].getRole() == Role.BA) {
                    ba++;
                }
            }

            System.out.println("Project: " + project.getProjectName());
            System.out.println("DEV: " + dev);
            System.out.println("TESTER: " + tester);
            System.out.println("PM: " + pm);
            System.out.println("BA: " + ba);
            System.out.println("----------------");
        }
    }

    public static void findRunningProjectNearestEndDate() {
        Project nearestProject = null;

        for (int i = 0; i < projectIndex; i++) {
            if (projects[i].getStatus() == ProjectStatus.RUNNING) {
                if (nearestProject == null || projects[i].getEndDate().isBefore(nearestProject.getEndDate())) {
                    nearestProject = projects[i];
                }
            }
        }

        if (nearestProject == null) {
            System.err.println("Khong co du an nao dang chay");
        } else {
            System.out.println("Du an dang chay gan ket thuc nhat:");
            nearestProject.displayData();
        }
    }
}
