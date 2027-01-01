package ua.edu.sumdu.lab11;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.Properties;

/**
 * Клас для зчитування параметрів підключення з конфігураційного файлу
 * та збереження об’єктів ієрархії {@link Employee} у реляційну БД PostgreSQL через JDBC.
 */
public class DatabaseManager {

    private static final String INSERT_EMPLOYEE_SQL =
            "INSERT INTO employees ("
                    + "type, name, position, department, email, salary, experience_years, quantity, "
                    + "contract_duration_months, project_completion_bonus, annual_bonus, paid_vacation_days, "
                    + "team_size, leadership_allowance, university_name, mentorship_duration_weeks"
                    + ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    private final String dbUrl;
    private final String dbUser;
    private final String dbPassword;

    /**
     * Завантажує параметри підключення до бази даних із вказаного {@code .properties} файлу.
     *
     * @param configFilePath шлях до конфігураційного файлу (передається через {@code args})
     * @throws IOException              якщо файл конфігурації не вдалося знайти або прочитати
     * @throws IllegalArgumentException якщо відсутній обов’язковий параметр підключення
     */
    public DatabaseManager(String configFilePath) throws IOException {
        if (configFilePath == null || configFilePath.trim().isEmpty()) {
            throw new IllegalArgumentException("Configuration file path cannot be null or empty.");
        }

        Properties properties = new Properties();
        try (FileInputStream fileInputStream = new FileInputStream(configFilePath.trim());
             InputStreamReader reader = new InputStreamReader(fileInputStream, StandardCharsets.UTF_8)) {
            properties.load(reader);
        }

        String url = properties.getProperty("db.url");
        String user = properties.getProperty("db.user");
        String password = properties.getProperty("db.password");

        if (url == null || url.trim().isEmpty()) {
            throw new IllegalArgumentException("Missing required property 'db.url' in " + configFilePath);
        }
        if (user == null || user.trim().isEmpty()) {
            throw new IllegalArgumentException("Missing required property 'db.user' in " + configFilePath);
        }
        if (password == null) {
            throw new IllegalArgumentException("Missing required property 'db.password' in " + configFilePath);
        }

        this.dbUrl = url.trim();
        this.dbUser = user.trim();
        this.dbPassword = password;
    }

    /**
     * Відкриває JDBC-з’єднання з базою даних PostgreSQL.
     *
     * @return активне з’єднання {@link Connection}
     * @throws SQLException якщо не вдалося встановити підключення
     */
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(dbUrl, dbUser, dbPassword);
    }

    /**
     * Перевіряє коректність параметрів підключення та доступність бази даних.
     *
     * @return {@code true}, якщо підключення успішне; {@code false} у разі помилки
     */
    public boolean testConnection() {
        try (Connection connection = getConnection()) {
            if (connection.isValid(5)) {
                System.out.println("Connected to PostgreSQL database '" + connection.getCatalog() + "'.");
                return true;
            }
            System.out.println("Database connection error: connection validation failed.");
            return false;
        } catch (SQLException e) {
            System.out.println("Database connection error: " + e.getMessage()
                    + " (SQLState: " + e.getSQLState() + ").");
            return false;
        }
    }

    /**
     * Виконує параметризований запит {@code INSERT} у таблицю {@code employees}
     * за допомогою {@link PreparedStatement} із визначенням класу через поле {@code type}.
     *
     * @param emp      об’єкт працівника ієрархії {@link Employee}
     * @param quantity кількість працівників для запису
     * @return {@code true}, якщо рядок успішно збережено в БД; {@code false} у разі помилки
     */
    public boolean insertEmployee(Employee emp, int quantity) {
        if (emp == null || quantity <= 0) {
            System.out.println("Database insert skipped: invalid employee or quantity.");
            return false;
        }

        String classType = emp.getClass().getSimpleName();
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(
                     INSERT_EMPLOYEE_SQL, Statement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, classType);
            statement.setString(2, emp.getName());
            statement.setString(3, emp.getPosition());
            statement.setString(4, emp.getDepartment().name());
            statement.setString(5, emp.getEmail());
            statement.setBigDecimal(6, BigDecimal.valueOf(emp.getSalary()));
            statement.setInt(7, emp.getExperienceYears());
            statement.setInt(8, quantity);

            statement.setNull(9, Types.INTEGER);
            statement.setNull(10, Types.NUMERIC);
            statement.setNull(11, Types.NUMERIC);
            statement.setNull(12, Types.INTEGER);
            statement.setNull(13, Types.INTEGER);
            statement.setNull(14, Types.NUMERIC);
            statement.setNull(15, Types.VARCHAR);
            statement.setNull(16, Types.INTEGER);

            if (emp instanceof ContractEmployee) {
                ContractEmployee contractEmployee = (ContractEmployee) emp;
                statement.setInt(9, contractEmployee.getContractDurationMonths());
                statement.setBigDecimal(10, BigDecimal.valueOf(contractEmployee.getProjectCompletionBonus()));
            } else if (emp instanceof Manager) {
                Manager manager = (Manager) emp;
                statement.setBigDecimal(11, BigDecimal.valueOf(manager.getAnnualBonus()));
                statement.setInt(12, manager.getPaidVacationDays());
                statement.setInt(13, manager.getTeamSize());
                statement.setBigDecimal(14, BigDecimal.valueOf(manager.getLeadershipAllowance()));
            } else if (emp instanceof FullTimeEmployee) {
                FullTimeEmployee fullTimeEmployee = (FullTimeEmployee) emp;
                statement.setBigDecimal(11, BigDecimal.valueOf(fullTimeEmployee.getAnnualBonus()));
                statement.setInt(12, fullTimeEmployee.getPaidVacationDays());
            } else if (emp instanceof Intern) {
                Intern intern = (Intern) emp;
                statement.setString(15, intern.getUniversityName());
                statement.setInt(16, intern.getMentorshipDurationWeeks());
            }

            int affectedRows = statement.executeUpdate();
            if (affectedRows > 0) {
                try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        int generatedId = generatedKeys.getInt(1);
                        System.out.println("Saved to PostgreSQL table 'employees' (id=" + generatedId
                                + ", type='" + classType + "', quantity=" + quantity + ").");
                    } else {
                        System.out.println("Saved to PostgreSQL table 'employees' (type='" + classType
                                + "', quantity=" + quantity + ").");
                    }
                }
                return true;
            }
            System.out.println("Database insert warning: no rows were inserted.");
            return false;
        } catch (SQLException e) {
            System.out.println("SQL error while inserting '" + classType + "': " + e.getMessage()
                    + " (SQLState: " + e.getSQLState() + ").");
            return false;
        }
    }
}