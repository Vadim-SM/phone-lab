import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Зберігання та відновлення колекції телефонів у текстовому файлі.
 * Формат: один об'єкт на рядок, поля розділені символом ";".
 * Перше поле визначає тип об'єкта.
 */
public class PhoneFileStorage {
    private static final String SEPARATOR = ";";

    /**
     * Зчитує телефони з файлу. Некоректні рядки пропускаються
     * з повідомленням. Якщо файлу немає, повертається порожній список.
     *
     * @param fileName ім'я файлу
     * @return список прочитаних телефонів
     */
    public static ArrayList<Phone> load(String fileName) {
        ArrayList<Phone> phones = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.trim().isEmpty()) {
                    continue;
                }
                try {
                    phones.add(parseLine(line));
                } catch (IllegalArgumentException e) {
                    System.out.println("Рядок " + lineNumber + " пропущено: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("Файл " + fileName + " не прочитано (" + e.getMessage()
                    + "). Починаємо з порожньої колекції.");
        }
        return phones;
    }

    /**
     * Записує всі телефони у файл (перезаписує його).
     *
     * @param phones   список телефонів
     * @param fileName ім'я файлу
     */
    public static void save(ArrayList<Phone> phones, String fileName) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (int i = 0; i < phones.size(); i++) {
                writer.write(toLine(phones.get(i)));
                writer.newLine();
            }
            System.out.println("Збережено об'єктів: " + phones.size());
        } catch (IOException e) {
            System.out.println("Помилка запису: " + e.getMessage());
        }
    }

    /**
     * Перетворює телефон на рядок файлу.
     *
     * @param phone телефон
     * @return рядок у форматі файлу
     */
    static String toLine(Phone phone) {
        String common = phone.getBrand() + SEPARATOR + phone.getModel() + SEPARATOR
                + phone.getPrice() + SEPARATOR + phone.getMemoryGb() + SEPARATOR
                + phone.getColor().name() + SEPARATOR + phone.getYear();

        if (phone instanceof GamingPhone) {
            GamingPhone g = (GamingPhone) phone;
            return "GamingPhone" + SEPARATOR + common + SEPARATOR + g.getOs() + SEPARATOR
                    + g.getCameras() + SEPARATOR + g.getRefreshRateHz() + SEPARATOR + g.isHasCooler();
        }
        if (phone instanceof SmartPhone) {
            SmartPhone s = (SmartPhone) phone;
            return "SmartPhone" + SEPARATOR + common + SEPARATOR + s.getOs() + SEPARATOR
                    + s.getCameras();
        }
        if (phone instanceof KeypadPhone) {
            KeypadPhone k = (KeypadPhone) phone;
            return "KeypadPhone" + SEPARATOR + common + SEPARATOR + k.getButtons() + SEPARATOR
                    + k.isHasRadio();
        }
        if (phone instanceof Tablet) {
            Tablet t = (Tablet) phone;
            return "Tablet" + SEPARATOR + common + SEPARATOR + t.getScreenInches() + SEPARATOR
                    + t.isHasStylus();
        }
        return "Phone" + SEPARATOR + common;
    }

    /**
     * Створює телефон з рядка файлу.
     *
     * @param line рядок файлу
     * @return створений об'єкт
     * @throws IllegalArgumentException якщо рядок некоректний
     */
    static Phone parseLine(String line) {
        String[] f = line.split(SEPARATOR, -1);
        if (f.length < 7) {
            throw new IllegalArgumentException("замало полів");
        }
        String type = f[0].trim();
        int expected = expectedFields(type);
        if (f.length != expected) {
            throw new IllegalArgumentException("для типу " + type + " потрібно полів: " + expected);
        }
        try {
            String brand = f[1];
            String model = f[2];
            double price = Double.parseDouble(f[3].trim());
            int memory = Integer.parseInt(f[4].trim());
            Color color = Color.valueOf(f[5].trim());
            int year = Integer.parseInt(f[6].trim());

            switch (type) {
                case "Phone":
                    return new Phone(brand, model, price, memory, color, year);
                case "SmartPhone":
                    return new SmartPhone(brand, model, price, memory, color, year,
                            f[7], Integer.parseInt(f[8].trim()));
                case "KeypadPhone":
                    return new KeypadPhone(brand, model, price, memory, color, year,
                            Integer.parseInt(f[7].trim()), parseBoolean(f[8]));
                case "Tablet":
                    return new Tablet(brand, model, price, memory, color, year,
                            Double.parseDouble(f[7].trim()), parseBoolean(f[8]));
                default:
                    return new GamingPhone(brand, model, price, memory, color, year,
                            f[7], Integer.parseInt(f[8].trim()),
                            Integer.parseInt(f[9].trim()), parseBoolean(f[10]));
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("некоректне число");
        }
    }

    /**
     * Повертає очікувану кількість полів для типу.
     *
     * @param type назва типу
     * @return кількість полів
     * @throws IllegalArgumentException якщо тип невідомий
     */
    private static int expectedFields(String type) {
        switch (type) {
            case "Phone":
                return 7;
            case "SmartPhone":
            case "KeypadPhone":
            case "Tablet":
                return 9;
            case "GamingPhone":
                return 11;
            default:
                throw new IllegalArgumentException("невідомий тип " + type);
        }
    }

    /**
     * Строго розбирає boolean: лише true або false.
     *
     * @param value текст
     * @return значення
     * @throws IllegalArgumentException якщо текст не true/false
     */
    private static boolean parseBoolean(String value) {
        String v = value.trim();
        if (v.equals("true")) {
            return true;
        }
        if (v.equals("false")) {
            return false;
        }
        throw new IllegalArgumentException("очікувалось true або false");
    }
}