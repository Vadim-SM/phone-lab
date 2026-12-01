import java.util.ArrayList;

/**
 * Магазин телефонів. Агрегує об'єкти {@link Phone}:
 * телефони існують незалежно від магазину і лише зберігаються в ньому.
 */
public class PhoneStore {
    private String name;
    private final ArrayList<Phone> phones;

    /**
     * Створює порожній магазин.
     *
     * @param name назва магазину (не порожня)
     * @throws IllegalArgumentException якщо назва null або порожня
     */
    public PhoneStore(String name) {
        setName(name);
        this.phones = new ArrayList<>();
    }

    /**
     * Повертає назву магазину.
     *
     * @return назва магазину
     */
    public String getName() {
        return name;
    }

    /**
     * Встановлює назву магазину.
     *
     * @param name нова назва
     * @throws IllegalArgumentException якщо назва null або порожня
     */
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Назва магазину не може бути порожньою");
        }
        this.name = name.trim();
    }

    /**
     * Додає телефон до магазину.
     *
     * @param phone телефон (не null)
     * @throws IllegalArgumentException якщо phone дорівнює null
     */
    public void addPhone(Phone phone) {
        if (phone == null) {
            throw new IllegalArgumentException("Телефон не може бути null");
        }
        phones.add(phone);
    }

    /**
     * Повертає кількість