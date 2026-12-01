import java.util.Objects;

/**
 * Клас, що описує мобільний телефон.
 */
public class Phone {
    private String brand;
    private String model;
    private double price;
    private int memoryGb;
    private String color;
    private int year;

    /**
     * Створює новий телефон.
     *
     * @param brand    бренд
     * @param model    модель
     * @param price    ціна
     * @param memoryGb обсяг пам'яті в ГБ
     * @param color    колір
     * @param year     рік випуску
     */
    public Phone(String brand, String model, double price, int memoryGb, String color, int year) {
        this.brand = brand;
        this.model = model;
        this.price = price;
        this.memoryGb = memoryGb;
        this.color = color;
        this.year = year;
    }

    /**
     * @return бренд телефону
     */
    public String getBrand() {
        return brand;
    }

    /**
     * @param brand новий бренд
     */
    public void setBrand(String brand) {
        this.brand = brand;
    }

    /**
     * @return модель телефону
     */
    public String getModel() {
        return model;
    }

    /**
     * @param model нова модель
     */
    public void setModel(String model) {
        this.model = model;
    }

    /**
     * @return ціна телефону
     */
    public double getPrice() {
        return price;
    }

    /**
     * @param price нова ціна
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * @return обсяг пам'яті в ГБ
     */
    public int getMemoryGb() {
        return memoryGb;
    }

    /**
     * @param memoryGb новий обсяг пам'яті в ГБ
     */
    public void setMemoryGb(int memoryGb) {
        this.memoryGb = memoryGb;
    }

    /**
     * @return колір телефону
     */
    public String getColor() {
        return color;
    }

    /**
     * @param color новий колір
     */
    public void setColor(String color) {
        this.color = color;
    }

    /**
     * @return рік випуску
     */
    public int getYear() {
        return year;
    }

    /**
     * @param year новий рік випуску
     */
    public void setYear(int year) {
        this.year = year;
    }

    /**
     * Повертає текстове представлення телефону.
     *
     * @return рядок з усіма полями
     */
    @Override
    public String toString() {
        return "Phone{brand='" + brand + "', model='" + model
                + "', price=" + price + ", memoryGb=" + memoryGb
                + ", color='" + color + "', year=" + year + "}";
    }

    /**
     * Порівнює телефони за всіма полями.
     *
     * @param o інший об'єкт
     * @return true, якщо всі поля збігаються
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Phone phone = (Phone) o;
        return Double.compare(phone.price, price) == 0
                && memoryGb == phone.memoryGb
                && year == phone.year
                && Objects.equals(brand, phone.brand)
                && Objects.equals(model, phone.model)
                && Objects.equals(color, phone.color);
    }

    /**
     * @return хеш-код, узгоджений з equals
     */
    @Override
    public int hashCode() {
        return Objects.hash(brand, model, price, memoryGb, color, year);
    }
}