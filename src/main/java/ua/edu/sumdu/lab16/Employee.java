package ua.edu.sumdu.lab16;

import java.util.Objects;
import java.util.UUID;

/**
 * Абстрактний базовий клас предметної області, що описує працівника компанії,
 * реалізує природне сортування за ПІБ через інтерфейс {@link Comparable}
 * та ідентифікацію об’єктів через інтерфейс {@link Identifiable}.
 */
public abstract class Employee implements Comparable<Employee>, Identifiable {
    private final UUID uuid;
    private String classType;
    private String name;
    private String position;
    private Department department;
    private String email;
    private double salary;
    private int experienceYears;

    /**
     * Створює новий об’єкт працівника із заданими параметрами, виконує їх валідацію
     * та автоматично генерує унікальний ідентифікатор {@link UUID}.
     *
     * @param name            повне ім’я працівника
     * @param position        посада
     * @param department      відділ компанії
     * @param email           електронна пошта
     * @param salary          місячна заробітна плата
     * @param experienceYears стаж роботи у роках
     * @throws IllegalArgumentException якщо хоча б один із параметрів має некоректне значення
     */
    public Employee(String name, String position, Department department, String email, double salary, int experienceYears) {
        this.uuid = UUID.randomUUID();
        this.classType = getClass().getSimpleName();
        setName(name);
        setPosition(position);
        setDepartment(department);
        setEmail(email);
        setSalary(salary);
        setExperienceYears(experienceYears);
    }

    /**
     * Повертає унікальний ідентифікатор працівника.
     *
     * @return ідентифікатор {@link UUID}
     */
    @Override
    public UUID getUuid() {
        return uuid;
    }

    /**
     * Повертає назву конкретного класу в ієрархії для серіалізації та відновлення з JSON.
     *
     * @return назва класу об’єкта
     */
    public String getClassType() {
        return classType;
    }

    /**
     * Повертає повне ім’я працівника.
     *
     * @return повне ім’я
     */
    public String getName() {
        return name;
    }

