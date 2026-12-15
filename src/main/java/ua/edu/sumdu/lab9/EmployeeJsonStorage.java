package ua.edu.sumdu.lab9;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/**
 * Утилітний клас для збереження колекції об'єктів ієрархії {@link Employee}
 * у файл формату JSON та їх відновлення під час запуску програми.
 */
public final class EmployeeJsonStorage {

    /**
     * Назва файлу за замовчуванням для збереження та завантаження даних.
     */
    public static final String DEFAULT_FILE_NAME = "input.json";

    private EmployeeJsonStorage() {
    }

    /**
     * Завантажує список працівників із вказаного JSON-файлу.
     * Некоректні або пошкоджені записи пропускаються з виведенням попередження.
     *
     * @param fileName шлях до JSON-файлу
     * @return колекція {@link ArrayList} з відновленими об'єктами ієрархії
     */
    public static ArrayList<Employee> loadFromJson(String fileName) {
        ArrayList<Employee> employees = new ArrayList<Employee>();
        File file = new File(fileName);

        if (!file.exists()) {
            System.out.println("Info: file '" + fileName + "' does not exist yet. Starting with an empty collection.");
            return employees;
        }

        Gson gson = new Gson();
        try (FileReader reader = new FileReader(file, StandardCharsets.UTF_8)) {
            JsonElement rootElement = JsonParser.parseReader(reader);
            if (rootElement == null || rootElement.isJsonNull()) {
                System.out.println("Warning: file '" + fileName + "' is empty. Starting with an empty collection.");
                return employees;
            }
            if (!rootElement.isJsonArray()) {
                System.out.println("Error: invalid JSON format in '" + fileName + "' (expected a JSON array).");
                return employees;
            }

            JsonArray jsonArray = rootElement.getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); i++) {
                JsonElement element = jsonArray.get(i);
                if (!element.isJsonObject()) {
                    System.out.println("Warning: skipped non-object entry at index " + i + ".");
                    continue;
                }

                JsonObject jsonObject = element.getAsJsonObject();
                JsonElement typeElement = jsonObject.get("classType");
                if (typeElement == null || !typeElement.isJsonPrimitive()) {
                    System.out.println("Warning: skipped entry at index " + i + " due to missing 'classType'.");
                    continue;
                }

                String classType = typeElement.getAsString();
                try {
                    Employee restored = deserializeAndValidate(gson, jsonObject, classType);
                    employees.add(restored);
                } catch (IllegalArgumentException | JsonParseException e) {
                    System.out.println("Warning: skipped corrupted record #" + (i + 1) + " (" + e.getMessage() + ").");
                }
            }

            System.out.println("Loaded " + employees.size() + " valid object(s) from '" + fileName + "'.");
        } catch (IOException e) {
            System.out.println("Error reading file '" + fileName + "': " + e.getMessage());
        } catch (JsonParseException e) {
            System.out.println("Error parsing JSON in '" + fileName + "': " + e.getMessage());
        }

        return employees;
    }

    /**
     * Зберігає актуальний вміст колекції {@link ArrayList} у JSON-файл.
     *
     * @param employees колекція працівників для збереження
     * @param fileName  шлях до цільового JSON-файлу
     */
    public static void saveToJson(ArrayList<Employee> employees, String fileName) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        try (FileWriter writer = new FileWriter(fileName, StandardCharsets.UTF_8)) {
            gson.toJson(employees, writer);
            System.out.println("Saved " + employees.size() + " object(s) to '" + fileName + "'.");
        } catch (IOException e) {
            System.out.println("Error writing to file '" + fileName + "': " + e.getMessage());
        }
    }

    /**
     * Відновлює конкретний тип об'єкта за значенням {@code classType}
     * та перевіряє коректність усіх його полів.
     *
     * @param gson       екземпляр {@link Gson}
     * @param jsonObject JSON-об'єкт запису
     * @param classType  назва класу з поля {@code classType}
     * @return валідний об'єкт ієрархії {@link Employee}
     */
    private static Employee deserializeAndValidate(Gson gson, JsonObject jsonObject, String classType) {
        if ("Employee".equals(classType)) {
            Employee employee = gson.fromJson(jsonObject, Employee.class);
            validateBaseEmployee(employee);
            return employee;
        }
        if ("ContractEmployee".equals(classType)) {
            ContractEmployee contractEmployee = gson.fromJson(jsonObject, ContractEmployee.class);
            validateBaseEmployee(contractEmployee);
            contractEmployee.setContractDurationMonths(contractEmployee.getContractDurationMonths());
            contractEmployee.setProjectCompletionBonus(contractEmployee.getProjectCompletionBonus());
            return contractEmployee;
        }
        if ("FullTimeEmployee".equals(classType)) {
            FullTimeEmployee fullTimeEmployee = gson.fromJson(jsonObject, FullTimeEmployee.class);
            validateBaseEmployee(fullTimeEmployee);
            fullTimeEmployee.setAnnualBonus(fullTimeEmployee.getAnnualBonus());
            fullTimeEmployee.setPaidVacationDays(fullTimeEmployee.getPaidVacationDays());
            return fullTimeEmployee;
        }
        if ("Manager".equals(classType)) {
            Manager manager = gson.fromJson(jsonObject, Manager.class);
            validateBaseEmployee(manager);
            manager.setAnnualBonus(manager.getAnnualBonus());
            manager.setPaidVacationDays(manager.getPaidVacationDays());
            manager.setTeamSize(manager.getTeamSize());
            manager.setLeadershipAllowance(manager.getLeadershipAllowance());
            return manager;
        }
        if ("Intern".equals(classType)) {
            Intern intern = gson.fromJson(jsonObject, Intern.class);
            validateBaseEmployee(intern);
            intern.setUniversityName(intern.getUniversityName());
            intern.setMentorshipDurationWeeks(intern.getMentorshipDurationWeeks());
            return intern;
        }
        throw new IllegalArgumentException("Unknown classType '" + classType + "'");
    }

    /**
     * Повторно перевіряє базові атрибути працівника після десеріалізації з JSON.
     *
     * @param employee десеріалізований об'єкт працівника
     */
    private static void validateBaseEmployee(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Deserialized object is null");
        }
        employee.setName(employee.getName());
        employee.setPosition(employee.getPosition());
        employee.setDepartment(employee.getDepartment());
        employee.setEmail(employee.getEmail());
        employee.setSalary(employee.getSalary());
        employee.setExperienceYears(employee.getExperienceYears());
    }
}