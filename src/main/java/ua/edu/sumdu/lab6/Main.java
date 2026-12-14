package ua.edu.sumdu.lab6;

import java.util.List;
import java.util.Scanner;

/**
 * Драйвер-клас для демонстрації роботи зі статичними членами класу {@link Employee},
 * конструктором копіювання, перерахуванням {@link Department} та агрегацією у {@link Company}.
 */
public class Main {

    /**
     * Точка входу в програму. Виводить інформаційну шапку та запускає консольне меню.
     *
     * @param args аргументи командного рядка
     */
    public static void main(String[] args) {
        printHeader();

        Scanner scanner = new Scanner(System.in);
        String companyName = readNonEmptyString(scanner, "Enter company name: ");
        Company company = new Company(companyName);

        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    handleAddEmployee(scanner, company);
                    break;
                case "2":
                    handleCopyEmployee(scanner, company);
                    break;
                case "3":
                    System.out.println("\n=== Company Information ===");
                    System.out.println(company.toString());
                    break;
                case "4":
                    System.out.println("\n=== Static Counter Statistics ===");
                    System.out.println("Total Employee instances created (static): " + Employee.getEmployeeCount());
                    System.out.println("Employees currently in " + company.getName() + ": " + company.getCompanySize());
                    break;
                case "5":
                    running = false;
                    System.out.println("Exiting program. Goodbye!");
                    break;
                default:
                    System.out.println("Error: invalid menu option. Please enter a number from 1 to 5.");
            }
        }

        scanner.close();
    }

    /**
     * Виводить інформаційну шапку програми у консоль.
     */
    private static void printHeader() {
        System.out.println("====================================================");
        System.out.println("Practical Work #6 | Variant 4");
        System.out.println("Topic: Static Members, Aggregation, Enum, Copy Constructor");
        System.out.println("Student: Oleksandr Nesterenko, Group IN-41/1");
        System.out.println("====================================================");
    }

    /**
     * Виводить пункти консольного меню у консоль.
     */
    private static void printMenu() {
        System.out.println("\n=== Company & Employee Management Menu ===");
        System.out.println("1. Add a new employee");
        System.out.println("2. Copy an existing employee (copy constructor)");
        System.out.println("3. Display company and all employees");
        System.out.println("4. Show total created Employee objects (static counter)");
        System.out.println("5. Exit");
        System.out.print("Select an option: ");
    }

    /**
     * Зчитує дані працівника з клавіатури, створює об'єкт {@link Employee}
     * та додає його до агрегованого списку компанії.
     *
     * @param scanner об'єкт для зчитування даних з консолі
     * @param company об'єкт компанії
     */
    private static void handleAddEmployee(Scanner scanner, Company company) {
        System.out.println("\n--- Add New Employee ---");
        try {
            String name = readNonEmptyString(scanner, "Enter full name: ");
            String position = readNonEmptyString(scanner, "Enter position: ");
            Department department = readDepartment(scanner);
            String email = readNonEmptyString(scanner, "Enter email: ");
            double salary = readDouble(scanner, "Enter salary: ");
            int experience = readInt(scanner, "Enter experience (years): ");

            Employee employee = new Employee(name, position, department, email, salary, experience);
            company.addEmployee(employee);
            System.out.println("Employee added! Total Employee instances created: " + Employee.getEmployeeCount());
        } catch (IllegalArgumentException e) {
            System.out.println("Validation error: " + e.getMessage() + " Employee was not created.");
        }
    }

    /**
     * Демонструє роботу конструктора копіювання, створюючи дублікат обраного працівника.
     *
     * @param scanner об'єкт для зчитування даних з консолі
     * @param company об'єкт компанії
     */
    private static void handleCopyEmployee(Scanner scanner, Company company) {
        List<Employee> list = company.getEmployees();
        if (list.isEmpty()) {
            System.out.println("Error: no employees in the company to copy.");
            return;
        }

        System.out.println("\n--- Copy Existing Employee ---");
        for (int i = 0; i < list.size(); i++) {
            System.out.println((i + 1) + ". " + list.get(i).toString());
        }

        int number = readInt(scanner, "Enter employee number to copy (1-" + list.size() + "): ");
        try {
            Employee copied = company.duplicateEmployee(number - 1);
            System.out.println("Copied employee added: " + copied.toString());
            System.out.println("Total Employee instances created: " + Employee.getEmployeeCount());
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: employee number out of range.");
        }
    }

    /**
     * Пропонує користувачу обрати відділ із фіксованого переліку {@link Department}.
     *
     * @param scanner об'єкт для зчитування даних з консолі
     * @return обраний елемент перерахування {@link Department}
     */
    private static Department readDepartment(Scanner scanner) {
        Department[] departments = Department.values();
        while (true) {
            System.out.println("Available departments:");
            for (int i = 0; i < departments.length; i++) {
                System.out.println("  " + (i + 1) + ". " + departments[i].name() + " (" + departments[i].getTitle() + ")");
            }
            int choice = readInt(scanner, "Select department (1-" + departments.length + "): ");
            if (choice >= 1 && choice <= departments.length) {
                return departments[choice - 1];
            }
            System.out.println("Error: invalid department number. Try again.");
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