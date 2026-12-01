import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Автотести для класу {@link Phone}: перевіряють валідацію
 * в конструкторі та сетерах.
 */
class PhoneTest {

    /**
     * Створює коректний телефон для використання в тестах.
     *
     * @return валідний об'єкт Phone
     */
    private Phone validPhone() {
        return new Phone("Apple", "iPhone 15", 899.99, 128, "Black", 2023);
    }

    /**
     * Сетер ціни має відхиляти від'ємне значення.
     */
    @Test
    void shouldThrowExceptionWhenNegativePriceInSetter() {
        Phone phone = validPhone();

        assertThrows(IllegalArgumentException.class, () -> phone.setPrice(-1));
    }

    /**
     * Сетер бренду має відхиляти рядок з пробілів.
     */
    @Test
    void shouldThrowExceptionWhenEmptyBrandInSetter() {
        Phone phone = validPhone();

        assertThrows(IllegalArgumentException.class, () -> phone.setBrand("   "));
    }

    /**
     * Сетер року має відхиляти значення поза діапазоном.
     */
    @Test
    void shouldThrowExceptionWhenInvalidYearInSetter() {
        Phone phone = validPhone();

        assertThrows(IllegalArgumentException.class, () -> phone.setYear(1990));
    }

    /**
     * Конструктор має відхиляти некоректні параметри.
     */
    @Test
    void shouldThrowExceptionWhenInvalidConstructorData() {
        assertThrows(IllegalArgumentException.class,
                () -> new Phone("", "X", -5, 0, null, 1900));
    }

    /**
     * Конструктор має створювати об'єкт при коректних даних.
     */
    @Test
    void shouldCreatePhoneWhenDataIsValid() {
        Phone phone = validPhone();

        assertEquals("Apple", phone.getBrand());
        assertEquals(2023, phone.getYear());
    }

    /**
     * Сетер бренду має обрізати зайві пробіли.
     */
    @Test
    void shouldTrimBrandInSetter() {
        Phone phone = validPhone();
        phone.setBrand("  Samsung  ");

        assertEquals("Samsung", phone.getBrand());
    }
}