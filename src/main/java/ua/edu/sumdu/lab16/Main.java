package ua.edu.sumdu.lab16;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

/**
 * Драйвер-клас для демонстрації роботи класу-контейнера {@link Company}
 * з абстрактним базовим класом {@link Employee}, інтерфейсом {@link Identifiable},
 * унікальними ідентифікаторами {@link java.util.UUID}, пошуком за UUID,
 * лямбда-виразами для {@link Comparator} та обробкою даних у файлі {@code input.txt}.
 */
public class Main {

    /**
     * Точка входу в програму. Завантажує об’єкт {@link Company} та його працівників із {@code input.txt},
     * обробляє команди меню (пошук, включно з UUID, додавання, перегляд і сортування)
     * та зберігає актуальний стан під час завершення роботи.
     *
     * @param args аргументи командного рядка
     */
    public static void main(String[] args) {
        printHeader();

        Company company = Company.loadFromTextFile(Company.DEFAULT_FILE_NAME);
        Scanner scanner = new Scanner(System.in);

        boolean running = true;
        while (running) {
            printMainMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    handleSearchMenu(scanner, company);
                    break;
                case "2":
                    handleAddEmployeeMenu(scanner, company);
                    break;
                case "3":
                    displayCompanyAndEmployees(company);
                    break;
                case "4":
                    handleSortMenu(scanner, company);
                    break;
                case "5":
                    Company.saveToTextFile(company, Company.DEFAULT_FILE_NAME);
                    running = false;
                    System.out.println("Exiting program. Goodbye!");
                    break;
                default:
                    System.out.println("Error: invalid menu option. Please enter 1, 2, 3, 4, or 5.");
            }
        }

