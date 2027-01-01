package ua.edu.sumdu.lab18;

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
     * @throws InvalidFieldValueException якщо будь-який із параметрів є некоректним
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

    public double getAnnualBonus() {
        return annualBonus;
    }

    public void setAnnualBonus(double annualBonus) {
        if (Double.isNaN(annualBonus) || Double.isInfinite(annualBonus) || annualBonus < 0) {
            throw new InvalidFieldValueException("Annual bonus cannot be negative.");
        }
        this.annualBonus = annualBonus;
    }

    public int getPaidVacationDays() {
        return paidVacationDays;
    }

    public void setPaidVacationDays(int paidVacationDays) {
        if (paidVacationDays < 0 || paidVacationDays > 60) {
            throw new InvalidFieldValueException("Paid vacation days must be between 0 and 60.");
        }
        this.paidVacationDays = paidVacationDays;
    }

    @Override
    public double calculateTotalCompensation() {
        return super.calculateTotalCompensation() + annualBonus;
    }

    @Override
    public String toString() {
        return "FullTimeEmployee{" +
                "name='" + getName() + '\'' +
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

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), annualBonus, paidVacationDays);
    }
}