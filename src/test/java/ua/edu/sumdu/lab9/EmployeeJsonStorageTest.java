package ua.edu.sumdu.lab9;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Модульні тести для перевірки збереження та відновлення об'єктів
 * 5-класової ієрархії у форматі JSON та обробки некоректних даних у файлі.
 */
class EmployeeJsonStorageTest {

    @TempDir
    Path tempDir;

    /**
     * Перевіряє повний цикл збереження у JSON та відновлення об'єктів усіх 5 класів ієрархії.
     */
    @Test
    void shouldSaveAndLoadAllFiveHierarchyTypesInJson() {
        File jsonFile = tempDir.resolve("test_employees.json").toFile();
        String filePath = jsonFile.getAbsolutePath();

        ArrayList<Employee> original = new ArrayList<Employee>();
        original.add(new Employee("Ivan Petrenko", "SysAdmin", Department.IT, "ivan@company.com", 35000.0, 2));
        original.add(new ContractEmployee("Olena Kovalenko", "Frontend", Department.IT, "olena@company.com", 40000.0, 3, 6, 15000.0));
        original.add(new FullTimeEmployee("Petro Ivanov", "Analyst", Department.FINANCE, "petro@company.com", 45000.0, 4, 20000.0, 24));
        original.add(new Manager("Andrii Melnyk", "Manager", Department.OPERATIONS, "andrii@company.com", 65000.0, 7, 40000.0, 28, 12, 30000.0));
        original.add(new Intern("Sofiia Bondar", "Java Intern", Department.IT, "sofiia@company.com", 12000.0, 0, "Sumy State University", 12));

        EmployeeJsonStorage.saveToJson(original, filePath);
        ArrayList<Employee> restored = EmployeeJsonStorage.loadFromJson(filePath);

        assertEquals(5, restored.size());
        assertEquals(Employee.class, restored.get(0).getClass());
        assertEquals(ContractEmployee.class, restored.get(1).getClass());
        assertEquals(FullTimeEmployee.class, restored.get(2).getClass());
        assertEquals(Manager.class, restored.get(3).getClass());
        assertEquals(Intern.class, restored.get(4).getClass());

        for (int i = 0; i < original.size(); i++) {
            assertEquals(original.get(i), restored.get(i));
            assertEquals(
                    original.get(i).calculateTotalCompensation(),
                    restored.get(i).calculateTotalCompensation(),
                    0.001
            );
        }
    }

    /**
     * Перевіряє повернення порожньої колекції без помилок, якщо файл ще не існує.
     */
    @Test
    void shouldReturnEmptyListWhenFileDoesNotExist() {
        File missingFile = tempDir.resolve("missing.json").toFile();
        ArrayList<Employee> loaded = EmployeeJsonStorage.loadFromJson(missingFile.getAbsolutePath());

        assertNotNull(loaded);
        assertTrue(loaded.isEmpty());
    }

    /**
     * Перевіряє стійкість завантаження до пошкоджених або невалідних записів у JSON-файлі.
     */
    @Test
    void shouldSkipCorruptedRecordsAndLoadValidOnes() throws IOException {
        File corruptedFile = tempDir.resolve("corrupted.json").toFile();
        String jsonContent = "[\n" +
                "  {\n" +
                "    \"classType\": \"Employee\",\n" +
                "    \"name\": \"Ivan Petrenko\",\n" +
                "    \"position\": \"SysAdmin\",\n" +
                "    \"department\": \"IT\",\n" +
                "    \"email\": \"ivan@company.com\",\n" +
                "    \"salary\": 35000.0,\n" +
                "    \"experienceYears\": 2\n" +
                "  },\n" +
                "  {\n" +
                "    \"classType\": \"UnknownRole\",\n" +
                "    \"name\": \"Ghost User\"\n" +
                "  },\n" +
                "  {\n" +
                "    \"classType\": \"Intern\",\n" +
                "    \"name\": \"Bad Salary Intern\",\n" +
                "    \"position\": \"QA\",\n" +
                "    \"department\": \"IT\",\n" +
                "    \"email\": \"qa@company.com\",\n" +
                "    \"salary\": -500.0,\n" +
                "    \"experienceYears\": 0,\n" +
                "    \"universityName\": \"SumDU\",\n" +
                "    \"mentorshipDurationWeeks\": 8\n" +
                "  }\n" +
                "]";

        try (FileWriter writer = new FileWriter(corruptedFile, StandardCharsets.UTF_8)) {
            writer.write(jsonContent);
        }

        ArrayList<Employee> loaded = EmployeeJsonStorage.loadFromJson(corruptedFile.getAbsolutePath());
        assertEquals(1, loaded.size());
        assertEquals("Ivan Petrenko", loaded.get(0).getName());
    }
}