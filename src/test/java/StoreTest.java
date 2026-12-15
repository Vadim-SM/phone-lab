import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Автотести для класу {@link Store}: додавання з кількістю та пошук.
 */
class StoreTest {

    /**
     * Створює коректний смартфон для тестів.
     *
     * @return валідний SmartPhone
     */
    private Phone phone() {
        return new SmartPhone("Apple", "iPhone 15", 899.99, 128, Color.BLACK, 2023, "iOS", 3);
    }

    /**
     * Додавання нового товару створює нову позицію.
     */
    @Test
    void shouldAddNewPositionWhenPhoneIsNew() {
        Store store = new Store("Shop");

        store.addNewPhone(phone(), 5);

        assertEquals(1, store.size());
        assertEquals(5, store.getQuantity(0));
    }

    /**
     * Додавання такого самого товару збільшує кількість, а не позиції.
     */
    @Test
    void shouldIncreaseQuantityWhenPhoneAlreadyExists() {
        Store store = new Store("Shop");

        store.addNewPhone(phone(), 5);
        store.addNewPhone(phone(), 3);

        assertEquals(1, store.size());
        assertEquals(8, store.getQuantity(0));
    }

    /**
     * Некоректна кількість або null дають виняток.
     */
    @Test
    void shouldThrowExceptionWhenInvalidArguments() {
        Store store = new Store("Shop");

        assertThrows(IllegalArgumentException.class, () -> store.addNewPhone(phone(), 0));
        assertThrows(IllegalArgumentException.class, () -> store.addNewPhone(null, 1));
    }

    /**
     * Порожня назва магазину дає виняток.
     */
    @Test
    void shouldThrowExceptionWhenStoreNameIsEmpty() {
        assertThrows(IllegalArgumentException.class, () -> new Store("  "));
    }

    /**
     * Пошук за брендом не залежить від регістру й не змінює колекцію.
     */
    @Test
    void shouldFindByBrandIgnoringCase() {
        Store store = new Store("Shop");
        store.addNewPhone(phone(), 1);
        store.addNewPhone(new KeypadPhone("Nokia", "3310", 59.9, 1, Color.GRAY, 2005, 20, true), 2);

        ArrayList<Integer> found = store.findByBrand("apple");

        assertEquals(1, found.size());
        assertEquals(2, store.size());
        assertTrue(store.findByBrand("xyz").isEmpty());
    }

    /**
     * Пошук за ціною та пам'яттю.
     */
    @Test
    void shouldFindByPriceAndMemory() {
        Store store = new Store("Shop");
        store.addNewPhone(phone(), 1);
        store.addNewPhone(new KeypadPhone("Nokia", "3310", 59.9, 1, Color.GRAY, 2005, 20, true), 2);

        assertEquals(1, store.findByPriceRange(500, 1000).size());
        assertEquals(1, store.findByMinMemory(128).size());
        assertEquals(2, store.findByMinMemory(1).size());
    }
}
