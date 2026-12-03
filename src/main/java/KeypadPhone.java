/**
 * Кнопковий телефон: телефон із типом клавіатури та наявністю радіо.
 */
public class KeypadPhone extends Phone {
    private int buttons;
    private boolean hasRadio;

    /**
     * Створює кнопковий телефон з перевіркою всіх параметрів.
     *
     * @param brand    бренд
     * @param model    модель
     * @param price    ціна
     * @param memoryGb обсяг пам'яті в ГБ
     * @param color    колір
     * @param year     рік випуску
     * @param buttons  кількість кнопок (від 10 до 60)
     * @param hasRadio чи є FM-радіо
     * @throws IllegalArgumentException якщо будь-який параметр некоректний
     */
    public KeypadPhone(String brand, String model, double price, int memoryGb,
                       Color color, int year, int buttons, boolean hasRadio) {
        super(brand, model, price, memoryGb, color, year);
        setButtons(buttons);
        this.hasRadio = hasRadio;
    }

    /**
     * Повертає кількість кнопок.
     *
     * @return кількість кнопок
     */
    public int getButtons() {
        return buttons;
    }

    /**
     * Встановлює кількість кнопок.
     *
     * @param buttons нова кількість кнопок
     * @throws IllegalArgumentException якщо значення поза межами 10-60
     */
    public void setButtons(int buttons) {
        if (buttons < 10 || buttons > 60) {
            throw new IllegalArgumentException("Кількість кнопок має бути від 10 до 60");
        }
        this.buttons = buttons;
    }

    /**
     * Повідомляє, чи є FM-радіо.
     *
     * @return true, якщо радіо є
     */
    public boolean isHasRadio() {
        return hasRadio;
    }

    /**
     * Встановлює наявність FM-радіо.
     *
     * @param hasRadio чи є радіо
     */
    public void setHasRadio(boolean hasRadio) {
        this.hasRadio = hasRadio;
    }

    /**
     * Повертає текстове представлення кнопкового телефона.
     *
     * @return рядок з усіма полями
     */
    @Override
    public String toString() {
        return "KeypadPhone{brand='" + getBrand() + "', model='" + getModel()
                + "', price=" + getPrice() + ", memoryGb=" + getMemoryGb()
                + ", color=" + getColor() + ", year=" + getYear()
                + ", buttons=" + buttons + ", hasRadio=" + hasRadio + "}";
    }
}