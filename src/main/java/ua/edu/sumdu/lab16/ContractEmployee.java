package ua.edu.sumdu.lab16;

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
     * @throws IllegalArgumentException якщо будь-який із параметрів є некоректним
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

    /**
     * Повертає тривалість контракту в місяцях.
     *
     * @return тривалість контракту
     */
    public int getContractDurationMonths() {
        return contractDurationMonths;
    }

    /**
     * Встановлює тривалість контракту в місяцях.
     *
     * @param contractDurationMonths тривалість контракту
     * @throws IllegalArgumentException якщо тривалість менша за 1 або більша за 60 місяців
     */
    public void setContractDurationMonths(int contractDurationMonths) {
        if (contractDurationMonths < 1 || contractDurationMonths > 60) {
            throw new IllegalArgumentException("Contract duration must be between 1 and 60 months.");
        }
        this.contractDurationMonths = contractDurationMonths;
    }

    /**
     * Повертає бонус за завершення проєкту.
     *
     * @return сума бонусу
     */
    public double getProjectCompletionBonus() {
        return projectCompletionBonus;
    }

    /**
     * Встановлює бонус за завершення проєкту.
     *
     * @param projectCompletionBonus сума бонусу
     * @throws IllegalArgumentException якщо бонус від’ємний або не є коректним числом
     */
    public void setProjectCompletionBonus(double projectCompletionBonus) {
        if (Double.isNaN(projectCompletionBonus) || Double.isInfinite(projectCompletionBonus) || projectCompletionBonus < 0) {
            throw new IllegalArgumentException("Project completion bonus cannot be negative.");
        }
        this.projectCompletionBonus = projectCompletionBonus;
    }

    /**
     * Обчислює загальну суму виплат за весь період контракту з урахуванням бонусу.
     *
     * @return сумарна компенсація за контрактом
     */
    @Override
    public double calculateTotalCompensation() {
        return getSalary() * contractDurationMonths + projectCompletionBonus;
    }

    /**
     * Повертає рядкове подання контрактного працівника включно з {@link java.util.UUID}.
     *
     * @return рядок з інформацією про контрактного працівника
     */
    @Override
    public String toString() {
        return "ContractEmployee{" +
                "uuid=" + getUuid() +
                ", name='" + getName() + '\'' +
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

    /**
     * Порівнює поточний об’єкт контрактного працівника з іншим об’єктом на рівність.
     *
     * @param o об’єкт для порівняння
     * @return true, якщо об’єкти рівні
     */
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

    /**
     * Обчислює хеш-код об’єкта контрактного працівника.
     *
     * @return хеш-код об’єкта
     */
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), contractDurationMonths, projectCompletionBonus);
    }
}