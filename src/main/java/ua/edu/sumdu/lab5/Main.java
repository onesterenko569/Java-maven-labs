package ua.edu.sumdu.lab5;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Драйвер-клас для демонстрації роботи з класом {@link Employee},
 * консольного меню та обробки винятків під час введення даних.
 */
public class Main {

    /**
     * Точка входу в програму. Запускає консольне меню керування списком працівників.
     *
     * @param args аргументи командного рядка
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Employee> employees = new ArrayList<>();
        boolean running = true;

        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    addEmployee(scanner, employees);
                    break;
                case "2":
                    printAllEmployees(employees);
                    break;
                case "3":
                    running = false;
                    System.out.println("Exiting program. Goodbye!");
                    break;
                default:
                    System.out.println("Error: invalid menu option. Please enter 1, 2, or 3.");
            }
        }

        scanner.close();
    }

    /**
     * Виводить пункти консольного меню у стандартний потік виведення.
     */
    private static void printMenu() {
        System.out.println("\n=== Employee Management Menu ===");
        System.out.println("1. Create a new employee");
        System.out.println("2. Display all employees");
        System.out.println("3. Exit");
        System.out.print("Select an option: ");
    }

    /**
     * Зчитує атрибути працівника з клавіатури, створює об'єкт {@link Employee}
     * та додає його до списку, обробляючи винятки валідації.
     *
     * @param scanner   об'єкт для зчитування даних з консолі
     * @param employees список працівників
     */
    private static void addEmployee(Scanner scanner, List<Employee> employees) {
        System.out.println("\n--- New Employee ---");
        try {
            String name = readNonEmptyString(scanner, "Enter full name: ");
            String position = readNonEmptyString(scanner, "Enter position: ");
            String department = readNonEmptyString(scanner, "Enter department: ");
            String email = readNonEmptyString(scanner, "Enter email: ");
            double salary = readDouble(scanner, "Enter salary: ");
            int experience = readInt(scanner, "Enter experience (years): ");

            Employee employee = new Employee(name, position, department, email, salary, experience);
            employees.add(employee);
            System.out.println("Employee successfully added!");
        } catch (IllegalArgumentException e) {
            System.out.println("Validation error: " + e.getMessage() + " Employee was not created.");
        }
    }

    /**
     * Виводить інформацію про всіх створених працівників у консоль.
     *
     * @param employees список працівників для виведення
     */
    private static void printAllEmployees(List<Employee> employees) {
        System.out.println("\n=== Employee List ===");
        if (employees.isEmpty()) {
            System.out.println("The list is currently empty.");
            return;
        }
        for (int i = 0; i < employees.size(); i++) {
            System.out.println((i + 1) + ". " + employees.get(i).toString());
        }
    }

    /**
     * Зчитує непорожній рядок з клавіатури.
     *
     * @param scanner об'єкт для зчитування даних
     * @param prompt  підказка користувачу
     * @return введений непорожній рядок
     */
    private static String readNonEmptyString(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Error: input cannot be empty. Try again.");
        }
    }

    /**
     * Зчитує дробове число типу {@code double} з обробкою нечислового введення.
     *
     * @param scanner об'єкт для зчитування даних
     * @param prompt  підказка користувачу
     * @return коректне число типу {@code double}
     */
    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Error: invalid number format. Try again.");
            }
        }
    }

    /**
     * Зчитує ціле число типу {@code int} з обробкою нечислового введення.
     *
     * @param scanner об'єкт для зчитування даних
     * @param prompt  підказка користувачу
     * @return коректне ціле число
     */
    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Error: invalid integer format. Try again.");
            }
        }
    }
}