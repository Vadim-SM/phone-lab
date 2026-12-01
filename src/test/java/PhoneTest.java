import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Автотести для класу {@link Phone}: валідація, конструктор копіювання
 * та статичний лічильник.
 */
class PhoneTest {

    /**
     * Створює коректний телефон для використання в тестах.
     *
     * @return валідний об'єкт Phone
     */
    private Phone validPhone() {
        return new Phone("Apple", "iPhone 15", 899.99, 128, Color.BLACK, 2023);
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
     * Сетер кольору має відхиляти null.
     */
    @Test
    void shouldThrowExceptionWhenNullColorInSetter() {
        Phone phone = validPhone();

        assertThrows(IllegalArgumentException.class, () -> phone.setColor(null));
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
     * Конструктор копіювання має створювати рівний, але окремий об'єкт.
     */
    @Test
    void shouldCreateEqualButSeparateObjectWhenCopying() {
        Phone original = validPhone();
        Phone copy = new Phone(original);

        assertEquals(original, copy);
        assertNotSame(original, copy);
    }

    /**
     * Конструктор копіювання має відхиляти null.
     */
    @Test
    void shouldThrowExceptionWhenCopyingNull() {
        assertThrows(IllegalArgumentException.class, () -> new Phone((Phone) null));
    }

    /**
     * Лічильник має збільшуватися після створення об'єкта
     * і не збільшуватися при невдалому створенні.
     */
    @Test
    void shouldIncreaseCountOnlyForSuccessfullyCreatedObjects() {
        int before = Phone.getCount();
        validPhone();
        assertEquals(before + 1, Phone.getCount());

        assertThrows(IllegalArgumentException.class,
                () -> new Phone("", "X", -5, 0, null, 1900));
        assertEquals(before + 1, Phone.getCount());
    }
}