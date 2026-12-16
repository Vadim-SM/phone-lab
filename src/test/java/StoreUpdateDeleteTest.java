import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Автотести для методів update і delete класу {@link Store}.
 */
class StoreUpdateDeleteTest {

    /**
     * Створює смартфон із заданою ціною.
     *
     * @param price ціна
     * @return смартфон
     */
    private Phone phone(double price) {
        return new SmartPhone("Apple", "iPhone 15", price, 128, Color.BLACK, 2023, "iOS", 3);
    }

    /**
     * Update замінює наявний товар і зберігає кількість.
     */
    @Test
    void shouldUpdateExistingPhoneAndKeepQuantity() {
        Store store = new Store("Shop");
        store.addNewPhone(phone(100), 5);

        boolean result = store.update(phone(100), phone(200));

        assertTrue(result);
        assertEquals(200, store.getPhone(0).getPrice());
        assertEquals(5, store.getQuantity(0));
    }

    /**
     * Update повертає false, якщо товару немає.
     */
    @Test
    void shouldReturnFalseWhenUpdatingMissingPhone() {
        Store store = new Store("Shop");
        store.addNewPhone(phone(100), 1);

        assertFalse(store.update(phone(999), phone(200)));
    }

    /**
     * Update не дозволяє створити дублікат іншої позиції.
     */
    @Test
    void shouldThrowExceptionWhenUpdateCreatesDuplicate() {
        Store store = new Store("Shop");
        store.addNewPhone(phone(100), 1);
        store.addNewPhone(phone(200), 1);

        assertThrows(IllegalArgumentException.class,
                () -> store.update(phone(100), phone(200)));
    }

    /**
     * Update з null дає виняток.
     */
    @Test
    void shouldThrowExceptionWhenUpdateWithNull() {
        Store store = new Store("Shop");

        assertThrows(IllegalArgumentException.class, () -> store.update(null, phone(1)));
        assertThrows(IllegalArgumentException.class, () -> store.update(phone(1), null));
    }

    /**
     * Delete видаляє товар разом з кількістю.
     */
    @Test
    void shouldDeleteExistingPhone() {
        Store store = new Store("Shop");
        store.addNewPhone(phone(100), 5);
        store.addNewPhone(phone(200), 2);

        assertTrue(store.delete(phone(100)));

        assertEquals(1, store.size());
        assertEquals(200, store.getPhone(0).getPrice());
        assertEquals(2, store.getQuantity(0));
    }

    /**
     * Delete повертає false для відсутнього товару та порожньої колекції.
     */
    @Test
    void shouldReturnFalseWhenDeletingMissingPhone() {
        Store store = new Store("Shop");

        assertFalse(store.delete(phone(100)));
    }

    /**
     * Delete з null дає виняток.
     */
    @Test
    void shouldThrowExceptionWhenDeleteNull() {
        Store store = new Store("Shop");

        assertThrows(IllegalArgumentException.class, () -> store.delete(null));
    }
}
