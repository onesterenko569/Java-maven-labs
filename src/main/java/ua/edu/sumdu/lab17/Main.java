package ua.edu.sumdu.lab17;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

/**
 * Драйвер-клас для демонстрації роботи класу-контейнера {@link Company}
 * з операціями пошуку, додавання, модифікації ({@link Company#update(Employee, Employee)}),
 * видалення ({@link Company#delete(Employee)}), сортування через лямбда-вирази
 * {@link Comparator} та збереження даних у файлі {@code input.txt}.
 */
public class Main {

    /**
     * Точка входу в програму. Завантажує об’єкт {@link Company} та його працівників із {@code input.txt},
     * обробляє команди головного меню та зберігає актуальний стан під час завершення роботи.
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
                    handleUpdateEmployeeMenu(scanner, company);
                    break;
                case "4":
                    handleDeleteEmployeeMenu(scanner, company);
                    break;
                case "5":
                    displayCompanyAndEmployees(company);
                    break;
                case "6":
                    handleSortMenu(scanner, company);
                    break;
                case "7":
                    Company.saveToTextFile(company, Company.DEFAULT_FILE_NAME);
                    running = false;
                    System.out.println("Exiting program. Goodbye!");
                    break;
                default:
                    System.out.println("Error: invalid menu option. Please enter a number from 1 to 7.");
            }
        }

        scanner.close();
    }

    /**
     * Виводить інформаційну шапку програми у консоль.
     */
    private static void printHeader() {
        System.out.println("====================================================");
        System.out.println("Laboratory Work #17 | Variant 4");
        System.out.println("Topic: Modification and Deletion in Collections");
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
        System.out.println("3. Modify an employee in Company");
        System.out.println("4. Delete an employee from Company");
        System.out.println("5. Display Company information and all employees");
        System.out.println("6. Display sorted information about all employees");
        System.out.println("7. Exit the program (save to input.txt)");
        System.out.print("Select an option: ");
    }

    /**
     * Відображає підменю пошуку об’єктів у компанії за критеріями без зміни структури колекції.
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
                case "0":
                    System.out.println("Returning to main menu.");
                    return;
                default:
                    System.out.println("Error: invalid option. Please enter a number from 0 to 4.");
            }
        }
    }

    /**
     * Обробляє модифікацію обраного працівника через метод {@link Company#update(Employee, Employee)}.
     *
     * @param scanner об’єкт для зчитування даних
     * @param company об’єкт компанії-контейнера
     */
    private static void handleUpdateEmployeeMenu(Scanner scanner, Company company) {
        ArrayList<Employee> list = company.getEmployees();
        System.out.println("\n--- Modify Employee ---");
        if (list.isEmpty()) {
            System.out.println("The company has no employees to modify.");
            return;
        }

        displayIndexedEmployees(company);
        int selectedIndex = readEmployeeIndex(scanner, list.size(), "modify");
        if (selectedIndex < 0) {
            System.out.println("Modification cancelled. Returning to main menu.");
            return;
        }

        Employee existingEmployee = list.get(selectedIndex);
        System.out.println("\nSelected employee: " + existingEmployee.toString());

        Employee updatedEmployee = buildUpdatedEmployee(scanner, existingEmployee);
        if (updatedEmployee == null) {
            return;
        }

        int previousPositions = company.getEmployees().size();
        boolean updated = company.update(existingEmployee, updatedEmployee);
        if (!updated) {
            System.out.println("Update failed: employee was not found in the company.");
            return;
        }

        if (company.getEmployees().size() < previousPositions) {
            System.out.println("Employee updated and merged with an identical existing record! "
                    + "Unique positions: " + company.getEmployees().size()
                    + " | Total staff: " + company.getTotalStaffCount());
        } else {
            System.out.println("Employee updated successfully via Company.update()!");
            System.out.println("Updated record: [" + updatedEmployee.getClass().getSimpleName() + "] "
                    + updatedEmployee.toString());
        }
    }

