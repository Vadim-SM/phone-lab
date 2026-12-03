/**
 * Планшет: телефон із великим екраном та підтримкою стилуса.
 */
public class Tablet extends Phone {
    private double screenInches;
    private boolean hasStylus;

    /**
     * Створює планшет з перевіркою всіх параметрів.
     *
     * @param brand        бренд
     * @param model        модель
     * @param price        ціна
     * @param memoryGb     обсяг пам'яті в ГБ
     * @param color        колір
     * @param year         рік випуску
     * @param screenInches діагональ екрана в дюймах (від 7 до 15)
     * @param hasStylus    чи підтримується стилус
     * @throws IllegalArgumentException якщо будь-який параметр некоректний
     */
    public Tablet(String brand, String model, double price, int memoryGb,
                  Color color, int year, double screenInches, boolean hasStylus) {
        super(brand, model, price, memoryGb, color, year);
        setScreenInches(screenInches);
        this.hasStylus = hasStylus;
    }

    /**
     * Повертає діагональ екрана.
     *
     * @return діагональ у дюймах
     */
    public double getScreenInches() {
        return screenInches;
    }

    /**
     * Встановлює діагональ екрана.
     *
     * @param screenInches нова діагональ у дюймах
     * @throws IllegalArgumentException якщо значення поза межами 7-15
     */
    public void setScreenInches(double screenInches) {
        if (Double.isNaN(screenInches) || screenInches < 7 || screenInches > 15) {
            throw new IllegalArgumentException("Діагональ має бути від 7 до 15 дюймів");
        }
        this.screenInches = screenInches;
    }

    /**
     * Повідомляє, чи підтримується стилус.
     *
     * @return true, якщо стилус підтримується
     */
    public boolean isHasStylus() {
        return hasStylus;
    }

    /**
     * Встановлює підтримку стилуса.
     *
     * @param hasStylus чи підтримується стилус
     */
    public void setHasStylus(boolean hasStylus) {
        this.hasStylus = hasStylus;
    }

    /**
     * Повертає текстове представлення планшета.
     *
     * @return рядок з усіма полями
     */
    @Override
    public String toString() {
        return "Tablet{brand='" + getBrand() + "', model='" + getModel()
                + "', price=" + getPrice() + ", memoryGb=" + getMemoryGb()
                + ", color=" + getColor() + ", year=" + getYear()
                + ", screenInches=" + screenInches + ", hasStylus=" + hasStylus + "}";
    }
}