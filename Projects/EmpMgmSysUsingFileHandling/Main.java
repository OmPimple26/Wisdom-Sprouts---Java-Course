import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EmployeeService service = new EmployeeService();

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("   EMPLOYEE MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");
            System.out.println("================================");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Employee Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();

                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();

                    Employee employee = new Employee(
                            id, name, department, salary
                    );

                    service.addEmployee(employee);

                    break;

                case 2:

                    service.viewEmployees();

                    break;

                case 3:

                    System.out.print("Enter Employee ID to search: ");
                    int searchId = sc.nextInt();

                    Employee searchedEmployee =
                            service.searchEmployee(searchId);

                    if (searchedEmployee != null) {
                        System.out.println("\nEmployee Found!");
                        System.out.println(searchedEmployee);
                    } else {
                        System.out.println("Employee not found!");
                    }

                    break;

                case 4:

                    System.out.print("Enter Employee ID to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter New Department: ");
                    String newDepartment = sc.nextLine();

                    System.out.print("Enter New Salary: ");
                    double newSalary = sc.nextDouble();

                    service.updateEmployee(
                            updateId,
                            newName,
                            newDepartment,
                            newSalary
                    );

                    break;

                case 5:

                    System.out.print("Enter Employee ID to delete: ");
                    int deleteId = sc.nextInt();

                    service.deleteEmployee(deleteId);

                    break;

                case 6:

                    System.out.println("Thank you for using Employee Management System!");

                    break;

                default:

                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}
