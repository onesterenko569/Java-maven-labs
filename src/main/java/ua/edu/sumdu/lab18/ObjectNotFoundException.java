package ua.edu.sumdu.lab18;

/**
 * Власний виняток для ситуацій, коли цільовий об’єкт працівника
 * не знайдено у колекції під час операцій модифікації або видалення.
 */
public class ObjectNotFoundException extends RuntimeException {

    /**
     * Створює виняток із пояснювальним повідомленням.
     *
     * @param message опис відсутнього об’єкта
     */
    public ObjectNotFoundException(String message) {
        super(message);
    }

    /**
     * Створює виняток із пояснювальним повідомленням і першопричиною.
     *
     * @param message опис відсутнього об’єкта
     * @param cause   першопричина винятку
     */
    public ObjectNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}