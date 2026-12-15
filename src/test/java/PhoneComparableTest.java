import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Автотести для Comparable у {@link Phone}: порядок сортування.
 */
class PhoneComparableTest {

    /**
     * Створює смартфон із заданим брендом, моделлю та ціною.
     *
     * @param brand бренд
     * @param model модель
     * @param price ціна
     * @return смартфон
     */
    private Phone phone(String brand, String model, double price) {
        return new SmartPhone(brand, model, price, 128, Color.BLACK, 2023, "Android", 3);
    }

    /**
     * Сортування порожнього списку не викликає помилок.
     */
    @Test
    void shouldSortEmptyList() {
        ArrayList<Phone> list = new ArrayList<>();

        Collections.sort(list);

        assertTrue(list.isEmpty());
    }

    /**
     * Сортування списку з одного елемента.
     */
    @Test
    void shouldSortSingleElement() {
        ArrayList<Phone> list = new ArrayList<>();
        list.add(phone("Apple", "A", 100));

        Collections.sort(list);

        assertEquals(1, list.size());
    }

    /**
     * Сортування за брендом без урахування регістру.
     */
    @Test
    void shouldSortByBrandIgnoringCase() {
        ArrayList<Phone> list = new ArrayList<>();
        list.add(phone("samsung", "S", 300));
        list.add(phone("Apple", "A", 200));
        list.add(phone("Nokia", "N", 100));

        Collections.sort(list);

        assertEquals("Apple", list.get(0).getBrand());
        assertEquals("Nokia", list.get(1).getBrand());
        assertEquals("samsung", list.get(2).getBrand());
    }

    /**
     * При однаковому бренді порівнюється модель, потім ціна.
     */
    @Test
    void shouldSortByModelThenPrice() {
        ArrayList<Phone> list = new ArrayList<>();
        list.add(phone("Apple", "B", 100));
        list.add(phone("Apple", "A", 500));
        list.add(phone("Apple", "A", 300));

        Collections.sort(list);

        assertEquals(300, list.get(0).getPrice());
        assertEquals(500, list.get(1).getPrice());
        assertEquals("B", list.get(2).getModel());
    }

    /**
     * compareTo повертає нуль для однакових за критеріями телефонів.
     */
    @Test
    void shouldReturnZeroForEqualCriteria() {
        assertEquals(0, phone("Apple", "A", 100).compareTo(phone("apple", "a", 100)));
    }
}