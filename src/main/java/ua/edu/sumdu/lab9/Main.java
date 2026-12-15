package ua.edu.sumdu.lab9;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Драйвер-клас для демонстрації 5-класової ієрархії успадкування,
 * консольного меню та автоматичного завантаження і збереження об'єктів у JSON-файлі.
 */
public class Main {

    /**
     * Точка входу в програму. Завантажує початкові дані з {@code input.json},
     * обробляє команди користувача та зберігає актуальну колекцію під час виходу.
     *
     * @param args аргументи командного рядка
     */
    public static void main(String[] args) {
        printHeader();

        ArrayList<Employee> employees = EmployeeJsonStorage.loadFromJson(EmployeeJsonStorage.DEFAULT_FILE_NAME);
        Scanner scanner = new Scanner(System.in);

        boolean running = true;
        while (running) {
            printMainMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    handleCreateObjectMenu(scanner, employees);
                    break;
                case "2":
                    displayAllEmployees(employees);
                    break;
                case "3":
                    EmployeeJsonStorage.saveToJson(employees, EmployeeJsonStorage.DEFAULT_FILE_NAME);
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
     * Виводить інформаційну шапку програми у консоль.
     */
    private static void printHeader() {
        System.out.println("====================================================");
        System.out.println("Practical Work #9 | Variant 4");
        System.out.println("Topic: Inheritance Hierarchy and File Persistence");
        System.out.println("Student: Oleksandr Nesterenko, Group IN-41/1");
        System.out.println("====================================================");
    }

    /**
     * Виводить головне меню програми.
     */
    private static void printMainMenu() {
        System.out.println("\n=== Main Menu ===");
        System.out.println("1. Create a new object");
        System.out.println("2. Display information about all objects");
        System.out.println("3. Exit the program (save to JSON)");
        System.out.print("Select an option: ");
    }

    /**
     * Відображає підменю вибору типу нового об'єкта з ієрархії
     * з можливістю повернення до головного меню без створення об'єкта.
     *
     * @param scanner   об'єкт для зчитування даних із клавіатури
     * @param employees спільна колекція працівників
     */
    private static void handleCreateObjectMenu(Scanner scanner, ArrayList<Employee> employees) {
        while (true) {
            System.out.println("\n--- Select Object Type to Create ---");
            System.out.println("1. Base Employee (Employee)");
            System.out.println("2. Contract Employee (ContractEmployee)");
            System.out.println("3. Full-Time Employee (FullTimeEmployee)");
            System.out.println("4. Manager (Manager)");
            System.out.println("5. Intern (Intern)");
            System.out.println("0. Return to main menu");
            System.out.print("Select object type: ");

            String typeChoice = scanner.nextLine().trim();
            switch (typeChoice) {
                case "1":
                    createBaseEmployee(scanner, employees);
                    return;
                case "2":
                    createContractEmployee(scanner, employees);
                    return;
                case "3":
                    createFullTimeEmployee(scanner, employees);
                    return;
                case "4":
                    createManager(scanner, employees);
                    return;
                case "5":
                    createIntern(scanner, employees);
                    return;
                case "0":
                    System.out.println("Returning to main menu without creating an object.");
                    return;
                default:
                    System.out.println("Error: invalid option. Please enter a number from 0 to 5.");
            }
        }
    }

    /**
     * Створює об'єкт базового класу {@link Employee} та додає його до колекції.
     *
     * @param scanner   об'єкт для зчитування даних
     * @param employees спільна колекція працівників
     */
    private static void createBaseEmployee(Scanner scanner, ArrayList<Employee> employees) {
        System.out.println("\n--- Create Base Employee ---");
        try {
            String name = readNonEmptyString(scanner, "Enter full name: ");
            String position = readNonEmptyString(scanner, "Enter position: ");
            Department department = readDepartment(scanner);
            String email = readNonEmptyString(scanner, "Enter email: ");
            double salary = readDouble(scanner, "Enter monthly salary: ");
            int experience = readInt(scanner, "Enter experience (years): ");

            Employee employee = new Employee(name, position, department, email, salary, experience);
            employees.add(employee);
            System.out.println("Employee added! Total objects in ArrayList: " + employees.size());
        } catch (IllegalArgumentException e) {
            System.out.println("Validation error: " + e.getMessage() + " Object was not created.");
        }
    }

    /**
     * Створює об'єкт класу {@link ContractEmployee} та додає його до колекції.
     *
     * @param scanner   об'єкт для зчитування даних
     * @param employees спільна колекція працівників
     */
    private static void createContractEmployee(Scanner scanner, ArrayList<Employee> employees) {
        System.out.println("\n--- Create Contract Employee ---");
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
            System.out.println("ContractEmployee added! Total objects in ArrayList: " + employees.size());
        } catch (IllegalArgumentException e) {
            System.out.println("Validation error: " + e.getMessage() + " Object was not created.");
        }
    }

    /**
     * Створює об'єкт класу {@link FullTimeEmployee} та додає його до колекції.
     *
     * @param scanner   об'єкт для зчитування даних
     * @param employees спільна колекція працівників
     */
    private static void createFullTimeEmployee(Scanner scanner, ArrayList<Employee> employees) {
        System.out.println("\n--- Create Full-Time Employee ---");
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
            System.out.println("FullTimeEmployee added! Total objects in ArrayList: " + employees.size());
        } catch (IllegalArgumentException e) {
            System.out.println("Validation error: " + e.getMessage() + " Object was not created.");
        }
    }

