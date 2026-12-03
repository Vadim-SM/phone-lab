/**
 * Ігровий смартфон: смартфон з високою частотою оновлення екрана
 * та активним охолодженням.
 */
public class GamingPhone extends SmartPhone {
    private int refreshRateHz;
    private boolean hasCooler;

    /**
     * Створює ігровий смартфон з перевіркою всіх параметрів.
     *
     * @param brand         бренд
     * @param model         модель
     * @param price         ціна
     * @param memoryGb      обсяг пам'яті в ГБ
     * @param color         колір
     * @param year          рік випуску
     * @param os            операційна система
     * @param cameras       кількість камер
     * @param refreshRateHz частота оновлення екрана в Гц (від 60 до 240)
     * @param hasCooler     чи є активне охолодження
     * @throws IllegalArgumentException якщо будь-який параметр некоректний
     */
    public GamingPhone(String brand, String model, double price, int memoryGb,
                       Color color, int year, String os, int cameras,
                       int refreshRateHz, boolean hasCooler) {
        super(brand, model, price, memoryGb, color, year, os, cameras);
        setRefreshRateHz(refreshRateHz);
        this.hasCooler = hasCooler;
    }

    /**
     * Повертає частоту оновлення екрана.
     *
     * @return частота в Гц
     */
    public int getRefreshRateHz() {
        return refreshRateHz;
    }

    /**
     * Встановлює частоту оновлення екрана.
     *
     * @param refreshRateHz нова частота в Гц
     * @throws IllegalArgumentException якщо значення поза межами 60-240
     */
    public void setRefreshRateHz(int refreshRateHz) {
        if (refreshRateHz < 60 || refreshRateHz > 240) {
            throw new IllegalArgumentException("Частота має бути від 60 до 240 Гц");
        }
        this.refreshRateHz = refreshRateHz;
    }

    /**
     * Повідомляє, чи є активне охолодження.
     *
     * @return true, якщо охолодження є
     */
    public boolean isHasCooler() {
        return hasCooler;
    }

    /**
     * Встановлює наявність активного охолодження.
     *
     * @param hasCooler чи є охолодження
     */
    public void setHasCooler(boolean hasCooler) {
        this.hasCooler = hasCooler;
    }

    /**
     * Повертає текстове представлення ігрового смартфона.
     *
     * @return рядок з усіма полями
     */
    @Override
    public String toString() {
        return "GamingPhone{brand='" + getBrand() + "', model='" + getModel()
                + "', price=" + getPrice() + ", memoryGb=" + getMemoryGb()
                + ", color=" + getColor() + ", year=" + getYear()
                + ", os='" + getOs() + "', cameras=" + getCameras()
                + ", refreshRateHz=" + refreshRateHz + ", hasCooler=" + hasCooler + "}";
    }
}