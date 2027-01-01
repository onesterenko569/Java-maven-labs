package ua.edu.sumdu.lab16;

import java.util.UUID;

/**
 * Інтерфейс-контракт для об’єктів предметної області,
 * що мають унікальний ідентифікатор {@link UUID}.
 */
public interface Identifiable {

    /**
     * Повертає унікальний ідентифікатор об’єкта.
     *
     * @return ідентифікатор {@link UUID}
     */
    UUID getUuid();
}