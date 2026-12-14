package ua.edu.sumdu.lab6;

import java.util.ArrayList;
import java.util.List;

/**
 * Клас предметної області, що описує компанію та демонструє принцип агрегації
 * шляхом зберігання колекції працівників {@link Employee}.
 */
public class Company {
    private String name;
    private final List<Employee> employees;

    /**
     * Створює новий об'єкт компанії із заданою назвою та порожнім списком працівників.
     *
     * @param name назва компанії
     * @throws IllegalArgumentException якщо назва порожня або дорівнює null
     */
    public Company(String name) {
        setName(name);
        this.employees = new ArrayList<>();
    }

    /**
     * Повертає назву компанії.
     *
     * @return назва компанії
     */
    public String getName() {
        return name;
    }

    /**
     * Встановлює назву компанії.
     *
     * @param name назва компанії
     * @throws IllegalArgumentException якщо назва порожня або дорівнює null
     */
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Company name cannot be null or empty.");
        }
        this.name = name.trim();
    }

    /**
     * Додає наявний об'єкт працівника до штату компанії.
     *
     * @param employee об'єкт працівника для додавання
     * @throws IllegalArgumentException якщо переданий працівник дорівнює null
     */
    public void addEmployee(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee cannot be null.");
        }
        employees.add(employee);
    }

    /**
     * Створює копію працівника за індексом у списку (використовуючи конструктор копіювання)
     * та додає її до штату компанії.
     *
     * @param index індекс працівника у списку компанії (починаючи з 0)
     * @return створена копія об'єкта {@link Employee}
     * @throws IndexOutOfBoundsException якщо індекс виходить за межі списку
     */
    public Employee duplicateEmployee(int index) {
        if (index < 0 || index >= employees.size()) {
            throw new IndexOutOfBoundsException("Invalid employee index: " + index);
        }
        Employee original = employees.get(index);
        Employee copy = new Employee(original);
        employees.add(copy);
        return copy;
    }

    /**
     * Повертає копію списку всіх працівників компанії.
     *
     * @return список працівників компанії
     */
    public List<Employee> getEmployees() {
        return new ArrayList<>(employees);
    }

    /**
     * Повертає кількість працівників у поточній компанії.
     *
     * @return кількість працівників у списку компанії
     */
    public int getCompanySize() {
        return employees.size();
    }

    /**
     * Повертає рядкове подання компанії разом із переліком її працівників.
     *
     * @return форматований рядок з інформацією про компанію
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Company{name='").append(name)
                .append("', employeesCount=").append(employees.size())
                .append("}");
        for (int i = 0; i < employees.size(); i++) {
            sb.append("\n  ").append(i + 1).append(". ").append(employees.get(i).toString());
        }
        return sb.toString();
    }
}