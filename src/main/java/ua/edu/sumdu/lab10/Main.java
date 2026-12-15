package ua.edu.sumdu.lab10;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Драйвер-клас для демонстрації пошуку об’єктів у колекції {@link ArrayList}
 * за різними критеріями без зміни структури вихідної колекції,
 * а також роботи з файлом JSON і 5-класовою ієрархією успадкування.
 */
public class Main {

    /**
     * Точка входу в програму. Завантажує початкові дані з {@code input.json},
     * обробляє команди головного меню та зберігає актуальну колекцію під час виходу.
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
                    handleSearchMenu(scanner, employees);
                    break;
                case "2":
                    handleCreateObjectMenu(scanner, employees);
                    break;
                case "3":
                    displayAllEmployees(employees);
                    break;
                case "4":
                    EmployeeJsonStorage.saveToJson(employees, EmployeeJsonStorage.DEFAULT_FILE_NAME);
                    running = false;
                    System.out.println("Exiting program. Goodbye!");
                    break;
                default:
                    System.out.println("Error: invalid menu option. Please enter 1, 2, 3, or 4.");
            }
        }

        scanner.close();
    }

    /**
     * Виводить інформаційну шапку програми у консоль.
     */
    private static void printHeader() {
        System.out.println("====================================================");
        System.out.println("Practical Work #10 | Variant 4");
        System.out.println("Topic: Searching in Collections");
        System.out.println("Student: Oleksandr Nesterenko, Group IN-41/1");
        System.out.println("====================================================");
    }

    /**
     * Виводить головне меню програми з опцією пошуку на першій позиції.
     */
    private static void printMainMenu() {
        System.out.println("\n=== Main Menu ===");
        System.out.println("1. Search for an object");
        System.out.println("2. Create a new object");
        System.out.println("3. Display information about all objects");
        System.out.println("4. Exit the program (save to JSON)");
        System.out.print("Select an option: ");
    }

    /**
     * Відображає підменю пошуку об’єктів за різними критеріями
     * з можливістю повернення до головного меню.
     *
     * @param scanner   об’єкт для зчитування даних із клавіатури
     * @param employees вихідна колекція працівників (не змінюється під час пошуку)
     */
    private static void handleSearchMenu(Scanner scanner, ArrayList<Employee> employees) {
        while (true) {
            System.out.println("\n--- Search Menu ---");
            System.out.println("1. Search by full name (partial match, case-insensitive)");
            System.out.println("2. Search by department");
            System.out.println("3. Search by monthly salary range");
            System.out.println("4. Search by employee type (class in hierarchy)");
            System.out.println("0. Return to main menu");
            System.out.print("Select search criterion: ");

            String searchChoice = scanner.nextLine().trim();
            switch (searchChoice) {
                case "1":
                    performSearchByName(scanner, employees);
                    break;
                case "2":
                    performSearchByDepartment(scanner, employees);
                    break;
                case "3":
                    performSearchBySalaryRange(scanner, employees);
                    break;
                case "4":
                    performSearchByEmployeeType(scanner, employees);
                    break;
                case "0":
                    System.out.println("Returning to main menu.");
                    return;
                default:
                    System.out.println("Error: invalid option. Please enter a number from 0 to 4.");
            }
        }
    }

    /**
     * Зчитує фрагмент імені від користувача, викликає метод пошуку за ім’ям
     * та виводить знайдені результати.
     *
     * @param scanner   об’єкт для зчитування даних
     * @param employees вихідна колекція працівників
     */
    private static void performSearchByName(Scanner scanner, ArrayList<Employee> employees) {
        String query = readNonEmptyString(scanner, "Enter full name or part of name to search: ");
        ArrayList<Employee> results = searchByName(employees, query);
        displaySearchResults(results, "full name containing '" + query + "'");
    }

    /**
     * Зчитує відділ від користувача, викликає метод пошуку за відділом
     * та виводить знайдені результати.
     *
     * @param scanner   об’єкт для зчитування даних
     * @param employees вихідна колекція працівників
     */
    private static void performSearchByDepartment(Scanner scanner, ArrayList<Employee> employees) {
        Department targetDepartment = readDepartment(scanner);
        ArrayList<Employee> results = searchByDepartment(employees, targetDepartment);
        displaySearchResults(results, "department " + targetDepartment.name() + " (" + targetDepartment.getTitle() + ")");
    }

