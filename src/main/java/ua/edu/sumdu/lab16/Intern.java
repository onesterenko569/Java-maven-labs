package ua.edu.sumdu.lab16;

import java.util.Objects;

/**
 * Похідний клас, що описує стажера компанії (нащадок {@link Employee}).
 */
public class Intern extends Employee {
    private String universityName;
    private int mentorshipDurationWeeks;

    /**
     * Створює об’єкт стажера із заданими параметрами та валідацією.
     *
     * @param name                    повне ім’я стажера
     * @param position                напрям стажування (посада)
     * @param department              відділ компанії
     * @param email                   електронна пошта
     * @param salary                  місячна стипендія стажера
     * @param experienceYears         попередній досвід у роках
     * @param universityName          назва закладу вищої освіти
     * @param mentorshipDurationWeeks тривалість стажування в тижнях (від 1 до 52)
     * @throws IllegalArgumentException якщо будь-який із параметрів є некоректним
     */
    public Intern(
            String name,
            String position,
            Department department,
            String email,
            double salary,
            int experienceYears,
            String universityName,
            int mentorshipDurationWeeks
    ) {
        super(name, position, department, email, salary, experienceYears);
        setUniversityName(universityName);
        setMentorshipDurationWeeks(mentorshipDurationWeeks);
    }

    /**
     * Повертає назву закладу вищої освіти стажера.
     *
     * @return назва університету
     */
    public String getUniversityName() {
        return universityName;
    }

    /**
     * Встановлює назву закладу вищої освіти стажера.
     *
     * @param universityName назва університету
     * @throws IllegalArgumentException якщо назва порожня або дорівнює null
     */
    public void setUniversityName(String universityName) {
        if (universityName == null || universityName.trim().isEmpty()) {
            throw new IllegalArgumentException("University name cannot be null or empty.");
        }
        this.universityName = universityName.trim();
    }

    /**
     * Повертає тривалість стажування в тижнях.
     *
     * @return тривалість стажування
     */
    public int getMentorshipDurationWeeks() {
        return mentorshipDurationWeeks;
    }

    /**
     * Встановлює тривалість стажування в тижнях.
     *
     * @param mentorshipDurationWeeks тривалість стажування
     * @throws IllegalArgumentException якщо тривалість менша за 1 або більша за 52 тижні
     */
    public void setMentorshipDurationWeeks(int mentorshipDurationWeeks) {
        if (mentorshipDurationWeeks < 1 || mentorshipDurationWeeks > 52) {
            throw new IllegalArgumentException("Mentorship duration must be between 1 and 52 weeks.");
        }
        this.mentorshipDurationWeeks = mentorshipDurationWeeks;
    }

    /**
     * Обчислює сумарну виплату за період стажування пропорційно до кількості тижнів.
     *
     * @return загальна компенсація за період стажування
     */
    @Override
    public double calculateTotalCompensation() {
        return getSalary() * (mentorshipDurationWeeks / 4.0);
    }

    /**
     * Повертає рядкове подання об’єкта стажера включно з {@link java.util.UUID}.
     *
     * @return рядок з інформацією про стажера
     */
    @Override
    public String toString() {
        return "Intern{" +
                "uuid=" + getUuid() +
                ", name='" + getName() + '\'' +
                ", position='" + getPosition() + '\'' +
                ", department=" + getDepartment() + " (" + getDepartment().getTitle() + ")" +
                ", email='" + getEmail() + '\'' +
                ", salary=" + getSalary() +
                ", experienceYears=" + getExperienceYears() +
                ", universityName='" + universityName + '\'' +
                ", mentorshipDurationWeeks=" + mentorshipDurationWeeks +
                ", totalCompensation=" + calculateTotalCompensation() +
                '}';
    }

    /**
     * Порівнює поточний об’єкт стажера з іншим об’єктом на рівність.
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
        Intern intern = (Intern) o;
        return mentorshipDurationWeeks == intern.mentorshipDurationWeeks
                && Objects.equals(universityName, intern.universityName);
    }

    /**
     * Обчислює хеш-код об’єкта стажера.
     *
     * @return хеш-код об’єкта
     */
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), universityName, mentorshipDurationWeeks);
    }
}