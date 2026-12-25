import java.util.Scanner;

public class Assignment1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 1. Check Positive, Negative or Zero
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num > 0) {
            System.out.println("Positive Number");
        } else if (num < 0) {
            System.out.println("Negative Number");
        } else {
            System.out.println("Zero");
        }


        // 2. Check Even or Odd
        System.out.print("\nEnter a number: ");
        num = sc.nextInt();

        if (num % 2 == 0) {
            System.out.println("Even Number");
        } else {
            System.out.println("Odd Number");
        }


        // 3. Find Greater Between Two Numbers
        System.out.print("\nEnter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        if (a > b) {
            System.out.println(a + " is greater");
        } else if (b > a) {
            System.out.println(b + " is greater");
        } else {
            System.out.println("Both numbers are equal");
        }


        // 4. Check Voting Eligibility
        System.out.print("\nEnter your age: ");
        int age = sc.nextInt();

        if (age >= 18) {
            System.out.println("Eligible for voting");
        } else {
            System.out.println("Not eligible for voting");
        }


        // 5. Check Pass or Fail
        System.out.print("\nEnter your marks: ");
        int marks = sc.nextInt();

        if (marks >= 35) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }


        // 6. Check Leap Year
        System.out.print("\nEnter a year: ");
        int year = sc.nextInt();

        if ((year % 400 == 0) ||
                (year % 4 == 0 && year % 100 != 0)) {
            System.out.println("Leap Year");
        } else {
            System.out.println("Not a Leap Year");
        }


        // 7. Find Greatest Among Three Numbers
        System.out.print("\nEnter first number: ");
        a = sc.nextInt();

        System.out.print("Enter second number: ");
        b = sc.nextInt();

        System.out.print("Enter third number: ");
        int c = sc.nextInt();

        if (a >= b && a >= c) {
            System.out.println(a + " is greatest");
        } else if (b >= a && b >= c) {
            System.out.println(b + " is greatest");
        } else {
            System.out.println(c + " is greatest");
        }


        // 8. Display Grade Based on Marks
        System.out.print("\nEnter your marks: ");
        marks = sc.nextInt();

        if (marks >= 90 && marks <= 100) {
            System.out.println("Grade A");
        } else if (marks >= 75 && marks < 90) {
            System.out.println("Grade B");
        } else if (marks >= 60 && marks < 75) {
            System.out.println("Grade C");
        } else if (marks >= 35 && marks < 60) {
            System.out.println("Grade D");
        } else if (marks >= 0 && marks < 35) {
            System.out.println("Fail");
        } else {
            System.out.println("Invalid Marks");
        }


        // 9. Check Vowel or Consonant
        System.out.print("\nEnter a character: ");
        char ch = sc.next().charAt(0);

        if (Character.isLetter(ch)) {
            ch = Character.toLowerCase(ch);

            if (ch == 'a' || ch == 'e' || ch == 'i' ||
                    ch == 'o' || ch == 'u') {
                System.out.println("Vowel");
            } else {
                System.out.println("Consonant");
            }
        } else {
            System.out.println("Invalid Character");
        }


        // 10. Divisible by Both 5 and 11
        System.out.print("\nEnter a number: ");
        num = sc.nextInt();

        if (num % 5 == 0 && num % 11 == 0) {
            System.out.println("Divisible by both 5 and 11");
        } else {
            System.out.println("Not divisible by both 5 and 11");
        }


        // 11. Check Loan Availability
        System.out.print("\nEnter your age: ");
        age = sc.nextInt();

        System.out.print("Enter your salary: ");
        double salary = sc.nextDouble();

        if (age >= 21 && age <= 60 && salary >= 25000) {
            System.out.println("Eligible for Loan");
        } else {
            System.out.println("Not Eligible for Loan");
        }


        // 12. Calculator Using Switch
        System.out.print("\nEnter first number: ");
        double n1 = sc.nextDouble();

        System.out.print("Enter operator (+, -, *, /): ");
        char operator = sc.next().charAt(0);

        System.out.print("Enter second number: ");
        double n2 = sc.nextDouble();

        switch (operator) {
            case '+':
                System.out.println("Result: " + (n1 + n2));
                break;

            case '-':
                System.out.println("Result: " + (n1 - n2));
                break;

            case '*':
                System.out.println("Result: " + (n1 * n2));
                break;

            case '/':
                if (n2 != 0) {
                    System.out.println("Result: " + (n1 / n2));
                } else {
                    System.out.println("Cannot divide by zero");
                }
                break;

            default:
                System.out.println("Invalid Operator");
        }


        // 13. Display Days in a Month
        System.out.print("\nEnter month number (1-12): ");
        int month = sc.nextInt();

        switch (month) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                System.out.println("31 Days");
                break;

            case 4:
            case 6:
            case 9:
            case 11:
                System.out.println("30 Days");
                break;

            case 2:
                System.out.println("28 Days");
                break;

            default:
                System.out.println("Invalid Month Number");
        }


        // 14. Electricity Consumption Category
        System.out.print("\nEnter electricity units: ");
        int units = sc.nextInt();

        if (units >= 0 && units <= 100) {
            System.out.println("Low Consumption");
        } else if (units <= 300 && units > 100) {
            System.out.println("Medium Consumption");
        } else if (units > 300) {
            System.out.println("High Consumption");
        } else {
            System.out.println("Invalid Units");
        }


        // 15. Validate Login Credentials
        System.out.print("\nEnter username: ");
        String username = sc.next();

        System.out.print("Enter password: ");
        String password = sc.next();

        String correctUsername = "admin";
        String correctPassword = "12345";

        if (username.equals(correctUsername) &&
                password.equals(correctPassword)) {
            System.out.println("Login Successful");
        } else {
            System.out.println("Invalid Username or Password");
        }


        // 16. ATM Withdrawal Eligibility
        int correctPin = 1234;
        double balance = 10000;

        System.out.print("\nEnter ATM PIN: ");
        int pin = sc.nextInt();

        if (pin == correctPin) {

            System.out.print("Enter withdrawal amount: ");
            double amount = sc.nextDouble();

            if (amount > 0) {

                if (amount <= balance) {
                    balance = balance - amount;

                    System.out.println("Withdrawal Successful");
                    System.out.println("Remaining Balance: Rs. " + balance);

                } else {
                    System.out.println("Insufficient Balance");
                }

            } else {
                System.out.println("Withdrawal amount must be positive");
            }

        } else {
            System.out.println("Incorrect PIN");
        }


        // 17. Online Shopping Discount

        System.out.print("\nEnter total bill amount: ");
        double bill = sc.nextDouble();

        double discount = 0;

        if (bill < 0) {
            System.out.println("Invalid Bill Amount");
        } else {

            if (bill < 1000) {
                discount = 0;
            } else if (bill < 5000) {
                discount = 5;
            } else if (bill < 10000) {
                discount = 10;
            } else {
                discount = 15;
            }

            double discountAmount = bill * discount / 100;
            double finalAmount = bill - discountAmount;

            System.out.println("Bill Amount: Rs. " + bill);
            System.out.println("Discount: " + discount + "%");
            System.out.println("Discount Amount: Rs. " + discountAmount);
            System.out.println("Final Amount: Rs. " + finalAmount);
        }


        // 18. Movie Ticket Pricing

        System.out.print("\nEnter your age: ");
        int age1 = sc.nextInt();

        if (age1 < 0) {
            System.out.println("Invalid Age");
        } else if (age1 < 5) {
            System.out.println("Movie Ticket is FREE");
            System.out.println("Ticket Price: Rs. 0");
        } else if (age1 <= 12) {
            System.out.println("Ticket Price: Rs. 100");
        } else if (age1 <= 59) {
            System.out.println("Ticket Price: Rs. 200");
        } else {
            System.out.println("Ticket Price: Rs. 120");
        }


        // 19. Parking Fee Calculator

        System.out.print("\nEnter parking hours: ");
        int hours = sc.nextInt();

        if (hours <= 0) {
            System.out.println("Invalid Parking Hours");
        } else if (hours <= 2) {
            System.out.println("Parking Fee: Rs. 30");
        } else if (hours <= 5) {
            System.out.println("Parking Fee: Rs. 60");
        } else {
            System.out.println("Parking Fee: Rs. 100");
        }


        // 20. Employee Performance Evaluation

        System.out.print("\nEnter employee performance score: ");
        int score = sc.nextInt();

        if (score < 0 || score > 100) {
            System.out.println("Invalid Performance Score");
        } else if (score >= 90) {
            System.out.println("Performance: Excellent");
        } else if (score >= 75) {
            System.out.println("Performance: Very Good");
        } else if (score >= 60) {
            System.out.println("Performance: Good");
        } else if (score >= 40) {
            System.out.println("Performance: Average");
        } else {
            System.out.println("Performance: Needs Improvement");
        }

    }
}
