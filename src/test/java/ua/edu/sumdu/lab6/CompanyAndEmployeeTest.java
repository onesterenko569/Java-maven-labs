package ua.edu.sumdu.lab6;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Модульні тести для перевірки конструктора копіювання, статичного лічильника,
 * перерахування {@link Department} та агрегації у класі {@link Company}.
 */
class CompanyAndEmployeeTest {

    /**
     * Перевіряє роботу конструктора копіювання та викидання винятку при передачі {@code null}.
     */
    @Test
    void shouldCopyEmployeeCorrectlyAndThrowOnNull() {
        Employee original = new Employee(
                "Ivan Petrenko",
                "Java Developer",
                Department.IT,
                "ivan@company.com",
                45000.0,
                3
        );
        Employee copy = new Employee(original);

        assertEquals(original, copy);
        assertNotSame(original, copy);
        assertThrows(IllegalArgumentException.class, () -> new Employee(null));
    }

    /**
     * Перевіряє збільшення статичного лічильника створених об'єктів при звичайному створенні та копіюванні,
     * а також його незмінність у разі помилки валідації.
     */
    @Test
    void shouldIncrementStaticCounterOnlyForValidEmployees() {
        int initialCount = Employee.getEmployeeCount();

        Employee first = new Employee(
                "Olena Kovalenko",
                "QA Engineer",
                Department.OPERATIONS,
                "olena@company.com",
                38000.0,
                2
        );
        assertEquals(initialCount + 1, Employee.getEmployeeCount());

        Employee second = new Employee(first);
        assertEquals(initialCount + 2, Employee.getEmployeeCount());

        assertThrows(IllegalArgumentException.class, () ->
                new Employee("", "Manager", Department.HR, "hr@company.com", 30000.0, 1)
        );
        assertEquals(initialCount + 2, Employee.getEmployeeCount());
    }

    /**
     * Перевіряє агрегацію працівників у класі {@link Company}, дублювання та валідацію параметрів.
     */
    @Test
    void shouldAggregateAndDuplicateEmployeesInCompany() {
        Company company = new Company("SumDU Tech");
        Employee emp = new Employee(
                "Petro Ivanov",
                "Financial Analyst",
                Department.FINANCE,
                "petro@company.com",
                42000.0,
                4
        );

        company.addEmployee(emp);
        assertEquals(1, company.getCompanySize());

        Employee duplicated = company.duplicateEmployee(0);
        assertEquals(2, company.getCompanySize());
        assertEquals(emp, duplicated);
        assertNotSame(emp, duplicated);

        assertThrows(IllegalArgumentException.class, () -> company.addEmployee(null));
        assertThrows(IndexOutOfBoundsException.class, () -> company.duplicateEmployee(5));
        assertThrows(IllegalArgumentException.class, () ->
                new Employee("Test", "Dev", null, "test@company.com", 20000.0, 1)
        );
    }
}