package ua.edu.sumdu.lab16;

import java.util.Objects;

/**
 * Похідний клас, що описує штатного працівника компанії.
 */
public class FullTimeEmployee extends Employee {
    private double annualBonus;
    private int paidVacationDays;

    /**
     * Створює об’єкт штатного працівника із заданими параметрами та валідацією.
     *
     * @param name             повне ім’я працівника
     * @param position         посада
     * @param department       відділ компанії
     * @param email            електронна пошта
     * @param salary           місячний посадовий оклад
     * @param experienceYears  стаж роботи у роках
     * @param annualBonus      річний преміальний бонус
     * @param paidVacationDays кількість днів оплачуваної відпустки (від 0 до 60)
     * @throws IllegalArgumentException якщо будь-який із параметрів є некоректним
     */
    public FullTimeEmployee(
            String name,
            String position,
            Department department,
            String email,
            double salary,
            int experienceYears,
            double annualBonus,
            int paidVacationDays
    ) {
        super(name, position, department, email, salary, experienceYears);
        setAnnualBonus(annualBonus);
        setPaidVacationDays(paidVacationDays);
    }

    /**
     * Повертає річний бонус штатного працівника.
     *
     * @return річний бонус
     */
    public double getAnnualBonus() {
        return annualBonus;
    }

    /**
     * Встановлює річний бонус штатного працівника.
     *
     * @param annualBonus річний бонус
     * @throws IllegalArgumentException якщо бонус від’ємний або не є коректним числом
     */
    public void setAnnualBonus(double annualBonus) {
        if (Double.isNaN(annualBonus) || Double.isInfinite(annualBonus) || annualBonus < 0) {
            throw new IllegalArgumentException("Annual bonus cannot be negative.");
        }
        this.annualBonus = annualBonus;
    }

    /**
     * Повертає кількість днів оплачуваної відпустки.
     *
     * @return кількість днів відпустки
     */
    public int getPaidVacationDays() {
        return paidVacationDays;
    }

    /**
     * Встановлює кількість днів оплачуваної відпустки.
     *
     * @param paidVacationDays кількість днів відпустки
     * @throws IllegalArgumentException якщо кількість днів менша за 0 або більша за 60
     */
    public void setPaidVacationDays(int paidVacationDays) {
        if (paidVacationDays < 0 || paidVacationDays > 60) {
            throw new IllegalArgumentException("Paid vacation days must be between 0 and 60.");
        }
        this.paidVacationDays = paidVacationDays;
    }

    /**
     * Обчислює загальну річну компенсацію штатного працівника (12 окладів та річний бонус).
     *
     * @return річна компенсація
     */
    @Override
    public double calculateTotalCompensation() {
        return super.calculateTotalCompensation() + annualBonus;
    }

    /**
     * Повертає рядкове подання штатного працівника включно з {@link java.util.UUID}.
     *
     * @return рядок з інформацією про штатного працівника
     */
    @Override
    public String toString() {
        return "FullTimeEmployee{" +
                "uuid=" + getUuid() +
                ", name='" + getName() + '\'' +
                ", position='" + getPosition() + '\'' +
                ", department=" + getDepartment() + " (" + getDepartment().getTitle() + ")" +
                ", email='" + getEmail() + '\'' +
                ", salary=" + getSalary() +
                ", experienceYears=" + getExperienceYears() +
                ", annualBonus=" + annualBonus +
                ", paidVacationDays=" + paidVacationDays +
                ", totalCompensation=" + calculateTotalCompensation() +
                '}';
    }

    /**
     * Порівнює поточний об’єкт штатного працівника з іншим об’єктом на рівність.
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
        FullTimeEmployee that = (FullTimeEmployee) o;
        return Double.compare(annualBonus, that.annualBonus) == 0
                && paidVacationDays == that.paidVacationDays;
    }

    /**
     * Обчислює хеш-код об’єкта штатного працівника.
     *
     * @return хеш-код об’єкта
     */
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), annualBonus, paidVacationDays);
    }
}