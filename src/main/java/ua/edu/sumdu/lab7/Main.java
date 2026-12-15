package ua.edu.sumdu.lab7;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Драйвер-клас для демонстрації принципів успадкування, поліморфізму
 * та роботи з колекцією {@link ArrayList} об'єктів ієрархії {@link Employee}.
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
        List<Employee> employees = new ArrayList<>();

        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    handleAddBaseEmployee(scanner, employees);
                    break;
                case "2":
                    handleAddContractEmployee(scanner, employees);
                    break;
                case "3":
                    handleAddFullTimeEmployee(scanner, employees);
                    break;
                case "4":
                    displayEmployeesPolymorphically(employees);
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
        System.out.println("Practical Work #7 | Variant 4");
        System.out.println("Topic: Inheritance, Polymorphism, ArrayList");
        System.out.println("Student: Oleksandr Nesterenko, Group IN-41/1");
        System.out.println("====================================================");
    }

    /**
     * Виводить пункти консольного меню у консоль.
     */
    private static void printMenu() {
        System.out.println("\n=== Employee Hierarchy Management Menu ===");
        System.out.println("1. Add a base employee (Employee)");
        System.out.println("2. Add a contract employee (ContractEmployee)");
        System.out.println("3. Add a full-time employee (FullTimeEmployee)");
        System.out.println("4. Display all employees (polymorphic output)");
        System.out.println("5. Exit");
        System.out.print("Select an option: ");
    }

    /**
     * Створює об'єкт базового класу {@link Employee} та додає його до колекції.
     *
     * @param scanner   об'єкт для зчитування даних із клавіатури
     * @param employees спільна колекція працівників
     */
    private static void handleAddBaseEmployee(Scanner scanner, List<Employee> employees) {
        System.out.println("\n--- Add Base Employee ---");
        try {
            String name = readNonEmptyString(scanner, "Enter full name: ");
            String position = readNonEmptyString(scanner, "Enter position: ");
            Department department = readDepartment(scanner);
            String email = readNonEmptyString(scanner, "Enter email: ");
            double salary = readDouble(scanner, "Enter monthly salary: ");
            int experience = readInt(scanner, "Enter experience (years): ");

            Employee employee = new Employee(name, position, department, email, salary, experience);
            employees.add(employee);
            System.out.println("Base employee added! Total items in ArrayList: " + employees.size());
        } catch (IllegalArgumentException e) {
            System.out.println("Validation error: " + e.getMessage() + " Object was not created.");
        }
    }

    /**
     * Створює об'єкт похідного класу {@link ContractEmployee} та додає його до колекції.
     *
     * @param scanner   об'єкт для зчитування даних із клавіатури
     * @param employees спільна колекція працівників
     */
    private static void handleAddContractEmployee(Scanner scanner, List<Employee> employees) {
        System.out.println("\n--- Add Contract Employee ---");
        try {
            String name = readNonEmptyString(scanner, "Enter full name: ");
            String position = readNonEmptyString(scanner, "Enter position: ");
            Department department = readDepartment(scanner);
            String email = readNonEmptyString(scanner, "Enter email: ");
            double salary = readDouble(scanner, "Enter monthly contract rate: ");
            int experience = readInt(scanner, "Enter experience (years): ");
            int durationMonths = readInt(scanner, "Enter contract duration (months, 1-60): ");
            double completionBonus = readDouble(scanner, "Enter project completion bonus: ");

            Employee contractEmployee = new ContractEmployee(
                    name,
                    position,
                    department,
                    email,
                    salary,
                    experience,
                    durationMonths,
                    completionBonus
            );
            employees.add(contractEmployee);
            System.out.println("Contract employee added! Total items in ArrayList: " + employees.size());
        } catch (IllegalArgumentException e) {
            System.out.println("Validation error: " + e.getMessage() + " Object was not created.");
        }
    }

    /**
     * Створює об'єкт похідного класу {@link FullTimeEmployee} та додає його до колекції.
     *
     * @param scanner   об'єкт для зчитування даних із клавіатури
     * @param employees спільна колекція працівників
     */
    private static void handleAddFullTimeEmployee(Scanner scanner, List<Employee> employees) {
        System.out.println("\n--- Add Full-Time Employee ---");
        try {
            String name = readNonEmptyString(scanner, "Enter full name: ");
            String position = readNonEmptyString(scanner, "Enter position: ");
            Department department = readDepartment(scanner);
            String email = readNonEmptyString(scanner, "Enter email: ");
            double salary = readDouble(scanner, "Enter monthly salary: ");
            int experience = readInt(scanner, "Enter experience (years): ");
            double annualBonus = readDouble(scanner, "Enter annual bonus: ");
            int vacationDays = readInt(scanner, "Enter paid vacation days (0-60): ");

            Employee fullTimeEmployee = new FullTimeEmployee(
                    name,
                    position,
                    department,
                    email,
                    salary,
                    experience,
                    annualBonus,
                    vacationDays
            );
            employees.add(fullTimeEmployee);
            System.out.println("Full-time employee added! Total items in ArrayList: " + employees.size());
        } catch (IllegalArgumentException e) {
            System.out.println("Validation error: " + e.getMessage() + " Object was not created.");
        }
    }

    /**
     * Поліморфно виводить інформацію про всі об'єкти з колекції {@link ArrayList}
     * через посилання на базовий тип {@link Employee}.
     *
     * @param employees спільна колекція працівників різних типів
     */
    private static void displayEmployeesPolymorphically(List<Employee> employees) {
        System.out.println("\n=== All Employees (Polymorphic Output via Employee Reference) ===");
        if (employees.isEmpty()) {
            System.out.println("The employee list is currently empty.");
            return;
        }

        for (int i = 0; i < employees.size(); i++) {
            Employee current = employees.get(i);
            System.out.println((i + 1) + ". [" + current.getClass().getSimpleName() + "] " + current.toString());
            System.out.println("   Calculated total compensation: " + current.calculateTotalCompensation());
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