    /**
     * Встановлює повне ім’я працівника.
     *
     * @param name повне ім’я
     * @throws IllegalArgumentException якщо ім’я порожнє або дорівнює null
     */
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty.");
        }
        this.name = name.trim();
    }

    /**
     * Повертає посаду працівника.
     *
     * @return посада
     */
    public String getPosition() {
        return position;
    }

    /**
     * Встановлює посаду працівника.
     *
     * @param position посада
     * @throws IllegalArgumentException якщо посада порожня або дорівнює null
     */
    public void setPosition(String position) {
        if (position == null || position.trim().isEmpty()) {
            throw new IllegalArgumentException("Position cannot be null or empty.");
        }
        this.position = position.trim();
    }

    /**
     * Повертає відділ працівника.
     *
     * @return відділ компанії
     */
    public Department getDepartment() {
        return department;
    }

    /**
     * Встановлює відділ працівника.
     *
     * @param department відділ компанії
     * @throws IllegalArgumentException якщо відділ дорівнює null
     */
    public void setDepartment(Department department) {
        if (department == null) {
            throw new IllegalArgumentException("Department cannot be null.");
        }
        this.department = department;
    }

    /**
     * Повертає електронну пошту працівника.
     *
     * @return електронна пошта
     */
    public String getEmail() {
        return email;
    }

    /**
     * Встановлює електронну пошту працівника.
     *
     * @param email електронна пошта
     * @throws IllegalArgumentException якщо пошта порожня, дорівнює null або має некоректний формат
     */
    public void setEmail(String email) {
        if (email == null || email.trim().isEmpty() || !email.trim().matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            throw new IllegalArgumentException("Invalid email format.");
        }
        this.email = email.trim();
    }

    /**
     * Повертає місячну заробітну плату працівника.
     *
     * @return заробітна плата
     */
    public double getSalary() {
        return salary;
    }

    /**
     * Встановлює місячну заробітну плату працівника.
     *
     * @param salary заробітна плата
     * @throws IllegalArgumentException якщо заробітна плата від’ємна або не є коректним числом
     */
    public void setSalary(double salary) {
        if (Double.isNaN(salary) || Double.isInfinite(salary) || salary < 0) {
            throw new IllegalArgumentException("Salary cannot be negative.");
        }
        this.salary = salary;
    }

    /**
     * Повертає стаж роботи у роках.
     *
     * @return стаж роботи
     */
    public int getExperienceYears() {
        return experienceYears;
    }

    /**
     * Встановлює стаж роботи у роках.
     *
     * @param experienceYears стаж роботи
     * @throws IllegalArgumentException якщо стаж менший за 0 або більший за 70 років
     */
    public void setExperienceYears(int experienceYears) {
        if (experienceYears < 0 || experienceYears > 70) {
            throw new IllegalArgumentException("Experience years must be between 0 and 70.");
        }
        this.experienceYears = experienceYears;
    }

    /**
     * Обчислює базову річну компенсацію працівника (12 місячних окладів).
     * Перевизначається у похідних класах для врахування специфічних виплат.
     *
     * @return загальна сума виплат
     */
    public double calculateTotalCompensation() {
        return salary * 12;
    }

    /**
     * Порівнює поточного працівника з іншим за повним ім’ям ({@code name}) без урахування регістру.
     * За однакових імен застосовує послідовні додаткові критерії для однозначного й стабільного порядку.
     *
     * @param other інший об’єкт працівника для порівняння
     * @return від’ємне число, нуль або додатне число відповідно до порядку сортування
     * @throws NullPointerException якщо переданий об’єкт дорівнює null
     */
    @Override
    public int compareTo(Employee other) {
        if (other == null) {
            throw new NullPointerException("Cannot compare Employee with null.");
        }

        int nameIgnoreCaseComparison = this.name.compareToIgnoreCase(other.name);
        if (nameIgnoreCaseComparison != 0) {
            return nameIgnoreCaseComparison;
        }

        int nameExactComparison = this.name.compareTo(other.name);
        if (nameExactComparison != 0) {
            return nameExactComparison;
        }

        int positionIgnoreCaseComparison = this.position.compareToIgnoreCase(other.position);
        if (positionIgnoreCaseComparison != 0) {
            return positionIgnoreCaseComparison;
        }

        int positionExactComparison = this.position.compareTo(other.position);
        if (positionExactComparison != 0) {
            return positionExactComparison;
        }

        int departmentComparison = this.department.name().compareTo(other.department.name());
        if (departmentComparison != 0) {
            return departmentComparison;
        }

        int emailIgnoreCaseComparison = this.email.compareToIgnoreCase(other.email);
        if (emailIgnoreCaseComparison != 0) {
            return emailIgnoreCaseComparison;
        }

        int emailExactComparison = this.email.compareTo(other.email);
        if (emailExactComparison != 0) {
            return emailExactComparison;
        }

        int salaryComparison = Double.compare(this.salary, other.salary);
        if (salaryComparison != 0) {
            return salaryComparison;
        }

        int experienceComparison = Integer.compare(this.experienceYears, other.experienceYears);
        if (experienceComparison != 0) {
            return experienceComparison;
        }

        return this.getClass().getSimpleName().compareTo(other.getClass().getSimpleName());
    }

    /**
     * Повертає рядкове подання базового об’єкта працівника включно з {@link UUID}.
     *
     * @return рядок з інформацією про працівника
     */
    @Override
    public String toString() {
        return "Employee{" +
                "uuid=" + uuid +
                ", name='" + name + '\'' +
                ", position='" + position + '\'' +
                ", department=" + department + " (" + department.getTitle() + ")" +
                ", email='" + email + '\'' +
                ", salary=" + salary +
                ", experienceYears=" + experienceYears +
                ", totalCompensation=" + calculateTotalCompensation() +
                '}';
    }

    /**
     * Порівнює поточний об’єкт працівника з іншим об’єктом на рівність за предметними полями
     * (без {@code uuid}, щоб зберегти агрегування однакових позицій у {@link Company}).
     *
     * @param o об’єкт для порівняння
     * @return true, якщо об’єкти мають однакові значення полів
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Employee employee = (Employee) o;
        return Double.compare(salary, employee.salary) == 0
                && experienceYears == employee.experienceYears
                && Objects.equals(classType, employee.classType)
                && Objects.equals(name, employee.name)
                && Objects.equals(position, employee.position)
                && department == employee.department
                && Objects.equals(email, employee.email);
    }

    /**
     * Обчислює хеш-код об’єкта на основі предметних полів (без {@code uuid}).
     *
     * @return хеш-код об’єкта
     */
    @Override
    public int hashCode() {
        return Objects.hash(classType, name, position, department, email, salary, experienceYears);
    }
}