package ua.edu.sumdu.lab16.gui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import ua.edu.sumdu.lab16.Company;
import ua.edu.sumdu.lab16.ContractEmployee;
import ua.edu.sumdu.lab16.Department;
import ua.edu.sumdu.lab16.Employee;
import ua.edu.sumdu.lab16.FullTimeEmployee;
import ua.edu.sumdu.lab16.Intern;
import ua.edu.sumdu.lab16.Manager;

import java.util.ArrayList;

/**
 * Графічний інтерфейс JavaFX для перегляду колекції працівників компанії
 * у скороченому форматі (тип, ім’я, кількість, {@link java.util.UUID}),
 * додавання нових об’єктів та пошуку повної інформації за {@link java.util.UUID}.
 */
public class MainApp extends Application {

    private static final String TYPE_CONTRACT = "ContractEmployee";
    private static final String TYPE_FULL_TIME = "FullTimeEmployee";
    private static final String TYPE_MANAGER = "Manager";
    private static final String TYPE_INTERN = "Intern";

    private Company company;
    private ArrayList<Employee> displayedEmployees;

    private ComboBox<String> typeComboBox;
    private TextField nameField;
    private TextField positionField;
    private ComboBox<Department> departmentComboBox;
    private TextField emailField;
    private TextField salaryField;
    private TextField experienceField;
    private TextField quantityField;

    private Label extra1Label;
    private TextField extra1Field;
    private Label extra2Label;
    private TextField extra2Field;
    private Label extra3Label;
    private TextField extra3Field;
    private Label extra4Label;
    private TextField extra4Field;

    private Label addStatusLabel;
    private Label collectionSummaryLabel;
    private ListView<String> collectionListView;

    private TextField uuidSearchField;
    private Label searchStatusLabel;
    private TextArea searchResultArea;

    /**
     * Точка входу для запуску JavaFX-застосунку.
     *
     * @param args аргументи командного рядка
     */
    public static void main(String[] args) {
        launch(args);
    }

