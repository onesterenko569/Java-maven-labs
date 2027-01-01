package ua.edu.sumdu.lab16;

import java.util.Objects;

/**
 * Похідний клас, що описує керівника підрозділу або команди (нащадок {@link FullTimeEmployee}).
 */
public class Manager extends FullTimeEmployee {
    private int teamSize;
    private double leadershipAllowance;

    /**
     * Створює об’єкт керівника із заданими параметрами та валідацією.
     *
     * @param name                повне ім’я керівника
     * @param position            посада
     * @param department          відділ компанії
     * @param email               електронна пошта
     * @param salary              місячний посадовий оклад
     * @param experienceYears     стаж роботи у роках
     * @param annualBonus         річний преміальний бонус
     * @param paidVacationDays    кількість днів оплачуваної відпустки
     * @param teamSize            кількість підлеглих у команді (від 1 до 500)
     * @param leadershipAllowance річна надбавка за управління командою
     * @throws IllegalArgumentException якщо будь-який із параметрів є некоректним
     */
    public Manager(
            String name,
            String position,
            Department department,
            String email,
            double salary,
            int experienceYears,
            double annualBonus,
            int paidVacationDays,
            int teamSize,
            double leadershipAllowance
    ) {
        super(name, position, department, email, salary, experienceYears, annualBonus, paidVacationDays);
        setTeamSize(teamSize);
        setLeadershipAllowance(leadershipAllowance);
    }

    /**
     * Повертає кількість підлеглих у команді.
     *
     * @return розмір команди
     */
    public int getTeamSize() {
        return teamSize;
    }

    /**
     * Встановлює кількість підлеглих у команді.
     *
     * @param teamSize розмір команди
     * @throws IllegalArgumentException якщо розмір команди менший за 1 або більший за 500
     */
    public void setTeamSize(int teamSize) {
        if (teamSize < 1 || teamSize > 500) {
            throw new IllegalArgumentException("Team size must be between 1 and 500.");
        }
        this.teamSize = teamSize;
    }

    /**
     * Повертає річну надбавку за управління командою.
     *
     * @return сума надбавки
     */
    public double getLeadershipAllowance() {
        return leadershipAllowance;
    }

    /**
     * Встановлює річну надбавку за управління командою.
     *
     * @param leadershipAllowance сума надбавки
     * @throws IllegalArgumentException якщо надбавка від’ємна або не є коректним числом
     */
    public void setLeadershipAllowance(double leadershipAllowance) {
        if (Double.isNaN(leadershipAllowance) || Double.isInfinite(leadershipAllowance) || leadershipAllowance < 0) {
            throw new IllegalArgumentException("Leadership allowance cannot be negative.");
        }
        this.leadershipAllowance = leadershipAllowance;
    }

    /**
     * Обчислює загальну річну компенсацію керівника з урахуванням надбавки за управління.
     *
     * @return річна компенсація керівника
     */
    @Override
    public double calculateTotalCompensation() {
        return super.calculateTotalCompensation() + leadershipAllowance;
    }

    /**
     * Повертає рядкове подання об’єкта керівника включно з {@link java.util.UUID}.
     *
     * @return рядок з інформацією про керівника
     */
    @Override
    public String toString() {
        return "Manager{" +
                "uuid=" + getUuid() +
                ", name='" + getName() + '\'' +
                ", position='" + getPosition() + '\'' +
                ", department=" + getDepartment() + " (" + getDepartment().getTitle() + ")" +
                ", email='" + getEmail() + '\'' +
                ", salary=" + getSalary() +
                ", experienceYears=" + getExperienceYears() +
                ", annualBonus=" + getAnnualBonus() +
                ", paidVacationDays=" + getPaidVacationDays() +
                ", teamSize=" + teamSize +
                ", leadershipAllowance=" + leadershipAllowance +
                ", totalCompensation=" + calculateTotalCompensation() +
                '}';
    }

    /**
     * Порівнює поточний об’єкт керівника з іншим об’єктом на рівність.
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
        Manager manager = (Manager) o;
        return teamSize == manager.teamSize
                && Double.compare(leadershipAllowance, manager.leadershipAllowance) == 0;
    }

    /**
     * Обчислює хеш-код об’єкта керівника.
     *
     * @return хеш-код об’єкта
     */
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), teamSize, leadershipAllowance);
    }
}