    /**
     * Зчитує мінімальну та максимальну місячну заробітну плату від користувача,
     * викликає метод пошуку за діапазоном зарплати та виводить результати.
     *
     * @param scanner   об’єкт для зчитування даних
     * @param employees вихідна колекція працівників
     */
    private static void performSearchBySalaryRange(Scanner scanner, ArrayList<Employee> employees) {
        double minSalary = readDouble(scanner, "Enter minimum monthly salary: ");
        double maxSalary = readDouble(scanner, "Enter maximum monthly salary: ");
        if (minSalary > maxSalary) {
            System.out.println("Error: minimum salary cannot be greater than maximum salary.");
            return;
        }
        ArrayList<Employee> results = searchBySalaryRange(employees, minSalary, maxSalary);
        displaySearchResults(results, "monthly salary from " + minSalary + " to " + maxSalary);
    }

    /**
     * Зчитує тип об’єкта в ієрархії від користувача, викликає метод пошуку за типом
     * та виводить знайдені результати.
     *
     * @param scanner   об’єкт для зчитування даних
     * @param employees вихідна колекція працівників
     */
    private static void performSearchByEmployeeType(Scanner scanner, ArrayList<Employee> employees) {
        String targetClassName = readEmployeeTypeName(scanner);
        if (targetClassName == null) {
            return;
        }
        ArrayList<Employee> results = searchByEmployeeType(employees, targetClassName);
        displaySearchResults(results, "employee type '" + targetClassName + "'");
    }

    /**
     * Виконує пошук об’єктів у колекції за частковим збігом імені без урахування регістру.
     * Не змінює вихідну колекцію {@code employees}.
     *
     * @param employees вихідна колекція працівників
     * @param nameQuery рядок пошуку за ім’ям
     * @return новий список {@link ArrayList} зі знайденими об’єктами
     */
    public static ArrayList<Employee> searchByName(ArrayList<Employee> employees, String nameQuery) {
        ArrayList<Employee> matchingEmployees = new ArrayList<Employee>();
        if (employees == null || nameQuery == null || nameQuery.trim().isEmpty()) {
            return matchingEmployees;
        }

        String normalizedQuery = nameQuery.trim().toLowerCase();
        for (int i = 0; i < employees.size(); i++) {
            Employee current = employees.get(i);
            if (current.getName().toLowerCase().contains(normalizedQuery)) {
                matchingEmployees.add(current);
            }
        }
        return matchingEmployees;
    }

    /**
     * Виконує пошук об’єктів у колекції за заданим відділом компанії.
     * Не змінює вихідну колекцію {@code employees}.
     *
     * @param employees        вихідна колекція працівників
     * @param targetDepartment шуканий відділ {@link Department}
     * @return новий список {@link ArrayList} зі знайденими об’єктами
     */
    public static ArrayList<Employee> searchByDepartment(ArrayList<Employee> employees, Department targetDepartment) {
        ArrayList<Employee> matchingEmployees = new ArrayList<Employee>();
        if (employees == null || targetDepartment == null) {
            return matchingEmployees;
        }

        for (int i = 0; i < employees.size(); i++) {
            Employee current = employees.get(i);
            if (current.getDepartment() == targetDepartment) {
                matchingEmployees.add(current);
            }
        }
        return matchingEmployees;
    }

    /**
     * Виконує пошук об’єктів у колекції за діапазоном місячної заробітної плати (включно).
     * Не змінює вихідну колекцію {@code employees}.
     *
     * @param employees вихідна колекція працівників
     * @param minSalary мінімальна межа зарплати
     * @param maxSalary максимальна межа зарплати
     * @return новий список {@link ArrayList} зі знайденими об’єктами
     */
    public static ArrayList<Employee> searchBySalaryRange(ArrayList<Employee> employees, double minSalary, double maxSalary) {
        ArrayList<Employee> matchingEmployees = new ArrayList<Employee>();
        if (employees == null || minSalary > maxSalary) {
            return matchingEmployees;
        }

        for (int i = 0; i < employees.size(); i++) {
            Employee current = employees.get(i);
            double currentSalary = current.getSalary();
            if (currentSalary >= minSalary && currentSalary <= maxSalary) {
                matchingEmployees.add(current);
            }
        }
        return matchingEmployees;
    }

