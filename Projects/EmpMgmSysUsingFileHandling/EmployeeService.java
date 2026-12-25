import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeService {

    private final String FILE_NAME = "employees.txt";

    // Add Employee
    public void addEmployee(Employee employee) {

        if (searchEmployee(employee.getId()) != null) {
            System.out.println("Employee ID already exists!");
            return;
        }

        try (BufferedWriter bw = new BufferedWriter(
                new FileWriter(FILE_NAME, true))) {

            bw.write(employee.getId() + "," +
                    employee.getName() + "," +
                    employee.getDepartment() + "," +
                    employee.getSalary());

            bw.newLine();

            System.out.println("Employee added successfully!");

        } catch (IOException e) {
            System.out.println("Error while adding employee: " + e.getMessage());
        }
    }

    // View All Employees
    public void viewEmployees() {

        List<Employee> employees = loadEmployees();

        if (employees.isEmpty()) {
            System.out.println("No employee records found!");
            return;
        }

        System.out.println("\n------ Employee Records ------");

        for (Employee employee : employees) {
            System.out.println(employee);
        }
    }

    // Search Employee
    public Employee searchEmployee(int id) {

        List<Employee> employees = loadEmployees();

        for (Employee employee : employees) {

            if (employee.getId() == id) {
                return employee;
            }
        }

        return null;
    }

    // Update Employee
    public void updateEmployee(int id, String name,
                               String department, double salary) {

        List<Employee> employees = loadEmployees();
        boolean found = false;

        for (Employee employee : employees) {

            if (employee.getId() == id) {

                employee.setName(name);
                employee.setDepartment(department);
                employee.setSalary(salary);

                found = true;
                break;
            }
        }

        if (found) {
            saveEmployees(employees);
            System.out.println("Employee updated successfully!");
        } else {
            System.out.println("Employee not found!");
        }
    }

    // Delete Employee
    public void deleteEmployee(int id) {

        List<Employee> employees = loadEmployees();

        boolean removed = employees.removeIf(
                employee -> employee.getId() == id
        );

        if (removed) {
            saveEmployees(employees);
            System.out.println("Employee deleted successfully!");
        } else {
            System.out.println("Employee not found!");
        }
    }

    // Read Employee Records From File
    private List<Employee> loadEmployees() {

        List<Employee> employees = new ArrayList<>();

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return employees;
        }

        try (BufferedReader br = new BufferedReader(
                new FileReader(FILE_NAME))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length == 4) {

                    int id = Integer.parseInt(data[0]);
                    String name = data[1];
                    String department = data[2];
                    double salary = Double.parseDouble(data[3]);

                    employees.add(
                            new Employee(id, name, department, salary)
                    );
                }
            }

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error reading employee records: " + e.getMessage());
        }

        return employees;
    }

    // Save Updated Records Into File
    private void saveEmployees(List<Employee> employees) {

        try (BufferedWriter bw = new BufferedWriter(
                new FileWriter(FILE_NAME, false))) {

            for (Employee employee : employees) {

                bw.write(employee.getId() + "," +
                        employee.getName() + "," +
                        employee.getDepartment() + "," +
                        employee.getSalary());

                bw.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving employee records: " + e.getMessage());
        }
    }
}
