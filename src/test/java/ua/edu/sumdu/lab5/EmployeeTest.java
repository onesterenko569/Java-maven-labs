package ua.edu.sumdu.lab5;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Модульні тести для перевірки логіки валідації та винятків класу {@link Employee}.
 */
class EmployeeTest {

    /**
     * Перевіряє успішне створення об'єкта працівника за коректних вхідних даних.
     */
    @Test
    void shouldCreateEmployeeWhenValidDataProvided() {
        Employee employee = new Employee(
                "Ivan Petrenko",
                "Java Developer",
                "Backend",
                "ivan@company.com",
                45000.0,
                3
        );

        assertEquals("Ivan Petrenko", employee.getName());
        assertEquals("Java Developer", employee.getPosition());
        assertEquals("Backend", employee.getDepartment());
        assertEquals("ivan@company.com", employee.getEmail());
        assertEquals(45000.0, employee.getSalary());
        assertEquals(3, employee.getExperienceYears());
    }

    /**
     * Перевіряє викидання винятку {@link IllegalArgumentException} при передачі некоректних значень у сетери.
     */
    @Test
    void shouldThrowExceptionWhenInvalidValueInSetter() {
        Employee employee = new Employee(
                "Ivan Petrenko",
                "Java Developer",
                "Backend",
                "ivan@company.com",
                45000.0,
                3
        );

        assertThrows(IllegalArgumentException.class, () -> employee.setSalary(-100.0));
        assertThrows(IllegalArgumentException.class, () -> employee.setExperienceYears(-1));
        assertThrows(IllegalArgumentException.class, () -> employee.setEmail("invalid-email"));
        assertThrows(IllegalArgumentException.class, () -> employee.setName("   "));
        assertThrows(IllegalArgumentException.class, () -> employee.setPosition(null));
        assertThrows(IllegalArgumentException.class, () -> employee.setDepartment(""));
    }

    /**
     * Перевіряє викидання винятку {@link IllegalArgumentException} при створенні об'єкта з некоректними параметрами.
     */
    @Test
    void shouldThrowExceptionWhenInvalidConstructorData() {
        assertThrows(IllegalArgumentException.class, () ->
                new Employee("", "Developer", "IT", "dev@company.com", 30000.0, 2)
        );
        assertThrows(IllegalArgumentException.class, () ->
                new Employee("Olena Kovalenko", "QA", "Testing", "wrong_mail", 35000.0, 2)
        );
        assertThrows(IllegalArgumentException.class, () ->
                new Employee("Olena Kovalenko", "QA", "Testing", "olena@company.com", -500.0, 2)
        );
    }
}