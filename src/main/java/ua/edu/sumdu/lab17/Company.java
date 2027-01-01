package ua.edu.sumdu.lab17;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/**
 * Клас-контейнер предметної області, що описує компанію,
 * реалізує агрегацію колекції працівників {@link ArrayList},
 * облік їх кількості за допомогою класу-обгортки {@link Integer},
 * модифікацію та видалення елементів, пошук і сортування через
 * {@link Comparable} і {@link Comparator}.
 */
public class Company {

    /**
     * Назва текстового файлу за замовчуванням для зчитування та збереження даних компанії.
     */
    public static final String DEFAULT_FILE_NAME = "input.txt";

    private String companyName;
    private String location;
    private String industry;
    private final ArrayList<Employee> employees;
    private final ArrayList<Integer> quantities;

    /**
     * Створює новий об’єкт компанії із заданими атрибутами та порожніми колекціями працівників.
     *
     * @param companyName назва компанії
     * @param location    місцезнаходження головного офісу
     * @param industry    галузь діяльності компанії
     * @throws IllegalArgumentException якщо будь-який із параметрів порожній або дорівнює null
     */
    public Company(String companyName, String location, String industry) {
        setCompanyName(companyName);
        setLocation(location);
        setIndustry(industry);
        this.employees = new ArrayList<Employee>();
        this.quantities = new ArrayList<Integer>();
    }

    /**
     * Повертає назву компанії.
     *
     * @return назва компанії
     */
    public String getCompanyName() {
        return companyName;
    }

    /**
     * Встановлює назву компанії.
     *
     * @param companyName назва компанії
     * @throws IllegalArgumentException якщо назва порожня або дорівнює null
     */
    public void setCompanyName(String companyName) {
        if (companyName == null || companyName.trim().isEmpty()) {
            throw new IllegalArgumentException("Company name cannot be null or empty.");
        }
        this.companyName = companyName.trim();
    }

    /**
     * Повертає місцезнаходження компанії.
     *
     * @return локація компанії
     */
    public String getLocation() {
        return location;
    }

    /**
     * Встановлює місцезнаходження компанії.
     *
     * @param location локація компанії
     * @throws IllegalArgumentException якщо локація порожня або дорівнює null
     */
    public void setLocation(String location) {
        if (location == null || location.trim().isEmpty()) {
            throw new IllegalArgumentException("Company location cannot be null or empty.");
        }
        this.location = location.trim();
    }

    /**
     * Повертає галузь діяльності компанії.
     *
     * @return галузь діяльності
     */
    public String getIndustry() {
        return industry;
    }

    /**
     * Встановлює галузь діяльності компанії.
     *
     * @param industry галузь діяльності
     * @throws IllegalArgumentException якщо галузь порожня або дорівнює null
     */
    public void setIndustry(String industry) {
        if (industry == null || industry.trim().isEmpty()) {
            throw new IllegalArgumentException("Company industry cannot be null or empty.");
        }
        this.industry = industry.trim();
    }

    /**
     * Повертає внутрішню колекцію унікальних позицій працівників компанії.
     *
     * @return список працівників {@link ArrayList}
     */
    public ArrayList<Employee> getEmployees() {
        return employees;
    }

    /**
     * Повертає колекцію кількостей працівників для кожної позиції.
     *
     * @return список кількостей {@link ArrayList} з об’єктами {@link Integer}
     */
    public ArrayList<Integer> getQuantities() {
        return quantities;
    }

    /**
     * Повертає новий список працівників, відсортований за природним порядком
     * ({@link Employee#compareTo(Employee)}), не змінюючи вихідну колекцію {@link #employees}
     * та її відповідність до паралельного списку кількостей {@link #quantities}.
     *
     * @return відсортована копія списку працівників
     */
    public ArrayList<Employee> getSortedEmployees() {
        ArrayList<Employee> sortedEmployees = new ArrayList<Employee>(employees);
        Collections.sort(sortedEmployees);
        return sortedEmployees;
    }

    /**
     * Повертає новий список працівників, відсортований за переданим компаратором
     * ({@link Comparator}), не змінюючи вихідну колекцію {@link #employees}
     * та її відповідність до паралельного списку кількостей {@link #quantities}.
     *
     * @param comparator критерій порівняння працівників
     * @return відсортована копія списку працівників
     * @throws IllegalArgumentException якщо {@code comparator} дорівнює null
     */
    public ArrayList<Employee> getSortedEmployees(Comparator<Employee> comparator) {
        if (comparator == null) {
            throw new IllegalArgumentException("Comparator cannot be null.");
        }
        ArrayList<Employee> sortedEmployees = new ArrayList<Employee>(employees);
        Collections.sort(sortedEmployees, comparator);
        return sortedEmployees;
    }