    /**
     * Формує новий об’єкт того самого класу з одним зміненим атрибутом і валідацією.
     *
     * @param scanner  об’єкт для зчитування даних
     * @param existing наявний об’єкт працівника
     * @return новий об’єкт {@link Employee} або {@code null}, якщо операцію скасовано чи введення некоректне
     */
    private static Employee buildUpdatedEmployee(Scanner scanner, Employee existing) {
        String name = existing.getName();
        String position = existing.getPosition();
        Department department = existing.getDepartment();
        String email = existing.getEmail();
        double salary = existing.getSalary();
        int experienceYears = existing.getExperienceYears();

        boolean isContract = existing instanceof ContractEmployee;
        boolean isManager = existing instanceof Manager;
        boolean isFullTime = existing instanceof FullTimeEmployee && !isManager;
        boolean isIntern = existing instanceof Intern;

        int contractDurationMonths = 0;
        double projectCompletionBonus = 0.0;
        double annualBonus = 0.0;
        int paidVacationDays = 0;
        int teamSize = 0;
        double leadershipAllowance = 0.0;
        String universityName = "";
        int mentorshipDurationWeeks = 0;

        int maxOption = 6;
        if (isContract) {
            ContractEmployee c = (ContractEmployee) existing;
            contractDurationMonths = c.getContractDurationMonths();
            projectCompletionBonus = c.getProjectCompletionBonus();
            maxOption = 8;
        } else if (isManager) {
            Manager m = (Manager) existing;
            annualBonus = m.getAnnualBonus();
            paidVacationDays = m.getPaidVacationDays();
            teamSize = m.getTeamSize();
            leadershipAllowance = m.getLeadershipAllowance();
            maxOption = 10;
        } else if (isFullTime) {
            FullTimeEmployee f = (FullTimeEmployee) existing;
            annualBonus = f.getAnnualBonus();
            paidVacationDays = f.getPaidVacationDays();
            maxOption = 8;
        } else if (isIntern) {
            Intern intern = (Intern) existing;
            universityName = intern.getUniversityName();
            mentorshipDurationWeeks = intern.getMentorshipDurationWeeks();
            maxOption = 8;
        }

        while (true) {
            System.out.println("\nSelect attribute to modify:");
            System.out.println("  1. Full name (current: '" + name + "')");
            System.out.println("  2. Position (current: '" + position + "')");
            System.out.println("  3. Department (current: " + department.name() + " - " + department.getTitle() + ")");
            System.out.println("  4. Email (current: '" + email + "')");
            System.out.println("  5. Monthly salary / rate (current: " + salary + ")");
            System.out.println("  6. Experience in years (current: " + experienceYears + ")");
            if (isContract) {
                System.out.println("  7. Contract duration in months (current: " + contractDurationMonths + ")");
                System.out.println("  8. Project completion bonus (current: " + projectCompletionBonus + ")");
            } else if (isManager) {
                System.out.println("  7. Annual bonus (current: " + annualBonus + ")");
                System.out.println("  8. Paid vacation days (current: " + paidVacationDays + ")");
                System.out.println("  9. Team size (current: " + teamSize + ")");
                System.out.println("  10. Leadership allowance (current: " + leadershipAllowance + ")");
            } else if (isFullTime) {
                System.out.println("  7. Annual bonus (current: " + annualBonus + ")");
                System.out.println("  8. Paid vacation days (current: " + paidVacationDays + ")");
            } else if (isIntern) {
                System.out.println("  7. University name (current: '" + universityName + "')");
                System.out.println("  8. Mentorship duration in weeks (current: " + mentorshipDurationWeeks + ")");
            }
            System.out.println("  0. Cancel modification");
            System.out.print("Select attribute (0-" + maxOption + "): ");

            String attrChoice = scanner.nextLine().trim();
            if ("0".equals(attrChoice)) {
                System.out.println("Modification cancelled. Returning to main menu.");
                return null;
            }

            try {
                switch (attrChoice) {
                    case "1":
                        name = readNonEmptyString(scanner, "Enter new full name: ");
                        break;
                    case "2":
                        position = readNonEmptyString(scanner, "Enter new position: ");
                        break;
                    case "3":
                        department = readDepartment(scanner);
                        break;
                    case "4":
                        email = readNonEmptyString(scanner, "Enter new email: ");
                        break;
                    case "5":
                        salary = readDouble(scanner, "Enter new monthly salary / rate: ");
                        break;
                    case "6":
                        experienceYears = readInt(scanner, "Enter new experience (years, 0-70): ");
                        break;
                    case "7":
                        if (isContract) {
                            contractDurationMonths = readInt(scanner, "Enter new contract duration (months, 1-60): ");
                        } else if (isManager || isFullTime) {
                            annualBonus = readDouble(scanner, "Enter new annual bonus: ");
                        } else if (isIntern) {
                            universityName = readNonEmptyString(scanner, "Enter new university name: ");
                        } else {
                            System.out.println("Error: invalid attribute option.");
                            continue;
                        }
                        break;
                    case "8":
                        if (isContract) {
                            projectCompletionBonus = readDouble(scanner, "Enter new project completion bonus: ");
                        } else if (isManager || isFullTime) {
                            paidVacationDays = readInt(scanner, "Enter new paid vacation days (0-60): ");
                        } else if (isIntern) {
                            mentorshipDurationWeeks = readInt(scanner, "Enter new mentorship duration (weeks, 1-52): ");
                        } else {
                            System.out.println("Error: invalid attribute option.");
                            continue;
                        }
                        break;
                    case "9":
                        if (isManager) {
                            teamSize = readInt(scanner, "Enter new team size (1-500): ");
                        } else {
                            System.out.println("Error: invalid attribute option. Please enter a number from 0 to " + maxOption + ".");
                            continue;
                        }
                        break;
                    case "10":
                        if (isManager) {
                            leadershipAllowance = readDouble(scanner, "Enter new annual leadership allowance: ");
                        } else {
                            System.out.println("Error: invalid attribute option. Please enter a number from 0 to " + maxOption + ".");
                            continue;
                        }
                        break;
                    default:
                        System.out.println("Error: invalid attribute option. Please enter a number from 0 to " + maxOption + ".");
                        continue;
                }

                if (isContract) {
                    return new ContractEmployee(name, position, department, email, salary,
                            experienceYears, contractDurationMonths, projectCompletionBonus);
                }
                if (isManager) {
                    return new Manager(name, position, department, email, salary,
                            experienceYears, annualBonus, paidVacationDays, teamSize, leadershipAllowance);
                }
                if (isFullTime) {
                    return new FullTimeEmployee(name, position, department, email, salary,
                            experienceYears, annualBonus, paidVacationDays);
                }
                if (isIntern) {
                    return new Intern(name, position, department, email, salary,
                            experienceYears, universityName, mentorshipDurationWeeks);
                }
                System.out.println("Error: unsupported employee type.");
                return null;
            } catch (IllegalArgumentException e) {
                System.out.println("Validation error: " + e.getMessage() + " Modification cancelled.");
                return null;
            }
        }
    }

