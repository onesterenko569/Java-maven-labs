package ua.edu.sumdu.lab5;

import java.util.Objects;

/**
 * Клас предметної області, що описує працівника компанії.
 */
public class Employee {
    private String name;
    private String position;
    private String department;
    private String email;
    private double salary;
    private int experienceYears;

    /**
     * Створює новий об'єкт працівника із заданими параметрами.
     *
     * @param name            повне ім'я працівника
     * @param position        посада
     * @param department      відділ
     * @param email           електронна пошта
     * @param salary          заробітна плата
     * @param experienceYears стаж роботи у роках
     */
    public Employee(String name, String position, String department, String email, double salary, int experienceYears) {
        this.name = name;
        this.position = position;
        this.department = department;
        this.email = email;
        this.salary = salary;
        this.experienceYears = experienceYears;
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
     */
    public void setName(String name) {
        this.name = name;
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
     */
    public void setPosition(String position) {
        this.position = position;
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
     */
    public void setDepartment(String department) {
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
     */
    public void setEmail(String email) {
        this.email = email;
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
     */
    public void setSalary(double salary) {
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
     */
    public void setExperienceYears(int experienceYears) {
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