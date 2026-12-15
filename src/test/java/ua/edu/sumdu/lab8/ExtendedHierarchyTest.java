package ua.edu.sumdu.lab8;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Модульні тести для перевірки розширеної 5-класової ієрархії,
 * валідації нових атрибутів у {@link Manager} та {@link Intern}
 * і поліморфної обробки об'єктів у колекції {@link ArrayList}.
 */
class ExtendedHierarchyTest {

    /**
     * Перевіряє розрахунок річної компенсації та валідацію параметрів для {@link Manager}.
     */
    @Test
    void shouldCalculateCompensationAndValidateManager() {
        Manager manager = new Manager(
                "Andrii Melnyk",
                "Engineering Manager",
                Department.OPERATIONS,
                "andrii@company.com",
                65000.0,
                7,
                40000.0,
                28,
                12,
                30000.0
        );

        assertEquals(850000.0, manager.calculateTotalCompensation(), 0.001);
        assertTrue(manager.toString().startsWith("Manager{"));

        assertThrows(IllegalArgumentException.class, () ->
                new Manager("Test", "Mgr", Department.IT, "t@c.com", 50000.0, 5, 10000.0, 24, 0, 5000.0)
        );
        assertThrows(IllegalArgumentException.class, () ->
                new Manager("Test", "Mgr", Department.IT, "t@c.com", 50000.0, 5, 10000.0, 24, 10, -1000.0)
        );
    }

    /**
     * Перевіряє розрахунок компенсації за період стажування та валідацію параметрів для {@link Intern}.
     */
    @Test
    void shouldCalculateCompensationAndValidateIntern() {
        Intern intern = new Intern(
                "Sofiia Bondar",
                "Java Backend Intern",
                Department.IT,
                "sofiia@company.com",
                12000.0,
                0,
                "Sumy State University",
                12
        );

        assertEquals(36000.0, intern.calculateTotalCompensation(), 0.001);
        assertTrue(intern.toString().startsWith("Intern{"));

        assertThrows(IllegalArgumentException.class, () ->
                new Intern("Test", "Intern", Department.IT, "t@c.com", 10000.0, 0, "   ", 8)
        );
        assertThrows(IllegalArgumentException.class, () ->
                new Intern("Test", "Intern", Department.IT, "t@c.com", 10000.0, 0, "SumDU", 0)
        );
    }

    /**
     * Перевіряє зберігання та поліморфну обробку всіх 5 класів ієрархії
     * в одній колекції {@link ArrayList}.
     */
    @Test
    void shouldProcessAllFiveHierarchyTypesPolymorphicallyInArrayList() {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Ivan Petrenko", "SysAdmin", Department.IT, "ivan@company.com", 35000.0, 2));
        employees.add(new ContractEmployee("Olena Kovalenko", "Frontend", Department.IT, "olena@company.com", 40000.0, 3, 6, 15000.0));
        employees.add(new FullTimeEmployee("Petro Ivanov", "Analyst", Department.FINANCE, "petro@company.com", 45000.0, 4, 20000.0, 24));
        employees.add(new Manager("Andrii Melnyk", "Manager", Department.OPERATIONS, "andrii@company.com", 65000.0, 7, 40000.0, 28, 12, 30000.0));
        employees.add(new Intern("Sofiia Bondar", "Java Intern", Department.IT, "sofiia@company.com", 12000.0, 0, "Sumy State University", 12));

        assertEquals(5, employees.size());
        assertEquals(420000.0, employees.get(0).calculateTotalCompensation(), 0.001);
        assertEquals(255000.0, employees.get(1).calculateTotalCompensation(), 0.001);
        assertEquals(560000.0, employees.get(2).calculateTotalCompensation(), 0.001);
        assertEquals(850000.0, employees.get(3).calculateTotalCompensation(), 0.001);
        assertEquals(36000.0, employees.get(4).calculateTotalCompensation(), 0.001);
    }
}