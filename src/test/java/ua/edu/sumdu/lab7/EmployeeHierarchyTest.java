package ua.edu.sumdu.lab7;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Модульні тести для перевірки успадкування, поліморфізму,
 * валідації параметрів похідних класів та роботи з колекцією {@link ArrayList}.
 */
class EmployeeHierarchyTest {

    /**
     * Перевіряє розрахунок компенсації та валідацію параметрів для {@link ContractEmployee}.
     */
    @Test
    void shouldCalculateCompensationAndValidateContractEmployee() {
        ContractEmployee contractEmp = new ContractEmployee(
                "Olena Kovalenko",
                "Frontend Developer",
                Department.IT,
                "olena@company.com",
                40000.0,
                3,
                6,
                15000.0
        );

        assertEquals(255000.0, contractEmp.calculateTotalCompensation(), 0.001);
        assertTrue(contractEmp.toString().startsWith("ContractEmployee{"));

        assertThrows(IllegalArgumentException.class, () ->
                new ContractEmployee("Test", "Dev", Department.IT, "t@c.com", 30000.0, 1, 0, 5000.0)
        );
        assertThrows(IllegalArgumentException.class, () ->
                new ContractEmployee("Test", "Dev", Department.IT, "t@c.com", 30000.0, 1, 12, -100.0)
        );
    }

    /**
     * Перевіряє розрахунок річної компенсації та валідацію параметрів для {@link FullTimeEmployee}.
     */
    @Test
    void shouldCalculateCompensationAndValidateFullTimeEmployee() {
        FullTimeEmployee fullTimeEmp = new FullTimeEmployee(
                "Petro Ivanov",
                "Project Manager",
                Department.OPERATIONS,
                "petro@company.com",
                50000.0,
                5,
                25000.0,
                24
        );

        assertEquals(625000.0, fullTimeEmp.calculateTotalCompensation(), 0.001);
        assertTrue(fullTimeEmp.toString().startsWith("FullTimeEmployee{"));

        assertThrows(IllegalArgumentException.class, () ->
                new FullTimeEmployee("Test", "PM", Department.HR, "t@c.com", 40000.0, 2, -500.0, 20)
        );
        assertThrows(IllegalArgumentException.class, () ->
                new FullTimeEmployee("Test", "PM", Department.HR, "t@c.com", 40000.0, 2, 1000.0, 65)
        );
    }

    /**
     * Перевіряє поліморфну обробку об'єктів базового та похідних типів
     * в одній колекції {@link ArrayList}.
     */
    @Test
    void shouldHandleDifferentEmployeeTypesPolymorphicallyInArrayList() {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Ivan Petrenko", "SysAdmin", Department.IT, "ivan@company.com", 35000.0, 2));
        employees.add(new ContractEmployee("Olena Kovalenko", "Frontend", Department.IT, "olena@company.com", 40000.0, 3, 6, 15000.0));
        employees.add(new FullTimeEmployee("Petro Ivanov", "PM", Department.OPERATIONS, "petro@company.com", 50000.0, 5, 25000.0, 24));

        assertEquals(3, employees.size());
        assertEquals(420000.0, employees.get(0).calculateTotalCompensation(), 0.001);
        assertEquals(255000.0, employees.get(1).calculateTotalCompensation(), 0.001);
        assertEquals(625000.0, employees.get(2).calculateTotalCompensation(), 0.001);
    }
}