    /**
     * Додає працівника із вказаною кількістю до колекції компанії.
     * Якщо ідентичний об’єкт уже наявний у колекції, збільшує його поточну кількість.
     *
     * @param emp      об’єкт конкретного підкласу {@link Employee}
     * @param quantity кількість працівників для додавання (має бути більшою за 0)
     * @throws IllegalArgumentException якщо працівник дорівнює null або кількість менша за 1
     */
    public void addNewEmployee(Employee emp, int quantity) {
        if (emp == null) {
            throw new IllegalArgumentException("Employee cannot be null.");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0.");
        }

        int existingIndex = employees.indexOf(emp);
        if (existingIndex >= 0) {
            Integer currentQuantity = quantities.get(existingIndex);
            Integer updatedQuantity = Integer.valueOf(currentQuantity.intValue() + quantity);
            quantities.set(existingIndex, updatedQuantity);
        } else {
            employees.add(emp);
            quantities.add(Integer.valueOf(quantity));
        }
    }

    /**
     * Модифікує наявний об’єкт працівника у колекції, замінюючи його на {@code newObject}.
     * Пошук здійснюється за допомогою {@link Employee#equals(Object)}.
     * Якщо оновлений об’єкт повністю збігається з іншим наявним записом,
     * кількості обох позицій об’єднуються для збереження узгодженості колекції.
     *
     * @param existingObject поточний об’єкт працівника, який потрібно змінити
     * @param newObject      новий об’єкт працівника з оновленими значеннями полів
     * @return {@code true}, якщо оновлення виконано; {@code false}, якщо об’єкт не знайдено або передано null
     */
    public boolean update(Employee existingObject, Employee newObject) {
        if (existingObject == null || newObject == null) {
            return false;
        }

        int existingIndex = employees.indexOf(existingObject);
        if (existingIndex < 0) {
            return false;
        }

        int duplicateIndex = employees.indexOf(newObject);
        if (duplicateIndex >= 0 && duplicateIndex != existingIndex) {
            Integer existingQuantity = quantities.get(existingIndex);
            Integer duplicateQuantity = quantities.get(duplicateIndex);
            Integer mergedQuantity = Integer.valueOf(duplicateQuantity.intValue() + existingQuantity.intValue());
            quantities.set(duplicateIndex, mergedQuantity);
            employees.remove(existingIndex);
            quantities.remove(existingIndex);
            return true;
        }

        employees.set(existingIndex, newObject);
        return true;
    }

    /**
     * Видаляє об’єкт працівника з колекції компанії разом із відповідним записом кількості
     * у паралельному списку {@link #quantities}.
     *
     * @param existingObject об’єкт працівника, який потрібно видалити
     * @return {@code true}, якщо видалення виконано; {@code false}, якщо об’єкт не знайдено або передано null
     */
    public boolean delete(Employee existingObject) {
        if (existingObject == null) {
            return false;
        }

        int existingIndex = employees.indexOf(existingObject);
        if (existingIndex < 0) {
            return false;
        }

        employees.remove(existingIndex);
        quantities.remove(existingIndex);
        return true;
    }

    /**
     * Повертає кількість працівників для заданого об’єкта в колекції компанії.
     *
     * @param emp об’єкт працівника
     * @return кількість працівників або 0, якщо об’єкт не знайдено
     */
    public int getEmployeeQuantity(Employee emp) {
        int index = employees.indexOf(emp);
        if (index >= 0) {
            return quantities.get(index).intValue();
        }
        return 0;
    }

    /**
     * Обчислює загальну чисельність штату компанії з урахуванням кількості на кожній позиції.
     *
     * @return сумарна кількість працівників
     */
    public int getTotalStaffCount() {
        int total = 0;
        for (int i = 0; i < quantities.size(); i++) {
            total += quantities.get(i).intValue();
        }
        return total;
    }

