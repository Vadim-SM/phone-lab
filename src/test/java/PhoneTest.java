import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Автотести для ієрархії класів: {@link Phone}, {@link SmartPhone},
 * {@link KeypadPhone}, {@link Tablet} і {@link GamingPhone}.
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
     * Сетер смартфона має відхиляти некоректну кількість камер.
     */
    @Test
    void shouldThrowExceptionWhenInvalidCamerasInSmartPhone() {
        SmartPhone phone = new SmartPhone("Samsung", "S24", 799, 256, Color.BLUE, 2024, "Android", 3);

        assertThrows(IllegalArgumentException.class, () -> phone.setCameras(0));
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
     * Сетер планшета має відхиляти некоректну діагональ.
     */
    @Test
    void shouldThrowExceptionWhenInvalidScreenInTabletSetter() {
        Tablet tablet = new Tablet("Apple", "iPad", 599, 128, Color.GRAY, 2023, 11, true);

        assertThrows(IllegalArgumentException.class, () -> tablet.setScreenInches(20));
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
     * Ігровий смартфон має успадковувати перевірки від SmartPhone.
     */
    @Test
    void shouldInheritValidationFromSmartPhoneInGamingPhone() {
        assertThrows(IllegalArgumentException.class,
                () -> new GamingPhone("Asus", "ROG", 999, 512, Color.BLACK, 2024,
                        " ", 3, 144, true));
    }

    /**
     * Поліморфізм: усі п'ять типів в одному списку, toString() реального класу.
     */
    @Test
    void shouldUseOverriddenToStringForAllFiveTypes() {
        ArrayList<Phone> phones = new ArrayList<>();
        phones.add(validPhone());
        phones.add(new SmartPhone("Samsung", "S24", 799, 256, Color.BLUE, 2024, "Android", 3));
        phones.add(new KeypadPhone("Nokia", "3310", 59.9, 1, Color.GRAY, 2005, 20, true));
        phones.add(new Tablet("Apple", "iPad", 599, 128, Color.GRAY, 2023, 11, true));
        phones.add(new GamingPhone("Asus", "ROG", 999, 512, Color.BLACK, 2024,
                "Android", 3, 144, true));

        assertTrue(phones.get(0).toString().startsWith("Phone{"));
        assertTrue(phones.get(1).toString().startsWith("SmartPhone{"));
        assertTrue(phones.get(2).toString().startsWith("KeypadPhone{"));
        assertTrue(phones.get(3).toString().startsWith("Tablet{"));
        assertTrue(phones.get(4).toString().startsWith("GamingPhone{"));
        assertTrue(phones.get(4) instanceof SmartPhone);
    }
}
