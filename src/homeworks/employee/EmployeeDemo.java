package homeworks.employee;

import java.util.InputMismatchException;
import java.util.Scanner;

import homeworks.employee.exception.CompanyNotFoundException;
import homeworks.employee.exception.DuplicateEmployeeException;
import homeworks.employee.exception.EmployeeNotFoundException;
import homeworks.employee.exception.InvalidSalaryException;


public class EmployeeDemo {

    private static Scanner scanner = new Scanner(System.in);

    private static EmployeeStorage employeeStorage = new EmployeeStorage();
    private static CompanyStorage companyStorage = new CompanyStorage();

    public static void main(String[] args) {

        boolean isRun = true;

        while (isRun) {

            System.out.println("========== EMPLOYEE MANAGEMENT ==========");

            System.out.println("0  - EXIT");
            System.out.println();
            System.out.println("1  - ADD EMPLOYEE");
            System.out.println("2  - PRINT ALL EMPLOYEES");
            System.out.println("3  - SEARCH EMPLOYEE BY ID");
            System.out.println("4  - SEARCH EMPLOYEES BY COMPANY NAME");
            System.out.println();
            System.out.println("5  - ADD COMPANY");
            System.out.println("6  - PRINT ALL COMPANIES");
            System.out.println("7  - SEARCH COMPANY BY ID");
            System.out.println("8  - PRINT EMPLOYEES BY COMPANY ID");
            System.out.println("9  - CHANGE EMPLOYEE COMPANY");
            System.out.println("10 - PRINT EMPLOYEE COMPANY");
            System.out.println();
            System.out.println("11 - CHANGE EMPLOYEE STATUS");
            System.out.println("12 - SEARCH EMPLOYEES BY STATUS");
            System.out.println("13 - SEARCH EMPLOYEES BY DEPARTMENT");
            System.out.println("14 - CHANGE EMPLOYEE SALARY");
            System.out.println("15 - PRINT AVAILABLE STATUSES");
            System.out.println("16 - PRINT AVAILABLE DEPARTMENTS");

            System.out.println();
            System.out.println("=========================================");

            System.out.print("Choose command: ");

            int command;

            try {
                command = scanner.nextInt();
                scanner.nextLine();

            } catch (InputMismatchException e) {
                System.out.println("Invalid command! Please enter a number.");
                scanner.nextLine();
                continue;
            }

            switch (command) {

                case 0:
                    isRun = false;
                    break;

                case 1:
                    addEmployee();
                    break;

                case 2:
                    employeeStorage.printAll();
                    break;

                case 3:
                    searchEmployee();
                    break;

                case 4:
                    System.out.print("Enter company name: ");
                    String companyName = scanner.nextLine();
                    employeeStorage.printByCompanyName(companyName);
                    break;

                case 5:
                    addCompany();
                    break;

                case 6:
                    companyStorage.printAll();
                    break;

                case 7:
                    searchCompany();
                    break;

                case 8:
                    System.out.print("Enter company ID: ");
                    String companyId = scanner.nextLine();
                    employeeStorage.printByCompanyId(companyId);
                    break;

                case 9:
                    changeEmployeeCompany();
                    break;

                case 10:
                    printEmployeeCompany();
                    break;
                case 11:
                    changeEmployeeStatus();
                    break;
                case 12:
                    searchEmployeesByStatus();
                    break;
                case 13:
                    searchEmployeesByDepartment();
                    break;
                case 14:
                    changeEmployeeSalary();
                    break;
                case 15:
                    printAvailableStatuses();
                    break;
                case 16:
                    printAvailableDepartments();
                    break;

                default:
                    System.out.println("Invalid command!");
            }
        }

        System.out.println("Program finished!");
    }

    private static void addCompany() {

        System.out.print("Enter company ID: ");
        String id = scanner.nextLine();

        System.out.print("Enter company name: ");
        String name = scanner.nextLine();

        System.out.print("Enter industry: ");
        String industry = scanner.nextLine();

        System.out.print("Enter country: ");
        String country = scanner.nextLine();

        Company company = new Company(id, name, industry, country);

        companyStorage.add(company);
    }