        scanner.close();
    }

    /**
     * Виводить інформаційну шапку програми у консоль.
     */
    private static void printHeader() {
        System.out.println("====================================================");
        System.out.println("Practical Work #16 | Variant 4");
        System.out.println("Topic: UUID, Identifiable, and JavaFX GUI");
        System.out.println("Student: Oleksandr Nesterenko, Group IN-41/1");
        System.out.println("====================================================");
    }

    /**
     * Виводить головне меню програми.
     */
    private static void printMainMenu() {
        System.out.println("\n=== Main Menu ===");
        System.out.println("1. Search for an employee in Company");
        System.out.println("2. Add a new employee to Company (with quantity)");
        System.out.println("3. Display Company information and all employees");
        System.out.println("4. Display sorted information about all employees");
        System.out.println("5. Exit the program (save to input.txt)");
        System.out.print("Select an option: ");
    }

    /**
     * Відображає підменю пошуку об’єктів у компанії за критеріями (включно з {@link java.util.UUID})
     * без зміни структури колекції.
     *
     * @param scanner об’єкт для зчитування даних із клавіатури
     * @param company об’єкт компанії-контейнера
     */
    private static void handleSearchMenu(Scanner scanner, Company company) {
        while (true) {
            System.out.println("\n--- Search Menu ---");
            System.out.println("1. Search by full name (partial match, case-insensitive)");
            System.out.println("2. Search by department");
            System.out.println("3. Search by monthly salary range");
            System.out.println("4. Search by employee type (class in hierarchy)");
            System.out.println("5. Search by UUID");
            System.out.println("0. Return to main menu");
            System.out.print("Select search criterion: ");

            String searchChoice = scanner.nextLine().trim();
            switch (searchChoice) {
                case "1":
                    String query = readNonEmptyString(scanner, "Enter full name or part of name to search: ");
                    ArrayList<Employee> byName = company.searchByName(query);
                    displaySearchResults(company, byName, "full name containing '" + query + "'");
                    break;
                case "2":
                    Department dept = readDepartment(scanner);
                    ArrayList<Employee> byDept = company.searchByDepartment(dept);
                    displaySearchResults(company, byDept, "department " + dept.name() + " (" + dept.getTitle() + ")");
                    break;
                case "3":
                    double minSalary = readDouble(scanner, "Enter minimum monthly salary: ");
                    double maxSalary = readDouble(scanner, "Enter maximum monthly salary: ");
                    if (minSalary > maxSalary) {
                        System.out.println("Error: minimum salary cannot be greater than maximum salary.");
                    } else {
                        ArrayList<Employee> bySalary = company.searchBySalaryRange(minSalary, maxSalary);
                        displaySearchResults(company, bySalary, "monthly salary from " + minSalary + " to " + maxSalary);
                    }
                    break;
                case "4":
                    String typeName = readEmployeeTypeName(scanner);
                    if (typeName != null) {
                        ArrayList<Employee> byType = company.searchByEmployeeType(typeName);
                        displaySearchResults(company, byType, "employee type '" + typeName + "'");
                    }
                    break;
                case "5":
                    handleSearchByUuid(scanner, company);
                    break;
                case "0":
                    System.out.println("Returning to main menu.");
                    return;
                default:
                    System.out.println("Error: invalid option. Please enter a number from 0 to 5.");
            }
        }
    }

    /**
     * Зчитує {@link java.util.UUID} у вигляді рядка, виконує пошук у компанії
     * та коректно обробляє некоректний формат або відсутність об’єкта.
     *
     * @param scanner об’єкт для зчитування даних
     * @param company об’єкт компанії-контейнера
     */
    private static void handleSearchByUuid(Scanner scanner, Company company) {
        System.out.print("Enter UUID to search: ");
        String uuidInput = scanner.nextLine().trim();
        try {
            Employee found = company.searchByUuid(uuidInput);
            System.out.println("\n=== Search Result (UUID: " + uuidInput + ") ===");
            if (found == null) {
                System.out.println("Employee with UUID '" + uuidInput + "' was not found.");
                return;
            }
            int quantity = company.getEmployeeQuantity(found);
            System.out.println("Found: [Qty: " + quantity + "] [" + found.getClass().getSimpleName() + "] " + found.toString());
            System.out.println("Total compensation per person: " + found.calculateTotalCompensation());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: invalid UUID format (" + e.getMessage() + ").");
        }
    }

    /**
     * Відображає підменю вибору критерію сортування з використанням
     * лямбда-виразів для реалізації інтерфейсу {@link Comparator}.
     *
     * @param scanner об’єкт для зчитування даних із клавіатури
     * @param company об’єкт компанії-контейнера
     */
    private static void handleSortMenu(Scanner scanner, Company company) {
        while (true) {
            System.out.println("\n--- Sort Menu ---");
            System.out.println("1. Sort by monthly salary (ascending)");
            System.out.println("2. Sort by experience in years (descending)");
            System.out.println("3. Sort by total annual compensation (ascending)");
            System.out.println("0. Return to main menu");
            System.out.print("Select sorting criterion: ");

            String sortChoice = scanner.nextLine().trim();
            switch (sortChoice) {
                case "1":
                    Comparator<Employee> bySalaryComparator = (o1, o2) -> {
                        int result = Double.compare(o1.getSalary(), o2.getSalary());
                        if (result != 0) {
                            return result;
                        }
                        return o1.compareTo(o2);
                    };
                    displaySortedEmployees(company, bySalaryComparator, "monthly salary, ascending");
                    break;
                case "2":
                    Comparator<Employee> byExperienceDescComparator = (o1, o2) -> {
                        int result = Integer.compare(o2.getExperienceYears(), o1.getExperienceYears());
                        if (result != 0) {
                            return result;
                        }
                        return o1.compareTo(o2);
                    };
                    displaySortedEmployees(company, byExperienceDescComparator, "experience in years, descending");
                    break;
                case "3":
                    Comparator<Employee> byTotalCompensationComparator = (o1, o2) -> {
                        int result = Double.compare(o1.calculateTotalCompensation(), o2.calculateTotalCompensation());
                        if (result != 0) {
                            return result;
                        }
                        return o1.compareTo(o2);
                    };
                    displaySortedEmployees(company, byTotalCompensationComparator, "total annual compensation, ascending");
                    break;
                case "0":
                    System.out.println("Returning to main menu.");
                    return;
                default:
                    System.out.println("Error: invalid option. Please enter 0, 1, 2, or 3.");
            }
        }
    }

    /**
     * Виводить результати пошуку у консоль із зазначенням кількості для кожної позиції.
     *
     * @param company             об’єкт компанії
     * @param results             список знайдених об’єктів
     * @param criteriaDescription опис критерію пошуку
     */
    private static void displaySearchResults(Company company, ArrayList<Employee> results, String criteriaDescription) {
        System.out.println("\n=== Search Results (" + criteriaDescription + ") ===");
        if (results.isEmpty()) {
            System.out.println("No objects match the specified search criteria.");
            return;
        }

        System.out.println("Found " + results.size() + " matching position(s):");
        for (int i = 0; i < results.size(); i++) {
            Employee current = results.get(i);
            int quantity = company.getEmployeeQuantity(current);
            System.out.println((i + 1) + ". [Qty: " + quantity + "] [" + current.getClass().getSimpleName() + "] " + current.toString());
        }
    }

    /**
     * Відображає підменю додавання працівника конкретного підкласу до компанії через
     * {@link Company#addNewEmployee(Employee, int)}.
     *
     * @param scanner об’єкт для зчитування даних
     * @param company об’єкт компанії-контейнера
     */
    private static void handleAddEmployeeMenu(Scanner scanner, Company company) {
        while (true) {
            System.out.println("\n--- Select Employee Type to Add ---");
            System.out.println("1. Contract Employee (ContractEmployee)");
            System.out.println("2. Full-Time Employee (FullTimeEmployee)");
            System.out.println("3. Manager (Manager)");
            System.out.println("4. Intern (Intern)");
            System.out.println("0. Return to main menu");
            System.out.print("Select employee type: ");

            String typeChoice = scanner.nextLine().trim();
            try {
                Employee newEmployee = null;
                switch (typeChoice) {
                    case "1":
                        newEmployee = createContractEmployee(scanner);
                        break;
                    case "2":
                        newEmployee = createFullTimeEmployee(scanner);
                        break;
                    case "3":
                        newEmployee = createManager(scanner);
                        break;
                    case "4":
                        newEmployee = createIntern(scanner);
                        break;
                    case "0":
                        System.out.println("Returning to main menu.");
                        return;
                    default:
                        System.out.println("Error: invalid option. Please enter a number from 0 to 4.");
                        continue;
                }

                int quantity = readInt(scanner, "Enter quantity to add (must be > 0): ");
                company.addNewEmployee(newEmployee, quantity);
                System.out.println("Employee processed via Company.addNewEmployee()! UUID: " + newEmployee.getUuid()
                        + " | Current quantity for this record: " + company.getEmployeeQuantity(newEmployee)
                        + " | Unique positions: " + company.getEmployees().size()
                        + " | Total staff: " + company.getTotalStaffCount());
                return;
            } catch (IllegalArgumentException e) {
                System.out.println("Validation error: " + e.getMessage() + " Operation cancelled.");
                return;
            }
        }
    }

    /**
     * Виводить атрибути об’єкта {@link Company} та повний список працівників у початковому порядку.
     *
     * @param company об’єкт компанії-контейнера
     */
    private static void displayCompanyAndEmployees(Company company) {
        System.out.println("\n=== Company Information ===");
        System.out.println(company.toString());

        ArrayList<Employee> list = company.getEmployees();
        ArrayList<Integer> counts = company.getQuantities();

        System.out.println("\n=== Employees in Company (Original Order) ===");
        if (list.isEmpty()) {
            System.out.println("The company has no employees.");
            return;
        }

        for (int i = 0; i < list.size(); i++) {
            Employee current = list.get(i);
            int quantity = counts.get(i).intValue();
            System.out.println((i + 1) + ". [Qty: " + quantity + "] [" + current.getClass().getSimpleName() + "] " + current.toString());
            System.out.println("   Total compensation per person: " + current.calculateTotalCompensation());
        }
    }

    /**
     * Отримує відсортовану копію списку працівників за обраним {@link Comparator}
     * та виводить її у консоль.
     *
     * @param company             об’єкт компанії-контейнера
     * @param comparator          компаратор, реалізований лямбда-виразом
     * @param criteriaDescription текстовий опис обраного критерію
     */
    private static void displaySortedEmployees(Company company, Comparator<Employee> comparator, String criteriaDescription) {
        ArrayList<Employee> sortedEmployees = company.getSortedEmployees(comparator);

        System.out.println("\n=== Sorted Employees (" + criteriaDescription + ") ===");
        if (sortedEmployees.isEmpty()) {
            System.out.println("The company has no employees to sort.");
            return;
        }

        System.out.println("Unique positions: " + sortedEmployees.size()
                + " | Total staff: " + company.getTotalStaffCount());
        for (int i = 0; i < sortedEmployees.size(); i++) {
            Employee current = sortedEmployees.get(i);
            int quantity = company.getEmployeeQuantity(current);
            System.out.println((i + 1) + ". [Qty: " + quantity + "] [" + current.getClass().getSimpleName() + "] " + current.toString());
            System.out.println("   Total compensation per person: " + current.calculateTotalCompensation());
        }
    }

    private static Employee createContractEmployee(Scanner scanner) {
        System.out.println("\n--- Contract Employee Data ---");
        String name = readNonEmptyString(scanner, "Enter full name: ");
        String position = readNonEmptyString(scanner, "Enter position: ");
        Department department = readDepartment(scanner);
        String email = readNonEmptyString(scanner, "Enter email: ");
        double salary = readDouble(scanner, "Enter monthly contract rate: ");
        int experience = readInt(scanner, "Enter experience (years): ");
        int durationMonths = readInt(scanner, "Enter contract duration (months, 1-60): ");
        double completionBonus = readDouble(scanner, "Enter project completion bonus: ");
        return new ContractEmployee(name, position, department, email, salary, experience, durationMonths, completionBonus);
    }

    private static Employee createFullTimeEmployee(Scanner scanner) {
        System.out.println("\n--- Full-Time Employee Data ---");
        String name = readNonEmptyString(scanner, "Enter full name: ");
        String position = readNonEmptyString(scanner, "Enter position: ");
        Department department = readDepartment(scanner);
        String email = readNonEmptyString(scanner, "Enter email: ");
        double salary = readDouble(scanner, "Enter monthly salary: ");
        int experience = readInt(scanner, "Enter experience (years): ");
        double annualBonus = readDouble(scanner, "Enter annual bonus: ");
        int vacationDays = readInt(scanner, "Enter paid vacation days (0-60): ");
        return new FullTimeEmployee(name, position, department, email, salary, experience, annualBonus, vacationDays);
    }

    private static Employee createManager(Scanner scanner) {
        System.out.println("\n--- Manager Data ---");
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
        return new Manager(name, position, department, email, salary, experience, annualBonus, vacationDays, teamSize, leadershipAllowance);
    }

    private static Employee createIntern(Scanner scanner) {
        System.out.println("\n--- Intern Data ---");
        String name = readNonEmptyString(scanner, "Enter full name: ");
        String position = readNonEmptyString(scanner, "Enter internship track: ");
        Department department = readDepartment(scanner);
        String email = readNonEmptyString(scanner, "Enter email: ");
        double salary = readDouble(scanner, "Enter monthly stipend: ");
        int experience = readInt(scanner, "Enter experience (years): ");
        String university = readNonEmptyString(scanner, "Enter university name: ");
        int durationWeeks = readInt(scanner, "Enter mentorship duration (weeks, 1-52): ");
        return new Intern(name, position, department, email, salary, experience, university, durationWeeks);
    }

    private static String readEmployeeTypeName(Scanner scanner) {
        while (true) {
            System.out.println("Available employee types:");
            System.out.println("  1. Contract Employee (ContractEmployee)");
            System.out.println("  2. Full-Time Employee (FullTimeEmployee)");
            System.out.println("  3. Manager (Manager)");
            System.out.println("  4. Intern (Intern)");
            System.out.println("  0. Cancel");
            System.out.print("Select employee type (0-4): ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    return "ContractEmployee";
                case "2":
                    return "FullTimeEmployee";
                case "3":
                    return "Manager";
                case "4":
                    return "Intern";
                case "0":
                    return null;
                default:
                    System.out.println("Error: invalid option. Please enter a number from 0 to 4.");
            }
        }
    }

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