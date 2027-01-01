package ua.edu.sumdu.lab18;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Автотести JUnit 5 для перевірки кидання власних винятків
 * {@link ObjectNotFoundException} і {@link InvalidFieldValueException}
 * у класах {@link Company} та {@link Employee}.
 */
public class CompanyExceptionTest {

    @Test
    void shouldThrowObjectNotFoundExceptionWhenDeletingNonExistingEmployee() {
        Company company = new Company("SumDU Tech Solutions", "Sumy, Ukraine", "Software Engineering");
        Employee missingEmployee = new FullTimeEmployee(
                "Ivan Petrenko",
                "System Administrator",
                Department.IT,
                "ivan@company.com",
                35000.0,
                2,
                15000.0,
                24
        );

        assertThrows(ObjectNotFoundException.class, () -> company.delete(missingEmployee));
    }

    @Test
    void shouldThrowObjectNotFoundExceptionWhenUpdatingNonExistingEmployee() {
        Company company = new Company("SumDU Tech Solutions", "Sumy, Ukraine", "Software Engineering");
        Employee missingEmployee = new ContractEmployee(
                "Olena Kovalenko",
                "Frontend Developer",
                Department.IT,
                "olena@company.com",
                40000.0,
                3,
                6,
                15000.0
        );
        Employee updatedEmployee = new ContractEmployee(
                "Olena Kovalenko",
                "Senior Frontend Developer",
                Department.IT,
                "olena@company.com",
                50000.0,
                4,
                12,
                20000.0
        );

        assertThrows(ObjectNotFoundException.class, () -> company.update(missingEmployee, updatedEmployee));
    }

    @Test
    void shouldThrowInvalidFieldValueExceptionWhenSalaryIsNegative() {
        assertThrows(InvalidFieldValueException.class, () -> new FullTimeEmployee(
                "Petro Ivanov",
                "Financial Analyst",
                Department.FINANCE,
                "petro@company.com",
                -5000.0,
                4,
                20000.0,
                24
        ));
    }

    @Test
    void shouldThrowInvalidFieldValueExceptionWhenEmailIsInvalid() {
        Employee employee = new FullTimeEmployee(
                "Ivan Petrenko",
                "System Administrator",
                Department.IT,
                "ivan@company.com",
                35000.0,
                2,
                15000.0,
                24
        );

        assertThrows(InvalidFieldValueException.class, () -> employee.setEmail("invalid-email"));
    }

    @Test
    void shouldThrowInvalidFieldValueExceptionWhenAddingWithInvalidQuantity() {
        Company company = new Company("SumDU Tech Solutions", "Sumy, Ukraine", "Software Engineering");
        Employee employee = new Intern(
                "Sofiia Bondar",
                "Java Backend Intern",
                Department.IT,
                "sofiia@company.com",
                12000.0,
                0,
                "Sumy State University",
                12
        );

        assertThrows(InvalidFieldValueException.class, () -> company.addNewEmployee(employee, 0));
    }

    @Test
    void shouldThrowInvalidFieldValueExceptionWhenUpdatingWithNull() {
        Company company = new Company("SumDU Tech Solutions", "Sumy, Ukraine", "Software Engineering");
        Employee employee = new Manager(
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
        company.addNewEmployee(employee, 1);

        assertThrows(InvalidFieldValueException.class, () -> company.update(employee, null));
    }
}