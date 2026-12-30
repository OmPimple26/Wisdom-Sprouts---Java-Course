//package org.taskmanager;
//
//import org.taskmanager.config.DBConnection;
//import java.sql.Connection;
//
//public class Main {
//
//    public static void main(String[] args) {
//
//        try (Connection con = DBConnection.getConnection()) {
//
//            System.out.println("Database connected successfully!");
//
//        } catch (Exception e) {
//
//            System.out.println("Database connection failed!");
//            e.printStackTrace();
//        }
//    }
//}




package org.taskmanager;

import org.taskmanager.dao.TaskDAO;
import org.taskmanager.model.Task;
import org.taskmanager.model.TaskStatus;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static TaskDAO taskDAO = new TaskDAO();

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n========== TASK MANAGEMENT SYSTEM ==========");
            System.out.println("1. Add New Task");
            System.out.println("2. View All Tasks");
            System.out.println("3. Search Task By ID");
            System.out.println("4. Update Task");
            System.out.println("5. Delete Task");
            System.out.println("6. Exit");
            System.out.println("============================================");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number.");
                choice = 0;
                continue;
            }

            switch (choice) {
                case 1 -> addTask();
                case 2 -> viewAllTasks();
                case 3 -> searchTask();
                case 4 -> updateTask();
                case 5 -> deleteTask();
                case 6 -> System.out.println("Thank you!");
                default -> System.out.println("Invalid choice.");
            }

        } while (choice != 6);

        sc.close();
    }


    // ADD TASK
    public static void addTask() {

        System.out.println("\n----- ADD NEW TASK -----");

        Task task = readTaskDetails();

        if (task == null) {
            return;
        }

        if (taskDAO.addTask(task)) {
            System.out.println("Task added successfully!");
        } else {
            System.out.println("Unable to add task.");
        }
    }


    // VIEW ALL TASKS
    public static void viewAllTasks() {

        System.out.println("\n----- ALL TASKS -----");

        List<Task> tasks = taskDAO.getAllTasks();

        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }

        for (Task task : tasks) {
            displayTask(task);
        }
    }


    // SEARCH TASK
    public static void searchTask() {

        int id = readId();

        Task task = taskDAO.getTaskById(id);

        if (task != null) {
            displayTask(task);
        } else {
            System.out.println("Task not found.");
        }
    }


    // UPDATE TASK
    public static void updateTask() {

        int id = readId();

        Task existingTask = taskDAO.getTaskById(id);

        if (existingTask == null) {
            System.out.println("Task not found.");
            return;
        }

        System.out.println("Existing task:");
        displayTask(existingTask);

        System.out.println("\nEnter updated details:");

        Task updatedTask = readTaskDetails();

        if (updatedTask == null) {
            return;
        }

        if (taskDAO.updateTask(id, updatedTask)) {
            System.out.println("Task updated successfully!");
        } else {
            System.out.println("Unable to update task.");
        }
    }


    // DELETE TASK
    public static void deleteTask() {

        int id = readId();

        Task task = taskDAO.getTaskById(id);

        if (task == null) {
            System.out.println("Task not found.");
            return;
        }

        displayTask(task);

        System.out.print("Confirm delete? (yes/no): ");

        String confirm = sc.nextLine();

        if (confirm.equalsIgnoreCase("yes")) {

            if (taskDAO.deleteTask(id)) {
                System.out.println("Task deleted successfully!");
            } else {
                System.out.println("Unable to delete task.");
            }

        } else {
            System.out.println("Delete cancelled.");
        }
    }


    // READ TASK DETAILS
    public static Task readTaskDetails() {

        try {

            System.out.print("Enter task title: ");
            String title = sc.nextLine().trim();

            if (title.isEmpty()) {
                System.out.println("Title cannot be empty.");
                return null;
            }

            System.out.print("Enter description: ");
            String description = sc.nextLine();

            System.out.print("Enter start date (YYYY-MM-DD): ");
            LocalDate startDate = LocalDate.parse(sc.nextLine());

            System.out.print("Enter end date (YYYY-MM-DD): ");
            LocalDate endDate = LocalDate.parse(sc.nextLine());

            if (endDate.isBefore(startDate)) {
                System.out.println("End date cannot be before start date.");
                return null;
            }

            TaskStatus status = readStatus();

            return new Task(
                    title,
                    description,
                    startDate,
                    endDate,
                    status
            );

        } catch (Exception e) {
            System.out.println("Invalid input. Please check your dates.");
            return null;
        }
    }


    // READ STATUS
    public static TaskStatus readStatus() {

        while (true) {

            System.out.println("\nAvailable Status:");

            for (TaskStatus status : TaskStatus.values()) {
                System.out.println(status);
            }

            System.out.print("Enter status: ");

            String value = sc.nextLine().trim().toUpperCase();

            try {
                return TaskStatus.valueOf(value);

            } catch (IllegalArgumentException e) {
                System.out.println("Invalid status. Try again.");
            }
        }
    }


    // READ ID
    public static int readId() {

        while (true) {

            System.out.print("Enter task ID: ");

            try {

                int id = Integer.parseInt(sc.nextLine());

                if (id > 0) {
                    return id;
                }

            } catch (NumberFormatException e) {
                // Ask again.
            }

            System.out.println("Enter a valid positive ID.");
        }
    }


    // DISPLAY TASK
    public static void displayTask(Task task) {

        System.out.println("\n-----------------------------------");

        System.out.println("ID          : " + task.getId());
        System.out.println("Title       : " + task.getTitle());
        System.out.println("Description : " + task.getDescription());
        System.out.println("Start Date  : " + task.getStartDate());
        System.out.println("End Date    : " + task.getEndDate());
        System.out.println("Status      : " + task.getStatus());

        System.out.println("-----------------------------------");
    }
}