    private static void addEmployee() {

        System.out.print("Enter employee name: ");
        String name = scanner.nextLine();

        System.out.print("Enter employee surname: ");
        String surname = scanner.nextLine();

        System.out.print("Enter employee ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter employee salary: ");

        double salary;

        try {
            salary = scanner.nextDouble();
            scanner.nextLine();

        } catch (InputMismatchException e) {
            System.out.println("Invalid salary! Please enter a number.");
            scanner.nextLine();
            return;
        }

        System.out.print("Enter employee position: ");
        String position = scanner.nextLine();

        System.out.print("Enter company ID: ");
        String companyId = scanner.nextLine();

        Department department = inputDepartment();

        try {
            Company company = companyStorage.searchCompanyById(companyId);

            Employee employee = new Employee(
                    name, surname, id, salary, company, position, department
            );

            employeeStorage.add(employee);

            System.out.println("Employee successfully added!");

        } catch (CompanyNotFoundException e) {
            System.out.println("Error: " + e.getMessage());

        } catch (InvalidSalaryException e) {
            System.out.println("Error: " + e.getMessage());

        } catch (DuplicateEmployeeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void searchEmployee() {

        System.out.print("Enter employee ID: ");
        String id = scanner.nextLine();

        try {
            Employee employee = employeeStorage.searchEmployeeById(id);

            System.out.println("Employee found:");
            System.out.println(employee);

        } catch (EmployeeNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void searchCompany() {

        System.out.print("Enter company ID: ");
        String id = scanner.nextLine();

        try {
            Company company = companyStorage.searchCompanyById(id);

            System.out.println("Company found:");
            System.out.println(company);

        } catch (CompanyNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void changeEmployeeCompany() {

        System.out.print("Enter employee ID: ");
        String employeeId = scanner.nextLine();

        Employee employee = employeeStorage.getById(employeeId);

        if (employee == null) {
            System.out.println("Employee not found!");
            return;
        }

        System.out.println("Current company: " +
                employee.getCompany().getName());

        System.out.print("Enter new company ID: ");
        String companyId = scanner.nextLine();

        Company company = companyStorage.getById(companyId);

        if (company == null) {
            System.out.println("Company not found!");
            return;
        }

        employee.setCompany(company);

        System.out.println("Employee company successfully changed!");
        System.out.println("New company: " + employee.getCompany().getName());
    }

    private static void printEmployeeCompany() {

        System.out.print("Enter employee ID: ");
        String id = scanner.nextLine();

        Employee employee = employeeStorage.getById(id);

        if (employee == null) {
            System.out.println("Employee not found!");
            return;
        }

        System.out.println("Employee: " +
                employee.getName() + " " + employee.getSurname());

        System.out.println("Company information:");
        System.out.println(employee.getCompany());
    }

    private static void changeEmployeeStatus() {

        System.out.print("Enter employee ID: ");
        String id = scanner.nextLine();

        try {
            Employee employee = employeeStorage.searchEmployeeById(id);

            System.out.println("Current status: " + employee.getStatus());

            System.out.println("Enter new status:");
            String newStatus = scanner.nextLine();

            EmployeeStatus status = EmployeeStatus.valueOf(
                    newStatus.trim().toUpperCase()
            );

            employee.setStatus(status);

            System.out.println("Employee status successfully updated!");

        } catch (EmployeeNotFoundException e) {
            System.out.println("Error: " + e.getMessage());

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid status!");
        }
    }

    private static void searchEmployeesByStatus() {

        System.out.println("Enter status:");
        String statusName = scanner.nextLine();

        try {
            EmployeeStatus status = EmployeeStatus.valueOf(
                    statusName.trim().toUpperCase()
            );

            employeeStorage.searchEmployeeByStatus(status);

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid status!");
        }
    }

    private static void searchEmployeesByDepartment() {

        System.out.println("Enter department:");
        String departmentName = scanner.nextLine();

        try {
            Department department = Department.valueOf(
                    departmentName.trim().toUpperCase()
            );

            employeeStorage.searchByDepartment(department);

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid department: " + departmentName);
        }
    }

    private static void changeEmployeeSalary() {
        System.out.println("Enter employee ID:");
        String id = scanner.nextLine();

        try {
            Employee employee = employeeStorage.searchEmployeeById(id);

            System.out.println("Current salary: " + employee.getSalary());

            System.out.println("Enter new salary:");
            double newSalary = Double.parseDouble(scanner.nextLine());

            employee.setSalary(newSalary);

            System.out.println("Salary successfully updated.");

        } catch (EmployeeNotFoundException e) {
            System.out.println("Error: " + e.getMessage());

        } catch (InvalidSalaryException e) {
            System.out.println("Error: " + e.getMessage());

        } catch (NumberFormatException e) {
            System.out.println("Invalid salary! Please enter a number.");
        }
    }


    private static void printAvailableStatuses() {

        System.out.println("Available statuses:");

        for (EmployeeStatus status : EmployeeStatus.values()) {
            System.out.println(status);
        }
    }

    private static void printAvailableDepartments() {

        System.out.println("Available departments:");

        for (Department department : Department.values()) {
            System.out.println(department);
        }
    }

    private static Department inputDepartment() {

        while (true) {
            System.out.println("Enter department:");
            String departmentName = scanner.nextLine();

            try {
                return Department.valueOf(
                        departmentName.trim().toUpperCase()
                );

            } catch (IllegalArgumentException e) {
                System.out.println("Invalid department!");
                System.out.println("Available departments:");

                for (Department department : Department.values()) {
                    System.out.println(department);
                }

                System.out.println("Please enter a valid department.");
            }
        }
    }

}