    /**
     * Створює об'єкт класу {@link Manager} та додає його до колекції.
     *
     * @param scanner   об'єкт для зчитування даних
     * @param employees спільна колекція працівників
     */
    private static void createManager(Scanner scanner, ArrayList<Employee> employees) {
        System.out.println("\n--- Create Manager ---");
        try {
            String name = readNonEmptyString(scanner, "Enter full name: ");
            String position = readNonEmptyString(scanner, "Enter position: ");
            Department department = readDepartment(scanner);
            String email = readNonEmptyString(scanner, "Enter email: ");
            double salary = readDouble(scanner, "Enter monthly salary: ");
            int experience = readInt(scanner, "Enter experience (years): ");
            double annualBonus = readDouble(scanner, "Enter annual bonus: ");
            int vacationDays = readInt(scanner, "Enter paid vacation days (0-60): ");
            int teamSize = readInt(scanner, "Enter team size (1-500): ");
            double leadershipAllowance = readDouble(scanner, "Enter annual leadership allowance: ");

            Employee manager = new Manager(
                    name,
                    position,
                    department,
                    email,
                    salary,
                    experience,
                    annualBonus,
                    vacationDays,
                    teamSize,
                    leadershipAllowance
            );
            employees.add(manager);
            System.out.println("Manager added! Total objects in ArrayList: " + employees.size());
        } catch (IllegalArgumentException e) {
            System.out.println("Validation error: " + e.getMessage() + " Object was not created.");
        }
    }

    /**
     * Створює об'єкт класу {@link Intern} та додає його до колекції.
     *
     * @param scanner   об'єкт для зчитування даних
     * @param employees спільна колекція працівників
     */
    private static void createIntern(Scanner scanner, ArrayList<Employee> employees) {
        System.out.println("\n--- Create Intern ---");
        try {
            String name = readNonEmptyString(scanner, "Enter full name: ");
            String position = readNonEmptyString(scanner, "Enter internship track: ");
            Department department = readDepartment(scanner);
            String email = readNonEmptyString(scanner, "Enter email: ");
            double salary = readDouble(scanner, "Enter monthly stipend: ");
            int experience = readInt(scanner, "Enter experience (years): ");
            String university = readNonEmptyString(scanner, "Enter university name: ");
            int durationWeeks = readInt(scanner, "Enter mentorship duration (weeks, 1-52): ");

            Employee intern = new Intern(
                    name,
                    position,
                    department,
                    email,
                    salary,
                    experience,
                    university,
                    durationWeeks
            );
            employees.add(intern);
            System.out.println("Intern added! Total objects in ArrayList: " + employees.size());
        } catch (IllegalArgumentException e) {
            System.out.println("Validation error: " + e.getMessage() + " Object was not created.");
        }
    }

    /**
     * Поліморфно виводить інформацію про всі об'єкти у внутрішній колекції
     * через посилання базового типу {@link Employee}.
     *
     * @param employees спільна колекція працівників
     */
    private static void displayAllEmployees(ArrayList<Employee> employees) {
        System.out.println("\n=== All Employees in ArrayList (Polymorphic Output) ===");
        if (employees.isEmpty()) {
            System.out.println("The collection is empty.");
            return;
        }

        for (int i = 0; i < employees.size(); i++) {
            Employee current = employees.get(i);
            System.out.println((i + 1) + ". [" + current.getClass().getSimpleName() + "] " + current.toString());
            System.out.println("   Total compensation: " + current.calculateTotalCompensation());
        }
    }

    /**
     * Пропонує користувачу обрати відділ із перерахування {@link Department}.
     *
     * @param scanner об'єкт для зчитування даних
     * @return обраний відділ компанії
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
     * Зчитує непорожній рядок з консолі.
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
     * Зчитує дробове число типу {@code double} з обробкою помилок формату.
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
     * Зчитує ціле число типу {@code int} з обробкою помилок формату.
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