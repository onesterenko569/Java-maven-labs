package ua.edu.sumdu.lab4;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // зчитуємо кількість працівників з клавіатури
        int count = readIntInRange(scanner, "Enter the number of employees: ", 1);

        // створюємо динамічний список для зберігання об'єктів Employee
        List<Employee> employees = new ArrayList<>(count);

        // заповнюємо список даними з клавіатури
        for (int i = 0; i < count; i++) {
            System.out.println("\n--- Employee #" + (i + 1) + " ---");
            String name = readNonEmptyString(scanner, "Enter full name: ");
            String position = readNonEmptyString(scanner, "Enter position: ");
            double salary = readNonNegativeDouble(scanner, "Enter salary: ");
            int experience = readIntInRange(scanner, "Enter experience (years): ", 0);

            employees.add(new Employee(name, position, salary, experience));
        }

        // виводимо інформацію про всі створені об'єкти через toString()
        System.out.println("\n=== Created Employees ===");
        for (Employee employee : employees) {
            System.out.println(employee.toString());
        }

        scanner.close();
    }

    // метод для безпечного зчитування непорожнього рядка
    private static String readNonEmptyString(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Error: value cannot be empty. Try again.");
        }
    }

    // метод для безпечного зчитування цілого числа не меншого за min
    private static int readIntInRange(Scanner scanner, String prompt, int min) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value >= min) {
                    return value;
                }
                System.out.println("Error: number must be >= " + min + ". Try again.");
            } catch (NumberFormatException e) {
                System.out.println("Error: invalid integer format. Try again.");
            }
        }
    }

    // метод для безпечного зчитування невід'ємного дробового числа
    private static double readNonNegativeDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim().replace(',', '.');
            try {
                double value = Double.parseDouble(input);
                if (value >= 0) {
                    return value;
                }
                System.out.println("Error: value cannot be negative. Try again.");
            } catch (NumberFormatException e) {
                System.out.println("Error: invalid number format. Try again.");
            }
        }
    }
}