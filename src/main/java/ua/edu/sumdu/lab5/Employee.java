package ua.edu.sumdu.lab5;

import java.util.Objects;

/**
 * Клас предметної області, що описує працівника компанії з перевіркою коректності даних.
 */
public class Employee {
    private String name;
    private String position;
    private String department;
    private String email;
    private double salary;
    private int experienceYears;

    /**
     * Створює новий об'єкт працівника із заданими параметрами та виконує їх валідацію.
     *
     * @param name            повне ім'я працівника
     * @param position        посада
     * @param department      відділ
     * @param email           електронна пошта
     * @param salary          заробітна плата
     * @param experienceYears стаж роботи у роках
     * @throws IllegalArgumentException якщо хоча б один із параметрів має некоректне значення
     */
    public Employee(String name, String position, String department, String email, double salary, int experienceYears) {
        setName(name);
        setPosition(position);
        setDepartment(department);
        setEmail(email);
        setSalary(salary);
        setExperienceYears(experienceYears);
    }

    /**
     * Повертає повне ім'я працівника.
     *
     * @return повне ім'я
     */
    public String getName() {
        return name;
    }

    /**
     * Встановлює повне ім'я працівника.
     *
     * @param name повне ім'я
     * @throws IllegalArgumentException якщо ім'я порожнє або дорівнює null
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
     * Повертає назву відділу.
     *
     * @return відділ
     */
    public String getDepartment() {
        return department;
    }

    /**
     * Встановлює назву відділу.
     *
     * @param department відділ
     * @throws IllegalArgumentException якщо назва відділу порожня або дорівнює null
     */
    public void setDepartment(String department) {
        if (department == null || department.trim().isEmpty()) {
            throw new IllegalArgumentException("Department cannot be null or empty.");
        }
        this.department = department.trim();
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
     * Повертає заробітну плату працівника.
     *
     * @return заробітна плата
     */
    public double getSalary() {
        return salary;
    }

    /**
     * Встановлює заробітну плату працівника.
     *
     * @param salary заробітна плата
     * @throws IllegalArgumentException якщо заробітна плата від'ємна або не є коректним числом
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
     * Повертає рядкове подання об'єкта працівника.
     *
     * @return рядок з інформацією про всі поля працівника
     */
    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", position='" + position + '\'' +
                ", department='" + department + '\'' +
                ", email='" + email + '\'' +
                ", salary=" + salary +
                ", experienceYears=" + experienceYears +
                '}';
    }

    /**
     * Порівнює поточний об'єкт працівника з іншим об'єктом на рівність.
     *
     * @param o об'єкт для порівняння
     * @return true, якщо об'єкти мають однакові значення полів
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
                && Objects.equals(name, employee.name)
                && Objects.equals(position, employee.position)
                && Objects.equals(department, employee.department)
                && Objects.equals(email, employee.email);
    }

    /**
     * Обчислює хеш-код об'єкта на основі значень його полів.
     *
     * @return хеш-код об'єкта
     */
    @Override
    public int hashCode() {
        return Objects.hash(name, position, department, email, salary, experienceYears);
    }
}