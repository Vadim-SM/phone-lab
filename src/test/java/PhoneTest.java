import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Автотести для ієрархії Phone та її нащадків.
 */
class PhoneTest {

    /**
     * Створює коректний смартфон для тестів.
     *
     * @return валідний SmartPhone
     */
    private SmartPhone validPhone() {
        return new SmartPhone("Apple", "iPhone 15", 899.99, 128, Color.BLACK, 2023, "iOS", 3);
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
     * Конструктор має відхиляти некоректні параметри.
     */
    @Test
    void shouldThrowExceptionWhenInvalidConstructorData() {
        assertThrows(IllegalArgumentException.class,
                () -> new SmartPhone("", "X", -5, 0, null, 1900, "Android", 3));
    }

    /**
     * Конструктор смартфона має відхиляти порожню операційну систему.
     */
    @Test
    void shouldThrowExceptionWhenEmptyOsInSmartPhoneConstructor() {
        assertThrows(IllegalArgumentException.class,
                () -> new SmartPhone("Samsung", "S24", 799, 256, Color.BLUE, 2024, " ", 3));
    }

    /**
     * Конструктор кнопкового телефона має відхиляти некоректну кількість кнопок.
     */
    @Test
    void shouldThrowExceptionWhenInvalidButtonsInKeypadPhoneConstructor() {
        assertThrows(IllegalArgumentException.class,
                () -> new KeypadPhone("Nokia", "3310", 59.9, 1, Color.GRAY, 2005, 5, true));
    }

    /**
     * Конструктор планшета має відхиляти некоректну діагональ.
     */
    @Test
    void shouldThrowExceptionWhenInvalidScreenInTablet() {
        assertThrows(IllegalArgumentException.class,
                () -> new Tablet("Apple", "iPad", 599, 128, Color.GRAY, 2023, 3, true));
    }

    /**
     * Конструктор ігрового смартфона має відхиляти некоректну частоту екрана.
     */
    @Test
    void shouldThrowExceptionWhenInvalidRefreshRateInGamingPhone() {
        assertThrows(IllegalArgumentException.class,
                () -> new GamingPhone("Asus", "ROG", 999, 512, Color.BLACK, 2024,
                        "Android", 3, 30, true));
    }

    /**
     * Поліморфізм: toString() реального класу через посилання на Phone.
     */
    @Test
    void shouldUseOverriddenToStringForAllTypes() {
        ArrayList<Phone> phones = new ArrayList<>();
        phones.add(validPhone());
        phones.add(new KeypadPhone("Nokia", "3310", 59.9, 1, Color.GRAY, 2005, 20, true));
        phones.add(new Tablet("Apple", "iPad", 599, 128, Color.GRAY, 2023, 11, true));
        phones.add(new GamingPhone("Asus", "ROG", 999, 512, Color.BLACK, 2024,
                "Android", 3, 144, true));

        assertTrue(phones.get(0).toString().startsWith("SmartPhone{"));
        assertTrue(phones.get(1).toString().startsWith("KeypadPhone{"));
        assertTrue(phones.get(2).toString().startsWith("Tablet{"));
        assertTrue(phones.get(3).toString().startsWith("GamingPhone{"));
    }
}