    /**
     * Виконує пошук об’єктів у колекції компанії за частковим збігом імені без урахування регістру.
     * Не змінює структуру вихідної колекції.
     *
     * @param nameQuery рядок пошуку за ім’ям
     * @return новий список {@link ArrayList} зі знайденими об’єктами
     */
    public ArrayList<Employee> searchByName(String nameQuery) {
        ArrayList<Employee> matchingEmployees = new ArrayList<Employee>();
        if (nameQuery == null || nameQuery.trim().isEmpty()) {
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
     * Виконує пошук об’єктів у колекції компанії за заданим відділом.
     * Не змінює структуру вихідної колекції.
     *
     * @param targetDepartment шуканий відділ {@link Department}
     * @return новий список {@link ArrayList} зі знайденими об’єктами
     */
    public ArrayList<Employee> searchByDepartment(Department targetDepartment) {
        ArrayList<Employee> matchingEmployees = new ArrayList<Employee>();
        if (targetDepartment == null) {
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
     * Виконує пошук об’єктів у колекції компанії за діапазоном місячної зарплати (включно).
     * Не змінює структуру вихідної колекції.
     *
     * @param minSalary мінімальна межа зарплати
     * @param maxSalary максимальна межа зарплати
     * @return новий список {@link ArrayList} зі знайденими об’єктами
     */
    public ArrayList<Employee> searchBySalaryRange(double minSalary, double maxSalary) {
        ArrayList<Employee> matchingEmployees = new ArrayList<Employee>();
        if (minSalary > maxSalary) {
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
     * Виконує пошук об’єктів у колекції компанії за конкретним класом в ієрархії.
     * Не змінює структуру вихідної колекції.
     *
     * @param targetClassName проста назва класу (наприклад, {@code "Manager"} або {@code "Intern"})
     * @return новий список {@link ArrayList} зі знайденими об’єктами
     */
    public ArrayList<Employee> searchByEmployeeType(String targetClassName) {
        ArrayList<Employee> matchingEmployees = new ArrayList<Employee>();
        if (targetClassName == null || targetClassName.trim().isEmpty()) {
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
     * Зчитує дані компанії та її працівників із текстового файлу {@code fileName},
     * створює об’єкт {@link Company} та заповнює колекцію через {@link #addNewEmployee(Employee, int)}.
     *
     * @param fileName шлях до текстового файлу
     * @return створений та наповнений об’єкт {@link Company}
     */
    public static Company loadFromTextFile(String fileName) {
        File file = new File(fileName);
        if (!file.exists()) {
            System.out.println("Warning: file '" + fileName + "' not found. Creating default Company.");
            return new Company("SumDU Tech Solutions", "Sumy, Ukraine", "Information Technology");
        }

        Company company = null;
        try (BufferedReader reader = new BufferedReader(new FileReader(file, StandardCharsets.UTF_8))) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                String trimmedLine = line.trim();
                if (trimmedLine.isEmpty() || trimmedLine.startsWith("#")) {
                    continue;
                }

                String[] parts = trimmedLine.split(";");
                if ("COMPANY".equalsIgnoreCase(parts[0].trim())) {
                    if (parts.length < 4) {
                        throw new IllegalArgumentException("Invalid COMPANY header at line " + lineNumber);
                    }
                    company = new Company(parts[1].trim(), parts[2].trim(), parts[3].trim());
                    continue;
                }

                if (company == null) {
                    company = new Company("SumDU Tech Solutions", "Sumy, Ukraine", "Information Technology");
                }

                try {
                    parseAndAddEmployeeLine(company, parts);
                } catch (IllegalArgumentException e) {
                    System.out.println("Warning: skipped invalid record at line " + lineNumber + " (" + e.getMessage() + ").");
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file '" + fileName + "': " + e.getMessage());
        }

        if (company == null) {
            company = new Company("SumDU Tech Solutions", "Sumy, Ukraine", "Information Technology");
        }

        System.out.println("Loaded company '" + company.getCompanyName() + "' with "
                + company.getEmployees().size() + " unique position(s) (total staff: "
                + company.getTotalStaffCount() + ") from '" + fileName + "'.");
        return company;
    }

    /**
     * Зберігає атрибути компанії та актуальну колекцію працівників із їхніми кількостями у текстовий файл.
     *
     * @param company  об’єкт компанії для збереження
     * @param fileName шлях до цільового текстового файлу
     */
    public static void saveToTextFile(Company company, String fileName) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, StandardCharsets.UTF_8))) {
            writer.write("COMPANY;" + company.getCompanyName() + ";" + company.getLocation() + ";" + company.getIndustry());
            writer.newLine();

            ArrayList<Employee> list = company.getEmployees();
            ArrayList<Integer> counts = company.getQuantities();
            for (int i = 0; i < list.size(); i++) {
                Employee emp = list.get(i);
                int quantity = counts.get(i).intValue();
                writer.write(formatEmployeeLine(emp, quantity));
                writer.newLine();
            }
            System.out.println("Saved company '" + company.getCompanyName() + "' (" + list.size()
                    + " record(s)) to '" + fileName + "'.");
        } catch (IOException e) {
            System.out.println("Error writing to file '" + fileName + "': " + e.getMessage());
        }
    }

    /**
     * Розбирає рядок текстового файлу, створює відповідний об’єкт конкретного підкласу ієрархії
     * та додає його до компанії методом {@link #addNewEmployee(Employee, int)}.
     *
     * @param company об’єкт компанії
     * @param parts   масив полів рядка, розділених крапкою з комою
     */
    private static void parseAndAddEmployeeLine(Company company, String[] parts) {
        String type = parts[0].trim();
        if ("Employee".equals(type)) {
            throw new IllegalArgumentException("Base class 'Employee' is abstract and cannot be instantiated.");
        }
        if ("ContractEmployee".equals(type) && parts.length == 10) {
            Employee emp = new ContractEmployee(
                    parts[1].trim(),
                    parts[2].trim(),
                    Department.valueOf(parts[3].trim()),
                    parts[4].trim(),
                    Double.parseDouble(parts[5].trim()),
                    Integer.parseInt(parts[6].trim()),
                    Integer.parseInt(parts[7].trim()),
                    Double.parseDouble(parts[8].trim())
            );
            int quantity = Integer.parseInt(parts[9].trim());
            company.addNewEmployee(emp, quantity);
            return;
        }
        if ("FullTimeEmployee".equals(type) && parts.length == 10) {
            Employee emp = new FullTimeEmployee(
                    parts[1].trim(),
                    parts[2].trim(),
                    Department.valueOf(parts[3].trim()),
                    parts[4].trim(),
                    Double.parseDouble(parts[5].trim()),
                    Integer.parseInt(parts[6].trim()),
                    Double.parseDouble(parts[7].trim()),
                    Integer.parseInt(parts[8].trim())
            );
            int quantity = Integer.parseInt(parts[9].trim());
            company.addNewEmployee(emp, quantity);
            return;
        }
        if ("Manager".equals(type) && parts.length == 12) {
            Employee emp = new Manager(
                    parts[1].trim(),
                    parts[2].trim(),
                    Department.valueOf(parts[3].trim()),
                    parts[4].trim(),
                    Double.parseDouble(parts[5].trim()),
                    Integer.parseInt(parts[6].trim()),
                    Double.parseDouble(parts[7].trim()),
                    Integer.parseInt(parts[8].trim()),
                    Integer.parseInt(parts[9].trim()),
                    Double.parseDouble(parts[10].trim())
            );
            int quantity = Integer.parseInt(parts[11].trim());
            company.addNewEmployee(emp, quantity);
            return;
        }
        if ("Intern".equals(type) && parts.length == 10) {
            Employee emp = new Intern(
                    parts[1].trim(),
                    parts[2].trim(),
                    Department.valueOf(parts[3].trim()),
                    parts[4].trim(),
                    Double.parseDouble(parts[5].trim()),
                    Integer.parseInt(parts[6].trim()),
                    parts[7].trim(),
                    Integer.parseInt(parts[8].trim())
            );
            int quantity = Integer.parseInt(parts[9].trim());
            company.addNewEmployee(emp, quantity);
            return;
        }
        throw new IllegalArgumentException("Unknown type or invalid field count for '" + type + "'");
    }

    /**
     * Формує рядок тексту для запису працівника та його кількості у файл {@code input.txt}.
     *
     * @param emp      об’єкт працівника
     * @param quantity кількість працівників
     * @return відформатований рядок із роздільником {@code ;}
     */
    private static String formatEmployeeLine(Employee emp, int quantity) {
        String base = emp.getClass().getSimpleName() + ";"
                + emp.getName() + ";"
                + emp.getPosition() + ";"
                + emp.getDepartment().name() + ";"
                + emp.getEmail() + ";"
                + emp.getSalary() + ";"
                + emp.getExperienceYears();

        if (emp instanceof ContractEmployee) {
            ContractEmployee c = (ContractEmployee) emp;
            return base + ";" + c.getContractDurationMonths() + ";" + c.getProjectCompletionBonus() + ";" + quantity;
        }
        if (emp instanceof Manager) {
            Manager m = (Manager) emp;
            return base + ";" + m.getAnnualBonus() + ";" + m.getPaidVacationDays()
                    + ";" + m.getTeamSize() + ";" + m.getLeadershipAllowance() + ";" + quantity;
        }
        if (emp instanceof FullTimeEmployee) {
            FullTimeEmployee f = (FullTimeEmployee) emp;
            return base + ";" + f.getAnnualBonus() + ";" + f.getPaidVacationDays() + ";" + quantity;
        }
        if (emp instanceof Intern) {
            Intern intern = (Intern) emp;
            return base + ";" + intern.getUniversityName() + ";" + intern.getMentorshipDurationWeeks() + ";" + quantity;
        }
        return base + ";" + quantity;
    }

    @Override
    public String toString() {
        return "Company{" +
                "companyName='" + companyName + '\'' +
                ", location='" + location + '\'' +
                ", industry='" + industry + '\'' +
                ", uniquePositions=" + employees.size() +
                ", totalStaffCount=" + getTotalStaffCount() +
                '}';
    }
}