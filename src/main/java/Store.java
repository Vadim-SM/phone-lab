import java.util.ArrayList;
import java.util.UUID;

/**
 * Магазин телефонів. Агрегує колекцію об'єктів {@link Phone}
 * та зберігає кількість кожного товару.
 * Списки phones і quantities паралельні: quantities.get(i)
 * це кількість товару phones.get(i).
 */
public class Store {
    private String name;
    private final ArrayList<Phone> phones;
    private final ArrayList<Integer> quantities;

    /**
     * Створює порожній магазин.
     *
     * @param name назва магазину (не порожня)
     * @throws IllegalArgumentException якщо назва null або порожня
     */
    public Store(String name) {
        setName(name);
        this.phones = new ArrayList<>();
        this.quantities = new ArrayList<>();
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
     * Повертає кількість різних товарів (позицій) у магазині.
     *
     * @return кількість позицій
     */
    public int size() {
        return phones.size();
    }

    /**
     * Повертає телефон за індексом.
     *
     * @param index індекс від 0
     * @return телефон
     * @throws IllegalArgumentException якщо індекс некоректний
     */
    public Phone getPhone(int index) {
        checkIndex(index);
        return phones.get(index);
    }

    /**
     * Повертає кількість одиниць товару за індексом.
     *
     * @param index індекс від 0
     * @return кількість одиниць
     * @throws IllegalArgumentException якщо індекс некоректний
     */
    public int getQuantity(int index) {
        checkIndex(index);
        return quantities.get(index);
    }

    /**
     * Додає телефон у магазин. Якщо такий самий об'єкт (за equals)
     * уже є, збільшує його кількість, інакше додає нову позицію.
     *
     * @param ph       телефон (не null)
     * @param quantity кількість (більша за 0)
     * @throws IllegalArgumentException якщо ph null або quantity не додатна
     */
    public void addNewPhone(Phone ph, int quantity) {
        if (ph == null) {
            throw new IllegalArgumentException("Телефон не може бути null");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Кількість має бути більшою за 0");
        }
        int index = indexOf(ph);
        if (index >= 0) {
            quantities.set(index, quantities.get(index) + quantity);
        } else {
            phones.add(ph);
            quantities.add(quantity);
        }
    }

    /**
     * Видаляє позицію (телефон і його кількість) за індексом.
     *
     * @param index індекс від 0
     * @throws IllegalArgumentException якщо індекс некоректний
     */
    public void removePosition(int index) {
        checkIndex(index);
        phones.remove(index);
        quantities.remove(index);
    }

    /**
     * Змінює кількість одиниць товару за індексом.
     *
     * @param index    індекс від 0
     * @param quantity нова кількість (більша за 0)
     * @throws IllegalArgumentException якщо індекс чи кількість некоректні
     */
    public void setQuantity(int index, int quantity) {
        checkIndex(index);
        if (quantity <= 0) {
            throw new IllegalArgumentException("Кількість має бути більшою за 0");
        }
        quantities.set(index, quantity);
    }

    /**
     * Шукає позицію за UUID, заданим рядком. Колекція не змінюється.
     *
     * @param uuidText UUID у текстовому вигляді
     * @return індекс знайденої позиції або -1, якщо не знайдено
     * @throws IllegalArgumentException якщо рядок не є коректним UUID
     */
    public int findByUuid(String uuidText) {
        if (uuidText == null) {
            throw new IllegalArgumentException("UUID не задано");
        }
        UUID target = UUID.fromString(uuidText.trim());
        for (int i = 0; i < phones.size(); i++) {
            if (phones.get(i).getUuid().equals(target)) {
                return i;
            }
        }
        return -1;
    }
    
    /**
     * Шукає телефони за брендом без урахування регістру.
     * Колекція не змінюється.
     *
     * @param brand бренд
     * @return індекси знайдених позицій (може бути порожнім)
     */
    public ArrayList<Integer> findByBrand(String brand) {
        ArrayList<Integer> result = new ArrayList<>();
        for (int i = 0; i < phones.size(); i++) {
            if (phones.get(i).getBrand().equalsIgnoreCase(brand.trim())) {
                result.add(i);
            }
        }
        return result;
    }

    /**
     * Шукає телефони в діапазоні ціни (включно). Колекція не змінюється.
     *
     * @param minPrice мінімальна ціна
     * @param maxPrice максимальна ціна
     * @return індекси знайдених позицій (може бути порожнім)
     */
    public ArrayList<Integer> findByPriceRange(double minPrice, double maxPrice) {
        ArrayList<Integer> result = new ArrayList<>();
        for (int i = 0; i < phones.size(); i++) {
            double price = phones.get(i).getPrice();
            if (price >= minPrice && price <= maxPrice) {
                result.add(i);
            }
        }
        return result;
    }

    /**
     * Шукає телефони з пам'яттю не меншою за задану. Колекція не змінюється.
     *
     * @param minMemory мінімальна пам'ять у ГБ
     * @return індекси знайдених позицій (може бути порожнім)
     */
    public ArrayList<Integer> findByMinMemory(int minMemory) {
        ArrayList<Integer> result = new ArrayList<>();
        for (int i = 0; i < phones.size(); i++) {
            if (phones.get(i).getMemoryGb() >= minMemory) {
                result.add(i);
            }
        }
        return result;
    }

    /**
     * Повертає текстовий опис позиції: телефон і кількість.
     *
     * @param index індекс від 0
     * @return рядок опису
     */
    public String describe(int index) {
        checkIndex(index);
        return phones.get(index) + ", кількість=" + quantities.get(index);
    }

    /**
     * Повертає текстове представлення магазину з UUID кожного товару.
     *
     * @return рядок з назвою та всіма позиціями
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Магазин \"" + name + "\" (позицій: "
                + phones.size() + "):");
        for (int i = 0; i < phones.size(); i++) {
            sb.append("\n").append(i + 1).append(". ").append(describe(i))
                    .append("\n   UUID: ").append(phones.get(i).getUuid());
        }
        return sb.toString();
    }

    /**
     * Шукає індекс об'єкта в колекції за equals.
     *
     * @param ph телефон
     * @return індекс або -1
     */
    private int indexOf(Phone ph) {
        for (int i = 0; i < phones.size(); i++) {
            if (phones.get(i).equals(ph)) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Перевіряє індекс.
     *
     * @param index індекс
     * @throws IllegalArgumentException якщо індекс поза межами
     */
    private void checkIndex(int index) {
        if (index < 0 || index >= phones.size()) {
            throw new IllegalArgumentException("Невірний індекс: " + index);
        }
    }
}
