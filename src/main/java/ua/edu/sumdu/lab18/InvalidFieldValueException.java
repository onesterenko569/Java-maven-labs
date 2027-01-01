package ua.edu.sumdu.lab18;

/**
 * Власний виняток для ситуацій, коли передано некоректне значення
 * поля об’єкта, параметра методу або кількості працівників.
 */
public class InvalidFieldValueException extends RuntimeException {

    /**
     * Створює виняток із пояснювальним повідомленням.
     *
     * @param message опис причини некоректного значення
     */
    public InvalidFieldValueException(String message) {
        super(message);
    }

    /**
     * Створює виняток із пояснювальним повідомленням і першопричиною.
     *
     * @param message опис причини некоректного значення
     * @param cause   першопричина винятку
     */
    public InvalidFieldValueException(String message, Throwable cause) {
        super(message, cause);
    }
}