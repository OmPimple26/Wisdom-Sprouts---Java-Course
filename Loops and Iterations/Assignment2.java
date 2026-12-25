import java.util.Scanner;

public class Assignment2 {

    static Scanner sc = new Scanner(System.in);

    // 1. Even or Odd
    static void evenOdd() {
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num % 2 == 0) {
            System.out.println(num + " is Even");
        } else {
            System.out.println(num + " is Odd");
        }
    }

    // 2. Print Table
    static void printTable() {
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " x " + i + " = " + (num * i));
        }
    }

    // 3. Sum of Numbers
    static void sumNumbers() {
        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        int sum = num1 + num2;

        System.out.println("Sum = " + sum);
    }

    // 4. Grade System
    static void gradeSystem() {
        System.out.print("Enter your marks: ");
        int marks = sc.nextInt();

        if (marks < 0 || marks > 100) {
            System.out.println("Invalid Marks");
        } else if (marks >= 90) {
            System.out.println("Grade: A");
        } else if (marks >= 75) {
            System.out.println("Grade: B");
        } else if (marks >= 60) {
            System.out.println("Grade: C");
        } else if (marks >= 40) {
            System.out.println("Grade: D");
        } else {
            System.out.println("Grade: Fail");
        }
    }

    // 5. Greeting Method
    static void greeting() {
        System.out.print("Enter your name: ");
        String name = sc.next();

        System.out.println("Hello " + name + "! Welcome to Java Programming.");
    }

    // 6. Calculator using Switch
    static void calculator() {
        System.out.print("Enter first number: ");
        double num1 = sc.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble();

        System.out.println("Choose an operator: +, -, *, /");
        char operator = sc.next().charAt(0);

        switch (operator) {
            case '+':
                System.out.println("Result = " + (num1 + num2));
                break;

            case '-':
                System.out.println("Result = " + (num1 - num2));
                break;

            case '*':
                System.out.println("Result = " + (num1 * num2));
                break;

            case '/':
                if (num2 != 0) {
                    System.out.println("Result = " + (num1 / num2));
                } else {
                    System.out.println("Cannot divide by zero");
                }
                break;

            default:
                System.out.println("Invalid Operator");
        }
    }

    // Main Method
    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== JAVA BASIC PROGRAMS =====");
            System.out.println("1. Even or Odd");
            System.out.println("2. Print Table");
            System.out.println("3. Sum of Numbers");
            System.out.println("4. Grade System");
            System.out.println("5. Greeting Method");
            System.out.println("6. Calculator");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    evenOdd();
                    break;

                case 2:
                    printTable();
                    break;

                case 3:
                    sumNumbers();
                    break;

                case 4:
                    gradeSystem();
                    break;

                case 5:
                    greeting();
                    break;

                case 6:
                    calculator();
                    break;

                case 7:
                    System.out.println("Program Ended!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice! Try Again.");
            }
        }
    }
}