    /**
     * Виконує пошук об’єктів у колекції за конкретним класом в ієрархії успадкування.
     * Не змінює вихідну колекцію {@code employees}.
     *
     * @param employees       вихідна колекція працівників
     * @param targetClassName проста назва класу (наприклад, {@code "Manager"} або {@code "Intern"})
     * @return новий список {@link ArrayList} зі знайденими об’єктами
     */
    public static ArrayList<Employee> searchByEmployeeType(ArrayList<Employee> employees, String targetClassName) {
        ArrayList<Employee> matchingEmployees = new ArrayList<Employee>();
        if (employees == null || targetClassName == null || targetClassName.trim().isEmpty()) {
            return matchingEmployees;
        }

        String normalizedType = targetClassName.trim();
        for (int i = 0; i < employees.size(); i++) {
            Employee current = employees.get(i);
            if (current.getClass().getSimpleName().equals(normalizedType)) {
                matchingEmployees.add(current);
            }
        }
        return matchingEmployees;
    }

    /**
     * Виводить результати пошуку у консоль або повідомляє про відсутність збігів.
     *
     * @param results             список знайдених об’єктів
     * @param criteriaDescription текстовий опис критерію пошуку
     */
    private static void displaySearchResults(ArrayList<Employee> results, String criteriaDescription) {
        System.out.println("\n=== Search Results (" + criteriaDescription + ") ===");
        if (results.isEmpty()) {
            System.out.println("No objects match the specified search criteria.");
            return;
        }

        System.out.println("Found " + results.size() + " matching object(s):");
        for (int i = 0; i < results.size(); i++) {
            Employee current = results.get(i);
            System.out.println((i + 1) + ". [" + current.getClass().getSimpleName() + "] " + current.toString());
            System.out.println("   Total compensation: " + current.calculateTotalCompensation());
        }
    }

    /**
     * Допоміжний метод вибору назви класу в ієрархії для пошуку за типом об’єкта.
     *
     * @param scanner об’єкт для зчитування даних
     * @return проста назва класу або {@code null}, якщо користувач скасував вибір
     */
    private static String readEmployeeTypeName(Scanner scanner) {
        while (true) {
            System.out.println("Available employee types:");
            System.out.println("  1. Base Employee (Employee)");
            System.out.println("  2. Contract Employee (ContractEmployee)");
            System.out.println("  3. Full-Time Employee (FullTimeEmployee)");
            System.out.println("  4. Manager (Manager)");
            System.out.println("  5. Intern (Intern)");
            System.out.println("  0. Cancel");
            System.out.print("Select employee type (0-5): ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    return "Employee";
                case "2":
                    return "ContractEmployee";
                case "3":
                    return "FullTimeEmployee";
                case "4":
                    return "Manager";
                case "5":
                    return "Intern";
                case "0":
                    return null;
                default:
                    System.out.println("Error: invalid option. Please enter a number from 0 to 5.");
            }
        }
    }

    /**
     * Відображає підменю вибору типу нового об’єкта з ієрархії
     * з можливістю повернення до головного меню без створення об’єкта.
     *
     * @param scanner   об’єкт для зчитування даних із клавіатури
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
     * Створює об’єкт базового класу {@link Employee} та додає його до колекції.
     *
     * @param scanner   об’єкт для зчитування даних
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
     * Створює об’єкт класу {@link ContractEmployee} та додає його до колекції.
     *
     * @param scanner   об’єкт для зчитування даних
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
     * Створює об’єкт класу {@link FullTimeEmployee} та додає його до колекції.
     *
     * @param scanner   об’єкт для зчитування даних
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
     * Створює об’єкт класу {@link Manager} та додає його до колекції.
     *
     * @param scanner   об’єкт для зчитування даних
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
     * Створює об’єкт класу {@link Intern} та додає його до колекції.
     *
     * @param scanner   об’єкт для зчитування даних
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
     * Поліморфно виводить інформацію про всі об’єкти у внутрішній колекції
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
     * @param scanner об’єкт для зчитування даних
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
     * @param scanner об’єкт для зчитування даних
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
     * @param scanner об’єкт для зчитування даних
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
     * @param scanner об’єкт для зчитування даних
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