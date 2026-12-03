import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Автотести для {@link PhoneFileStorage}: формат рядка файлу
 * та обробка некоректних даних.
 */
class PhoneFileStorageTest {

    /**
     * Перевіряє, що Phone після запису в рядок і читання лишається рівним.
     */
    @Test
    void shouldRestorePhoneFromLine() {
        Phone original = new Phone("Apple", "iPhone 15", 899.99, 128, Color.BLACK, 2023);

        Phone restored = PhoneFileStorage.parseLine(PhoneFileStorage.toLine(original));

        assertEquals(original, restored);
    }

    /**
     * Перевіряє, що GamingPhone відновлюється як GamingPhone з усіма полями.
     */
    @Test
    void shouldRestoreGamingPhoneWithItsType() {
        Phone original = new GamingPhone("Asus", "ROG", 999, 512, Color.BLACK, 2024,
                "Android", 3, 144, true);

        Phone restored = PhoneFileStorage.parseLine(PhoneFileStorage.toLine(original));

        assertTrue(restored instanceof GamingPhone);
        assertEquals(original.toString(), restored.toString());
    }

    /**
     * Перевіряє відновлення Tablet і KeypadPhone.
     */
    @Test
    void shouldRestoreTabletAndKeypadPhone() {
        Phone tablet = new Tablet("Apple", "iPad", 599, 128, Color.GRAY, 2023, 11, true);
        Phone keypad = new KeypadPhone("Nokia", "3310", 59.9, 1, Color.GRAY, 2005, 20, false);

        assertEquals(tablet.toString(),
                PhoneFileStorage.parseLine(PhoneFileStorage.toLine(tablet)).toString());
        assertEquals(keypad.toString(),
                PhoneFileStorage.parseLine(PhoneFileStorage.toLine(keypad)).toString());
    }

    /**
     * Невідомий тип у рядку має давати виняток.
     */
    @Test
    void shouldThrowExceptionWhenUnknownType() {
        assertThrows(IllegalArgumentException.class,
                () -> PhoneFileStorage.parseLine("Radio;A;B;1.0;1;BLACK;2020"));
    }

    /**
     * Нечислове значення ціни має давати виняток.
     */
    @Test
    void shouldThrowExceptionWhenPriceIsNotNumber() {
        assertThrows(IllegalArgumentException.class,
                () -> PhoneFileStorage.parseLine("Phone;A;B;abc;1;BLACK;2020"));
    }

    /**
     * Некоректні значення (рік поза межами) мають давати виняток.
     */
    @Test
    void shouldThrowExceptionWhenYearIsInvalid() {
        assertThrows(IllegalArgumentException.class,
                () -> PhoneFileStorage.parseLine("Phone;A;B;10.0;1;BLACK;1990"));
    }

    /**
     * Невідомий колір має давати виняток.
     */
    @Test
    void shouldThrowExceptionWhenColorIsUnknown() {
        assertThrows(IllegalArgumentException.class,
                () -> PhoneFileStorage.parseLine("Phone;A;B;10.0;1;PINK;2020"));
    }
}