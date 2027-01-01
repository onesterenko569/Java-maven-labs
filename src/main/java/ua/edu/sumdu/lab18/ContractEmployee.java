package ua.edu.sumdu.lab18;

import java.util.Objects;

/**
 * Похідний клас, що описує контрактного працівника компанії.
 */
public class ContractEmployee extends Employee {
    private int contractDurationMonths;
    private double projectCompletionBonus;

    /**
     * Створює об’єкт контрактного працівника із заданими параметрами та валідацією.
     *
     * @param name                   повне ім’я працівника
     * @param position               посада
     * @param department             відділ компанії
     * @param email                  електронна пошта
     * @param salary                 місячна ставка за контрактом
     * @param experienceYears        стаж роботи у роках
     * @param contractDurationMonths тривалість контракту в місяцях (від 1 до 60)
     * @param projectCompletionBonus бонус за успішне завершення проєкту
     * @throws InvalidFieldValueException якщо будь-який із параметрів є некоректним
     */
    public ContractEmployee(
            String name,
            String position,
            Department department,
            String email,
            double salary,
            int experienceYears,
            int contractDurationMonths,
            double projectCompletionBonus
    ) {
        super(name, position, department, email, salary, experienceYears);
        setContractDurationMonths(contractDurationMonths);
        setProjectCompletionBonus(projectCompletionBonus);
    }

    public int getContractDurationMonths() {
        return contractDurationMonths;
    }

    public void setContractDurationMonths(int contractDurationMonths) {
        if (contractDurationMonths < 1 || contractDurationMonths > 60) {
            throw new InvalidFieldValueException("Contract duration must be between 1 and 60 months.");
        }
        this.contractDurationMonths = contractDurationMonths;
    }

    public double getProjectCompletionBonus() {
        return projectCompletionBonus;
    }

    public void setProjectCompletionBonus(double projectCompletionBonus) {
        if (Double.isNaN(projectCompletionBonus) || Double.isInfinite(projectCompletionBonus) || projectCompletionBonus < 0) {
            throw new InvalidFieldValueException("Project completion bonus cannot be negative.");
        }
        this.projectCompletionBonus = projectCompletionBonus;
    }

    @Override
    public double calculateTotalCompensation() {
        return getSalary() * contractDurationMonths + projectCompletionBonus;
    }

    @Override
    public String toString() {
        return "ContractEmployee{" +
                "name='" + getName() + '\'' +
                ", position='" + getPosition() + '\'' +
                ", department=" + getDepartment() + " (" + getDepartment().getTitle() + ")" +
                ", email='" + getEmail() + '\'' +
                ", salary=" + getSalary() +
                ", experienceYears=" + getExperienceYears() +
                ", contractDurationMonths=" + contractDurationMonths +
                ", projectCompletionBonus=" + projectCompletionBonus +
                ", totalCompensation=" + calculateTotalCompensation() +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        ContractEmployee that = (ContractEmployee) o;
        return contractDurationMonths == that.contractDurationMonths
                && Double.compare(projectCompletionBonus, that.projectCompletionBonus) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), contractDurationMonths, projectCompletionBonus);
    }
}