package homeworks.employee;

import homeworks.employee.exception.DuplicateEmployeeException;
import homeworks.employee.exception.EmployeeNotFoundException;

import java.util.Arrays;

public class EmployeeStorage {

    private Employee[] employees = new Employee[10];
    private int size = 0;

    public void add(Employee employee) throws DuplicateEmployeeException {

        for (int i = 0; i < size; i++) {
            if (employees[i].getEmployeeID().equals(employee.getEmployeeID())) {
                throw new DuplicateEmployeeException(
                        "Employee with ID " + employee.getEmployeeID() + " already exists."
                );
            }
        }

        if (size == employees.length) {
            employees = Arrays.copyOf(employees, employees.length + 10);
        }

        employees[size++] = employee;
    }

    public void printAll() {
        for (int i = 0; i < size; i++) {
            System.out.println(employees[i]);
            System.out.println("----------------");
        }
    }


    public Employee getById(String id) {
        for (int i = 0; i < size; i++) {
            if (employees[i].getEmployeeID().equals(id)) {
                return employees[i];
            }
        }
        return null;
    }

    public void printByCompanyName(String name) {
        boolean found = false;

        for (int i = 0; i < size; i++) {
            if (employees[i].getCompany().getName().equals(name)) {
                System.out.println(employees[i]);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Employees not found!");
        }
    }

    public void printByCompanyId(String id) {
        boolean found = false;

        for (int i = 0; i < size; i++) {
            if (employees[i].getCompany().getCompanyId().equals(id)) {
                System.out.println(employees[i]);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Employees not found!");
        }
    }

    public Employee searchEmployeeById(String id)
            throws EmployeeNotFoundException {

        for (int i = 0; i < size; i++) {
            if (employees[i].getEmployeeID().equals(id)) {
                return employees[i];
            }
        }

        throw new EmployeeNotFoundException(
                "Employee with ID " + id + " not found."
        );
    }

    public void searchEmployeeByStatus(EmployeeStatus status) {

        boolean found = false;

        for (int i = 0; i < size; i++) {

            if (employees[i].getStatus() == status) {

                if (!found) {
                    System.out.println("Employees with status " + status + ":");
                }

                System.out.println(
                        employees[i].getEmployeeID() + " - " +
                                employees[i].getName() + " " +
                                employees[i].getSurname()
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println("No employees found with status " + status + ".");
        }
    }

    public void searchByDepartment(Department department) {

        boolean found = false;

        for (int i = 0; i < size; i++) {

            if (employees[i].getDepartment() == department) {

                if (!found) {
                    System.out.println("Employees in " + department + ":");
                }

                System.out.println(
                        employees[i].getEmployeeID() + " - " +
                                employees[i].getName() + " " +
                                employees[i].getSurname()
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println("No employees found in department " + department + ".");
        }
    }
}
