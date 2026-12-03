/**
 * Смартфон: телефон із операційною системою та кількістю камер.
 */
public class SmartPhone extends Phone {
    private String os;
    private int cameras;

    /**
     * Створює смартфон з перевіркою всіх параметрів.
     *
     * @param brand    бренд
     * @param model    модель
     * @param price    ціна
     * @param memoryGb обсяг пам'яті в ГБ
     * @param color    колір
     * @param year     рік випуску
     * @param os       операційна система (не порожня)
     * @param cameras  кількість камер (від 1 до 10)
     * @throws IllegalArgumentException якщо будь-який параметр некоректний
     */
    public SmartPhone(String brand, String model, double price, int memoryGb,
                      Color color, int year, String os, int cameras) {
        super(brand, model, price, memoryGb, color, year);
        setOs(os);
        setCameras(cameras);
    }

    /**
     * Повертає операційну систему.
     *
     * @return операційна система
     */
    public String getOs() {
        return os;
    }

    /**
     * Встановлює операційну систему.
     *
     * @param os нова операційна система
     * @throws IllegalArgumentException якщо значення null або порожнє
     */
    public void setOs(String os) {
        if (os == null || os.trim().isEmpty()) {
            throw new IllegalArgumentException("Операційна система не може бути порожньою");
        }
        this.os = os.trim();
    }

    /**
     * Повертає кількість камер.
     *
     * @return кількість камер
     */
    public int getCameras() {
        return cameras;
    }

    /**
     * Встановлює кількість камер.
     *
     * @param cameras нова кількість камер
     * @throws IllegalArgumentException якщо значення поза межами 1-10
     */
    public void setCameras(int cameras) {
        if (cameras < 1 || cameras > 10) {
            throw new IllegalArgumentException("Кількість камер має бути від 1 до 10");
        }
        this.cameras = cameras;
    }

    /**
     * Повертає текстове представлення смартфона.
     *
     * @return рядок з усіма полями
     */
    @Override
    public String toString() {
        return "SmartPhone{brand='" + getBrand() + "', model='" + getModel()
                + "', price=" + getPrice() + ", memoryGb=" + getMemoryGb()
                + ", color=" + getColor() + ", year=" + getYear()
                + ", os='" + os + "', cameras=" + cameras + "}";
    }
}