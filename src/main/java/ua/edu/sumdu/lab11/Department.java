package ua.edu.sumdu.lab11;

/**
 * Перерахування, що визначає фіксований перелік відділів компанії.
 */
public enum Department {
    IT("Information Technology"),
    HR("Human Resources"),
    FINANCE("Finance"),
    MARKETING("Marketing"),
    OPERATIONS("Operations");

    private final String title;

    /**
     * Конструктор елемента перерахування відділів.
     *
     * @param title читабельна назва відділу
     */
    Department(String title) {
        this.title = title;
    }

    /**
     * Повертає читабельну назву відділу.
     *
     * @return назва відділу
     */
    public String getTitle() {
        return title;
    }
}