    /**
     * Обробляє видалення обраного працівника з підтвердженням через метод {@link Company#delete(Employee)}.
     *
     * @param scanner об’єкт для зчитування даних
     * @param company об’єкт компанії-контейнера
     */
    private static void handleDeleteEmployeeMenu(Scanner scanner, Company company) {
        ArrayList<Employee> list = company.getEmployees();
        System.out.println("\n--- Delete Employee ---");
        if (list.isEmpty()) {
            System.out.println("The company has no employees to delete.");
            return;
        }

        displayIndexedEmployees(company);
        int selectedIndex = readEmployeeIndex(scanner, list.size(), "delete");
        if (selectedIndex < 0) {
            System.out.println("Deletion cancelled. Returning to main menu.");
            return;
        }

        Employee targetEmployee = list.get(selectedIndex);
        int targetQuantity = company.getEmployeeQuantity(targetEmployee);
        System.out.println("\nSelected for deletion: [Qty: " + targetQuantity + "] ["
                + targetEmployee.getClass().getSimpleName() + "] " + targetEmployee.toString());

        boolean confirmed = readConfirmation(scanner, "Are you sure you want to delete this employee record? (y/n): ");
        if (!confirmed) {
            System.out.println("Deletion cancelled. Record was kept.");
            return;
        }

        boolean deleted = company.delete(targetEmployee);
        if (deleted) {
            System.out.println("Employee deleted successfully via Company.delete()! "
                    + "Unique positions: " + company.getEmployees().size()
                    + " | Total staff: " + company.getTotalStaffCount());
        } else {
            System.out.println("Deletion failed: employee was not found in the company.");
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
     * Виводить пронумерований список усіх працівників для вибору під час модифікації або видалення.
     *
     * @param company об’єкт компанії-контейнера
     */
    private static void displayIndexedEmployees(Company company) {
        ArrayList<Employee> list = company.getEmployees();
        ArrayList<Integer> counts = company.getQuantities();
        for (int i = 0; i < list.size(); i++) {
            Employee current = list.get(i);
            int quantity = counts.get(i).intValue();
            System.out.println((i + 1) + ". [Qty: " + quantity + "] [" + current.getClass().getSimpleName() + "] " + current.toString());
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
                System.out.println("Employee processed via Company.addNewEmployee()! Current quantity for this record: "
                        + company.getEmployeeQuantity(newEmployee)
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

    private static int readEmployeeIndex(Scanner scanner, int maxSize, String actionName) {
        while (true) {
            int choice = readInt(scanner, "Enter employee number to " + actionName + " (1-" + maxSize + ", or 0 to cancel): ");
            if (choice == 0) {
                return -1;
            }
            if (choice >= 1 && choice <= maxSize) {
                return choice - 1;
            }
            System.out.println("Error: employee with number " + choice + " was not found. Enter a number from 1 to "
                    + maxSize + " (or 0 to cancel).");
        }
    }

    private static boolean readConfirmation(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim().toLowerCase();
            if ("y".equals(input) || "yes".equals(input)) {
                return true;
            }
            if ("n".equals(input) || "no".equals(input)) {
                return false;
            }
            System.out.println("Error: please enter 'y' (yes) or 'n' (no).");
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