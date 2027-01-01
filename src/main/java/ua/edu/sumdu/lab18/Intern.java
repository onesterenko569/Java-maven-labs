package ua.edu.sumdu.lab18;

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
     * @throws InvalidFieldValueException якщо будь-який із параметрів є некоректним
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

    public String getUniversityName() {
        return universityName;
    }

    public void setUniversityName(String universityName) {
        if (universityName == null || universityName.trim().isEmpty()) {
            throw new InvalidFieldValueException("University name cannot be null or empty.");
        }
        this.universityName = universityName.trim();
    }

    public int getMentorshipDurationWeeks() {
        return mentorshipDurationWeeks;
    }

    public void setMentorshipDurationWeeks(int mentorshipDurationWeeks) {
        if (mentorshipDurationWeeks < 1 || mentorshipDurationWeeks > 52) {
            throw new InvalidFieldValueException("Mentorship duration must be between 1 and 52 weeks.");
        }
        this.mentorshipDurationWeeks = mentorshipDurationWeeks;
    }

    @Override
    public double calculateTotalCompensation() {
        return getSalary() * (mentorshipDurationWeeks / 4.0);
    }

    @Override
    public String toString() {
        return "Intern{" +
                "name='" + getName() + '\'' +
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

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), universityName, mentorshipDurationWeeks);
    }
}