    /**
     * Ініціалізує головне вікно застосунку, завантажує дані з {@code input.txt}
     * та будує елементи форми, списку і блоку пошуку за {@link java.util.UUID}.
     *
     * @param primaryStage головне вікно JavaFX
     */
    @Override
    public void start(Stage primaryStage) {
        company = Company.loadFromTextFile(Company.DEFAULT_FILE_NAME);
        displayedEmployees = new ArrayList<Employee>();

        BorderPane root = new BorderPane();
        root.setPadding(new Insets(12));

        VBox headerBox = buildHeader();
        root.setTop(headerBox);

        ScrollPane leftPane = buildAddFormPane();
        VBox rightPane = buildCollectionAndSearchPane();

        HBox centerContent = new HBox(14, leftPane, rightPane);
        centerContent.setPadding(new Insets(12, 0, 0, 0));
        HBox.setHgrow(rightPane, Priority.ALWAYS);
        root.setCenter(centerContent);

        updateExtraFields();
        refreshCollectionView();

        Scene scene = new Scene(root, 1060, 680);
        primaryStage.setTitle("Practical Work #16 - Employee Directory & UUID Search");
        primaryStage.setMinWidth(880);
        primaryStage.setMinHeight(560);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private VBox buildHeader() {
        Label titleLabel = new Label("Employee Directory & UUID Search (JavaFX)");
        titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        Label subtitleLabel = new Label("Practical Work #16 | Variant 4 | Company: "
                + company.getCompanyName() + " (" + company.getLocation() + ")");
        subtitleLabel.setStyle("-fx-text-fill: #475569;");

        VBox box = new VBox(3, titleLabel, subtitleLabel, new Separator());
        return box;
    }

    private ScrollPane buildAddFormPane() {
        Label sectionLabel = new Label("Add New Employee");
        sectionLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        GridPane grid = new GridPane();
        grid.setHgap(8);
        grid.setVgap(8);

        ColumnConstraints labelCol = new ColumnConstraints();
        labelCol.setMinWidth(155);
        labelCol.setPrefWidth(165);

        ColumnConstraints inputCol = new ColumnConstraints();
        inputCol.setMinWidth(180);
        inputCol.setPrefWidth(210);
        inputCol.setHgrow(Priority.ALWAYS);

        grid.getColumnConstraints().addAll(labelCol, inputCol);

        typeComboBox = new ComboBox<String>();
        typeComboBox.getItems().addAll(TYPE_CONTRACT, TYPE_FULL_TIME, TYPE_MANAGER, TYPE_INTERN);
        typeComboBox.getSelectionModel().select(TYPE_FULL_TIME);
        typeComboBox.setMaxWidth(Double.MAX_VALUE);
        typeComboBox.setOnAction(event -> updateExtraFields());

        nameField = new TextField();
        nameField.setPromptText("e.g., Borys Shevchenko");

        positionField = new TextField();
        positionField.setPromptText("e.g., DevOps Engineer");

        departmentComboBox = new ComboBox<Department>();
        departmentComboBox.getItems().addAll(Department.values());
        departmentComboBox.getSelectionModel().select(Department.IT);
        departmentComboBox.setMaxWidth(Double.MAX_VALUE);

        emailField = new TextField();
        emailField.setPromptText("e.g., borys@company.com");

        salaryField = new TextField();
        salaryField.setPromptText("e.g., 35000");

        experienceField = new TextField();
        experienceField.setPromptText("0 - 70");

        quantityField = new TextField("1");
        quantityField.setPromptText("Must be > 0");

        extra1Label = new Label();
        extra1Field = new TextField();
        extra2Label = new Label();
        extra2Field = new TextField();
        extra3Label = new Label();
        extra3Field = new TextField();
        extra4Label = new Label();
        extra4Field = new TextField();

        int row = 0;
        addFormRow(grid, row++, new Label("Employee type:"), typeComboBox);
        addFormRow(grid, row++, new Label("Full name:"), nameField);
        addFormRow(grid, row++, new Label("Position:"), positionField);
        addFormRow(grid, row++, new Label("Department:"), departmentComboBox);
        addFormRow(grid, row++, new Label("Email:"), emailField);
        addFormRow(grid, row++, new Label("Monthly salary / rate:"), salaryField);
        addFormRow(grid, row++, new Label("Experience (years):"), experienceField);
        addFormRow(grid, row++, new Label("Quantity:"), quantityField);
        addFormRow(grid, row++, extra1Label, extra1Field);
        addFormRow(grid, row++, extra2Label, extra2Field);
        addFormRow(grid, row++, extra3Label, extra3Field);
        addFormRow(grid, row++, extra4Label, extra4Field);

        Button addButton = new Button("Add");
        addButton.setDefaultButton(false);
        addButton.setPrefWidth(110);
        addButton.setOnAction(event -> handleAddEmployee());

        Button clearFormButton = new Button("Clear");
        clearFormButton.setOnAction(event -> clearAddForm());

        HBox buttonBox = new HBox(8, addButton, clearFormButton);
        buttonBox.setAlignment(Pos.CENTER_LEFT);

        addStatusLabel = new Label("UUID is generated automatically when an employee is added.");
        addStatusLabel.setWrapText(true);
        addStatusLabel.setStyle("-fx-text-fill: #475569;");

        VBox formBox = new VBox(10, sectionLabel, grid, buttonBox, addStatusLabel);
        formBox.setPadding(new Insets(10));
        formBox.setPrefWidth(405);

        ScrollPane scrollPane = new ScrollPane(formBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefWidth(425);
        scrollPane.setMinWidth(360);
        return scrollPane;
    }

    private void addFormRow(GridPane grid, int row, Label label, javafx.scene.Node input) {
        label.setWrapText(true);
        grid.add(label, 0, row);
        grid.add(input, 1, row);
    }

    private VBox buildCollectionAndSearchPane() {
        Label listTitle = new Label("Collection (Short View)");
        listTitle.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        collectionSummaryLabel = new Label();
        collectionSummaryLabel.setStyle("-fx-text-fill: #475569;");

        collectionListView = new ListView<String>();
        collectionListView.setPrefHeight(250);
        VBox.setVgrow(collectionListView, Priority.ALWAYS);

        collectionListView.getSelectionModel().selectedIndexProperty().addListener((observable, oldIndex, newIndex) -> {
            if (newIndex != null) {
                int idx = newIndex.intValue();
                if (idx >= 0 && idx < displayedEmployees.size()) {
                    Employee selected = displayedEmployees.get(idx);
                    uuidSearchField.setText(selected.getUuid().toString());
                }
            }
        });

        Label hintLabel = new Label("Tip: click any row above to copy its UUID into the search field.");
        hintLabel.setStyle("-fx-font-size: 11px; -fx-text-fill: #64748b;");

        Label searchTitle = new Label("Search by UUID");
        searchTitle.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        uuidSearchField = new TextField();
        uuidSearchField.setPromptText("Enter UUID (e.g., xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxx)");
        HBox.setHgrow(uuidSearchField, Priority.ALWAYS);

        Button searchButton = new Button("Search");
        searchButton.setPrefWidth(95);
        searchButton.setOnAction(event -> handleSearchByUuid());

        HBox searchRow = new HBox(8, uuidSearchField, searchButton);
        searchRow.setAlignment(Pos.CENTER_LEFT);

        searchStatusLabel = new Label("Enter a UUID and click Search.");
        searchStatusLabel.setWrapText(true);
        searchStatusLabel.setStyle("-fx-text-fill: #475569;");

        searchResultArea = new TextArea();
        searchResultArea.setEditable(false);
        searchResultArea.setWrapText(true);
        searchResultArea.setPrefRowCount(11);
        searchResultArea.setPromptText("Full employee details will appear here...");

        VBox rightBox = new VBox(
                8,
                listTitle,
                collectionSummaryLabel,
                collectionListView,
                hintLabel,
                new Separator(),
                searchTitle,
                searchRow,
                searchStatusLabel,
                searchResultArea
        );
        rightBox.setPadding(new Insets(4, 2, 2, 2));
        return rightBox;
    }

    private void updateExtraFields() {
        String selectedType = typeComboBox.getValue();
        if (TYPE_CONTRACT.equals(selectedType)) {
            setFieldRowVisible(extra1Label, extra1Field, true, "Contract duration (1-60 m):", "6");
            setFieldRowVisible(extra2Label, extra2Field, true, "Completion bonus:", "10000");
            setFieldRowVisible(extra3Label, extra3Field, false, "", "");
            setFieldRowVisible(extra4Label, extra4Field, false, "", "");
        } else if (TYPE_MANAGER.equals(selectedType)) {
            setFieldRowVisible(extra1Label, extra1Field, true, "Annual bonus:", "40000");
            setFieldRowVisible(extra2Label, extra2Field, true, "Paid vacation (0-60 d):", "28");
            setFieldRowVisible(extra3Label, extra3Field, true, "Team size (1-500):", "5");
            setFieldRowVisible(extra4Label, extra4Field, true, "Leadership allowance:", "20000");
        } else if (TYPE_INTERN.equals(selectedType)) {
            setFieldRowVisible(extra1Label, extra1Field, true, "University name:", "Sumy State University");
            setFieldRowVisible(extra2Label, extra2Field, true, "Mentorship (1-52 w):", "12");
            setFieldRowVisible(extra3Label, extra3Field, false, "", "");
            setFieldRowVisible(extra4Label, extra4Field, false, "", "");
        } else {
            setFieldRowVisible(extra1Label, extra1Field, true, "Annual bonus:", "15000");
            setFieldRowVisible(extra2Label, extra2Field, true, "Paid vacation (0-60 d):", "24");
            setFieldRowVisible(extra3Label, extra3Field, false, "", "");
            setFieldRowVisible(extra4Label, extra4Field, false, "", "");
        }
    }

    private void setFieldRowVisible(Label label, TextField field, boolean visible, String text, String defaultValue) {
        label.setText(text);
        label.setVisible(visible);
        label.setManaged(visible);
        field.setText(defaultValue);
        field.setVisible(visible);
        field.setManaged(visible);
    }

    private void handleAddEmployee() {
        try {
            String type = typeComboBox.getValue();
            String name = nameField.getText();
            String position = positionField.getText();
            Department department = departmentComboBox.getValue();
            String email = emailField.getText();
            double salary = parseDoubleField(salaryField, "Monthly salary / rate");
            int experience = parseIntField(experienceField, "Experience (years)");
            int quantity = parseIntField(quantityField, "Quantity");

            Employee newEmployee;
            if (TYPE_CONTRACT.equals(type)) {
                int durationMonths = parseIntField(extra1Field, "Contract duration (months)");
                double completionBonus = parseDoubleField(extra2Field, "Completion bonus");
                newEmployee = new ContractEmployee(name, position, department, email, salary, experience, durationMonths, completionBonus);
            } else if (TYPE_MANAGER.equals(type)) {
                double annualBonus = parseDoubleField(extra1Field, "Annual bonus");
                int vacationDays = parseIntField(extra2Field, "Paid vacation days");
                int teamSize = parseIntField(extra3Field, "Team size");
                double leadershipAllowance = parseDoubleField(extra4Field, "Leadership allowance");
                newEmployee = new Manager(name, position, department, email, salary, experience, annualBonus, vacationDays, teamSize, leadershipAllowance);
            } else if (TYPE_INTERN.equals(type)) {
                String university = extra1Field.getText();
                int durationWeeks = parseIntField(extra2Field, "Mentorship duration (weeks)");
                newEmployee = new Intern(name, position, department, email, salary, experience, university, durationWeeks);
            } else {
                double annualBonus = parseDoubleField(extra1Field, "Annual bonus");
                int vacationDays = parseIntField(extra2Field, "Paid vacation days");
                newEmployee = new FullTimeEmployee(name, position, department, email, salary, experience, annualBonus, vacationDays);
            }

            int previousSize = company.getEmployees().size();
            company.addNewEmployee(newEmployee, quantity);
            int storedIndex = company.getEmployees().indexOf(newEmployee);
            Employee storedEmployee = company.getEmployees().get(storedIndex);

            refreshCollectionView();
            collectionListView.getSelectionModel().select(storedIndex);
            collectionListView.scrollTo(storedIndex);

            addStatusLabel.setStyle("-fx-text-fill: #166534;");
            if (company.getEmployees().size() > previousSize) {
                addStatusLabel.setText("Added " + storedEmployee.getClass().getSimpleName()
                        + ": " + storedEmployee.getName() + " | UUID: " + storedEmployee.getUuid());
            } else {
                addStatusLabel.setText("Identical record already exists. Updated quantity to "
                        + company.getEmployeeQuantity(storedEmployee)
                        + " | Existing UUID: " + storedEmployee.getUuid());
            }
        } catch (IllegalArgumentException e) {
            addStatusLabel.setStyle("-fx-text-fill: #b91c1c;");
            addStatusLabel.setText("Error: " + e.getMessage());
        }
    }

    private void clearAddForm() {
        nameField.clear();
        positionField.clear();
        emailField.clear();
        salaryField.clear();
        experienceField.clear();
        quantityField.setText("1");
        updateExtraFields();
        addStatusLabel.setStyle("-fx-text-fill: #475569;");
        addStatusLabel.setText("Form cleared. UUID is generated automatically on Add.");
    }

    private void handleSearchByUuid() {
        String input = uuidSearchField.getText();
        try {
            Employee found = company.searchByUuid(input);
            if (found == null) {
                searchStatusLabel.setStyle("-fx-text-fill: #92400e;");
                searchStatusLabel.setText("Not found: no employee matches UUID '" + input.trim() + "'.");
                searchResultArea.setText("Employee not found for UUID: " + input.trim());
                return;
            }

            int quantity = company.getEmployeeQuantity(found);
            searchStatusLabel.setStyle("-fx-text-fill: #166534;");
            searchStatusLabel.setText("Found: " + found.getClass().getSimpleName() + " - " + found.getName());
            searchResultArea.setText(formatEmployeeDetails(found, quantity));
        } catch (IllegalArgumentException e) {
            searchStatusLabel.setStyle("-fx-text-fill: #b91c1c;");
            searchStatusLabel.setText("Error: invalid UUID format.");
            searchResultArea.setText("Error: invalid UUID format.\nDetails: " + e.getMessage());
        }
    }

    private void refreshCollectionView() {
        displayedEmployees.clear();
        collectionListView.getItems().clear();

        ArrayList<Employee> list = company.getEmployees();
        ArrayList<Integer> counts = company.getQuantities();

        for (int i = 0; i < list.size(); i++) {
            Employee current = list.get(i);
            int quantity = counts.get(i).intValue();
            displayedEmployees.add(current);
            String shortLine = current.getClass().getSimpleName()
                    + ": " + current.getName()
                    + " | Qty: " + quantity
                    + " | UUID: " + current.getUuid();
            collectionListView.getItems().add(shortLine);
        }

        collectionSummaryLabel.setText("Unique positions: " + list.size()
                + " | Total staff: " + company.getTotalStaffCount());
    }

    private String formatEmployeeDetails(Employee emp, int quantity) {
        StringBuilder details = new StringBuilder();
        details.append("Type: ").append(emp.getClass().getSimpleName()).append('\n');
        details.append("UUID: ").append(emp.getUuid()).append('\n');
        details.append("Quantity: ").append(quantity).append('\n');
        details.append("Full name: ").append(emp.getName()).append('\n');
        details.append("Position: ").append(emp.getPosition()).append('\n');
        details.append("Department: ").append(emp.getDepartment().name())
                .append(" (").append(emp.getDepartment().getTitle()).append(")\n");
        details.append("Email: ").append(emp.getEmail()).append('\n');
        details.append("Monthly salary / rate: ").append(emp.getSalary()).append('\n');
        details.append("Experience (years): ").append(emp.getExperienceYears()).append('\n');

        if (emp instanceof Manager) {
            Manager m = (Manager) emp;
            details.append("Annual bonus: ").append(m.getAnnualBonus()).append('\n');
            details.append("Paid vacation days: ").append(m.getPaidVacationDays()).append('\n');
            details.append("Team size: ").append(m.getTeamSize()).append('\n');
            details.append("Leadership allowance: ").append(m.getLeadershipAllowance()).append('\n');
        } else if (emp instanceof FullTimeEmployee) {
            FullTimeEmployee f = (FullTimeEmployee) emp;
            details.append("Annual bonus: ").append(f.getAnnualBonus()).append('\n');
            details.append("Paid vacation days: ").append(f.getPaidVacationDays()).append('\n');
        } else if (emp instanceof ContractEmployee) {
            ContractEmployee c = (ContractEmployee) emp;
            details.append("Contract duration (months): ").append(c.getContractDurationMonths()).append('\n');
            details.append("Project completion bonus: ").append(c.getProjectCompletionBonus()).append('\n');
        } else if (emp instanceof Intern) {
            Intern intern = (Intern) emp;
            details.append("University name: ").append(intern.getUniversityName()).append('\n');
            details.append("Mentorship duration (weeks): ").append(intern.getMentorshipDurationWeeks()).append('\n');
        }

        details.append("Total compensation per person: ").append(emp.calculateTotalCompensation());
        return details.toString();
    }

    private double parseDoubleField(TextField field, String fieldName) {
        String raw = field.getText();
        if (raw == null || raw.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty.");
        }
        try {
            return Double.parseDouble(raw.trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(fieldName + " must be a valid number.");
        }
    }

    private int parseIntField(TextField field, String fieldName) {
        String raw = field.getText();
        if (raw == null || raw.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty.");
        }
        try {
            return Integer.parseInt(raw.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(fieldName + " must be a valid integer.");
        }
    }
}