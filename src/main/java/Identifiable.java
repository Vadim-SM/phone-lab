import java.util.UUID;

/**
 * Контракт для об'єктів, що мають унікальний ідентифікатор.
 */
public interface Identifiable {

    /**
     * Повертає унікальний ідентифікатор об'єкта.
     *
     * @return UUID об'єкта
     */
    UUID getUuid();
}