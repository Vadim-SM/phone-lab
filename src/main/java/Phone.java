import java.util.Objects;
import java.util.UUID;

/**
 * Абстрактний клас, що описує мобільний телефон.
 * Усі поля перевіряються на коректність у конструкторі та сетерах.
 * Реалізує Comparable для сортування та Identifiable для доступу до UUID.
 */
public abstract class Phone implements Comparable<Phone>, Identifiable {
    private final UUID uuid;
    private String brand;
    private String model;
    private double price;
    private int memoryGb;
    private Color color;
    private int year;

    /**
     * Створює новий телефон з перевіркою всіх параметрів.
     * UUID генерується автоматично.
     *
     * @param brand    бренд (не порожній)
     * @param model    модель (не порожня)
     * @param price    ціна (більша за 0)
     * @param memoryGb обсяг пам'яті в ГБ (більший за 0)
     * @param color    колір (не null)
     * @param year     рік випуску (від 2000 до 2030)
     * @throws IllegalArgumentException якщо будь-який параметр некоректний
     */
    protected Phone(String brand, String model, double price, int memoryGb, Color color, int year) {
        this.uuid = UUID.randomUUID();
        setBrand(brand);
        setModel(model);
        setPrice(price);
        setMemoryGb(memoryGb);
        setColor(color);
        setYear(year);
    }

    /**
     * Конструктор копіювання для нащадків. Копія є новим об'єктом
     * і отримує новий UUID.
     *
     * @param other телефон, дані якого копіюються
     * @throws IllegalArgumentException якщо other дорівнює null
     */
    protected Phone(Phone other) {
        if (other == null) {
            throw new IllegalArgumentException("Телефон для копіювання не може бути null");
        }
        this.uuid = UUID.randomUUID();
        setBrand(other.brand);
        setModel(other.model);
        setPrice(other.price);
        setMemoryGb(other.memoryGb);
        setColor(other.color);
        setYear(other.year);
    }

    /**
     * Повертає унікальний ідентифікатор телефону.
     *
     * @return UUID телефону
     */
    @Override
    public UUID getUuid() {
        return uuid;
    }

    /**
     * Повертає бренд телефону.
     *
     * @return бренд телефону
     */
    public String getBrand() {
        return brand;
    }

    /**
     * Встановлює бренд телефону.
     *
     * @param brand новий бренд
     * @throws IllegalArgumentException якщо бренд null або порожній
     */
    public void setBrand(String brand) {
        if (brand == null || brand.trim().isEmpty()) {
            throw new IllegalArgumentException("Бренд не може бути порожнім");
        }
        this.brand = brand.trim();
    }

    /**
     * Повертає модель телефону.
     *
     * @return модель телефону
     */
    public String getModel() {
        return model;
    }

    /**
     * Встановлює модель телефону.
     *
     * @param model нова модель
     * @throws IllegalArgumentException якщо модель null або порожня
     */
    public void setModel(String model) {
        if (model == null || model.trim().isEmpty()) {
            throw new IllegalArgumentException("Модель не може бути порожньою");
        }
        this.model = model.trim();
    }

    /**
     * Повертає ціну телефону.
     *
     * @return ціна телефону
     */
    public double getPrice() {
        return price;
    }

    /**
     * Встановлює ціну телефону.
     *
     * @param price нова ціна
     * @throws IllegalArgumentException якщо ціна не додатна
     */
    public void setPrice(double price) {
        if (price <= 0 || Double.isNaN(price) || Double.isInfinite(price)) {
            throw new IllegalArgumentException("Ціна має бути додатним числом");
        }
        this.price = price;
    }
    
    /**
     * Повертає обсяг пам'яті.
     *
     * @return обсяг пам'яті в ГБ
     */
    public int getMemoryGb() {
        return memoryGb;
    }

    /**
     * Встановлює обсяг пам'яті.
     *
     * @param memoryGb новий обсяг пам'яті в ГБ
     * @throws IllegalArgumentException якщо обсяг не додатний
     */
    public void setMemoryGb(int memoryGb) {
        if (memoryGb <= 0) {
            throw new IllegalArgumentException("Пам'ять має бути більшою за 0");
        }
        this.memoryGb = memoryGb;
    }

    /**
     * Повертає колір телефону.
     *
     * @return колір телефону
     */
    public Color getColor() {
        return color;
    }

    /**
     * Встановлює колір телефону.
     *
     * @param color новий колір
     * @throws IllegalArgumentException якщо колір null
     */
    public void setColor(Color color) {
        if (color == null) {
            throw new IllegalArgumentException("Колір не може бути null");
        }
        this.color = color;
    }

    /**
     * Повертає рік випуску.
     *
     * @return рік випуску
     */
    public int getYear() {
        return year;
    }

    /**
     * Встановлює рік випуску.
     *
     * @param year новий рік випуску
     * @throws IllegalArgumentException якщо рік поза межами 2000-2030
     */
    public void setYear(int year) {
        if (year < 2000 || year > 2030) {
            throw new IllegalArgumentException("Рік має бути від 2000 до 2030");
        }
        this.year = year;
    }

    /**
     * Порівнює телефони для сортування: за брендом (без урахування регістру),
     * потім за моделлю, потім за ціною.
     *
     * @param other інший телефон
     * @return від'ємне, нуль або додатне число
     * @throws NullPointerException якщо other дорівнює null
     */
    @Override
    public int compareTo(Phone other) {
        int result = brand.compareToIgnoreCase(other.brand);
        if (result != 0) {
            return result;
        }
        result = model.compareToIgnoreCase(other.model);
        if (result != 0) {
            return result;
        }
        return Double.compare(price, other.price);
    }

    /**
     * Повертає короткий опис: тип, бренд, модель і UUID.
     *
     * @return короткий рядок з UUID
     */
    public String toShortString() {
        return getClass().getSimpleName() + ": " + brand + " " + model + " | UUID: " + uuid;
    }

    /**
     * Повертає текстове представлення телефону (без UUID).
     *
     * @return рядок з усіма полями
     */
    @Override
    public String toString() {
        return getClass().getSimpleName() + "{brand='" + brand + "', model='" + model
                + "', price=" + price + ", memoryGb=" + memoryGb
                + ", color=" + color + ", year=" + year + "}";
    }

    /**
     * Порівнює телефони за всіма полями, крім UUID.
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
                && color == phone.color;
    }

    /**
     * Повертає хеш-код, узгоджений з equals.
     *
     * @return хеш-код
     */
    @Override
    public int hashCode() {
        return Objects.hash(brand, model, price, memoryGb, color, year);
    }
}
