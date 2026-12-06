import java.util.ArrayList;
import java.util.Scanner;

/**
 * Драйвер програми: консольне меню для роботи з ієрархією телефонів.
 * Дані зчитуються з input.txt на старті й записуються туди при завершенні.
 * Підтримується пошук об'єктів за кількома критеріями.
 */
public class Main {
    private static final String FILE_NAME = "input.txt";

    /**
     * Точка входу в програму.
     *
     * @param args аргументи командного рядка (не використовуються)
     */
    public static void main(String[] args) {
        printHeader();
        Scanner scanner = new Scanner(System.in);
        ArrayList<Phone> phones = PhoneFileStorage.load(FILE_NAME);
        System.out.println("Завантажено об'єктів: " + phones.size());

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt(scanner, "Ваш вибір: ");

            switch (choice) {
                case 1:
                    searchMenu(scanner, phones);
                    break;
                case 2:
                    createObject(scanner, phones);
                    break;
                case 3:
                    printAll(phones);
                    break;
                case 4:
                    running = false;
                    PhoneFileStorage.save(phones, FILE_NAME);
                    System.out.println("Роботу завершено.");
                    break;
                default:
                    System.out.println("Помилка: оберіть пункт від 1 до 4.");
            }
        }

        scanner.close();
    }

    /**
     * Виводить інформаційну шапку програми.
     */
    private static void printHeader() {
        System.out.println("==============================");
        System.out.println(" Практична робота №10");
        System.out.println(" Телефони (варіант 3)");
        System.out.println("==============================");
    }

    /**
     * Виводить головне меню.
     */
    private static void printMenu() {
        System.out.println("\n=== МЕНЮ ===");
        System.out.println("1. Пошук об'єкта");
        System.out.println("2. Створити новий об'єкт");
        System.out.println("3. Вивести інформацію про всі об'єкти");
        System.out.println("4. Завершити роботу (зі збереженням)");
    }

    /**
     * Підменю пошуку: обирає критерій, виконує пошук і виводить результат.
     * Пункт 0 повертає в головне меню. Колекція не змінюється.
     *
     * @param scanner джерело введення
     * @param phones  список телефонів
     */
    private static void searchMenu(Scanner scanner, ArrayList<Phone> phones) {
        System.out.println("\n--- Пошук об'єкта ---");
        System.out.println("1. За брендом");
        System.out.println("2. За діапазоном ціни");
        System.out.println("3. За мінімальним обсягом пам'яті");
        System.out.println("4. За типом об'єкта");
        System.out.println("0. Назад у головне меню");

        int criterion = readInt(scanner, "Оберіть критерій: ");
        ArrayList<Phone> found;

        switch (criterion) {
            case 0:
                System.out.println("Повернення в головне меню.");
                return;
            case 1:
                found = findByBrand(phones, readNonEmpty(scanner, "Бренд: "));
                break;
            case 2:
                found = searchByPrice(scanner, phones);
                break;
            case 3:
                found = findByMinMemory(phones, readInt(scanner, "Мінімальна пам'ять (ГБ): "));
                break;
            case 4:
                found = searchByType(scanner, phones);
                break;
            default:
                System.out.println("Помилка: оберіть пункт від 0 до 4.");
                return;
        }
        printSearchResult(found);
    }

    /**
     * Зчитує діапазон ціни й виконує пошук.
     *
     * @param scanner джерело введення
     * @param phones  список телефонів
     * @return знайдені телефони
     */
    private static ArrayList<Phone> searchByPrice(Scanner scanner, ArrayList<Phone> phones) {
        double min = readDouble(scanner, "Ціна від: ");
        double max = readDouble(scanner, "Ціна до: ");
        if (min > max) {
            System.out.println("Межі переставлено: нижня не може бути більшою за верхню.");
            double tmp = min;
            min = max;
            max = tmp;
        }
        return findByPriceRange(phones, min, max);
    }

    /**
     * Дає обрати тип об'єкта зі списку й виконує пошук.
     *
     * @param scanner джерело введення
     * @param phones  список телефонів
     * @return знайдені телефони
     */
    private static ArrayList<Phone> searchByType(Scanner scanner, ArrayList<Phone> phones) {
        String[] types = {"Phone", "SmartPhone", "KeypadPhone", "Tablet", "GamingPhone"};
        for (int i = 0; i < types.length; i++) {
            System.out.println((i + 1) + ". " + types[i]);
        }
        while (true) {
            int number = readInt(scanner, "Номер типу: ");
            if (number >= 1 && number <= types.length) {
                return findByType(phones, types[number - 1]);
            }
            System.out.println("Помилка: оберіть номер від 1 до " + types.length + ".");
        }
    }

    /**
     * Шукає телефони за брендом без урахування регістру.
     * Колекція не змінюється.
     *
     * @param phones список телефонів
     * @param brand  бренд для пошуку
     * @return список знайдених телефонів (може бути порожнім)
     */
    private static ArrayList<Phone> findByBrand(ArrayList<Phone> phones, String brand) {
        ArrayList<Phone> result = new ArrayList<>();
        for (int i = 0; i < phones.size(); i++) {
            Phone phone = phones.get(i);
            if (phone.getBrand().equalsIgnoreCase(brand.trim())) {
                result.add(phone);
            }
        }
        return result;
    }

    /**
     * Шукає телефони, ціна яких лежить у заданому діапазоні (включно).
     * Колекція не змінюється.
     *
     * @param phones   список телефонів
     * @param minPrice мінімальна ціна
     * @param maxPrice максимальна ціна
     * @return список знайдених телефонів (може бути порожнім)
     */
    private static ArrayList<Phone> findByPriceRange(ArrayList<Phone> phones,
                                                     double minPrice, double maxPrice) {
        ArrayList<Phone> result = new ArrayList<>();
        for (int i = 0; i < phones.size(); i++) {
            Phone phone = phones.get(i);
            if (phone.getPrice() >= minPrice && phone.getPrice() <= maxPrice) {
                result.add(phone);
            }
        }
        return result;
    }

    /**
     * Шукає телефони з обсягом пам'яті не меншим за задане значення.
     * Колекція не змінюється.
     *
     * @param phones    список телефонів
     * @param minMemory мінімальний обсяг пам'яті в ГБ
     * @return список знайдених телефонів (може бути порожнім)
     */
    private static ArrayList<Phone> findByMinMemory(ArrayList<Phone> phones, int minMemory) {
        ArrayList<Phone> result = new ArrayList<>();
        for (int i = 0; i < phones.size(); i++) {
            Phone phone = phones.get(i);
            if (phone.getMemoryGb() >= minMemory) {
                result.add(phone);
            }
        }
        return result;
    }

    /**
     * Шукає телефони за точним типом об'єкта (за назвою класу).
     * Колекція не змінюється.
     *
     * @param phones   список телефонів
     * @param typeName назва класу, наприклад "Tablet"
     * @return список знайдених телефонів (може бути порожнім)
     */
    private static ArrayList<Phone> findByType(ArrayList<Phone> phones, String typeName) {
        ArrayList<Phone> result = new ArrayList<>();
        for (int i = 0; i < phones.size(); i++) {
            Phone phone = phones.get(i);
            if (phone.getClass().getSimpleName().equals(typeName)) {
                result.add(phone);
            }
        }
        return result;
    }

    /**
     * Виводить результат пошуку або повідомлення про відсутність збігів.
     *
     * @param found список знайдених телефонів
     */
    private static void printSearchResult(ArrayList<Phone> found) {
        if (found.isEmpty()) {
            System.out.println("Жоден об'єкт не відповідає умовам пошуку.");
            return;
        }
        System.out.println("\n=== Знайдено об'єктів: " + found.size() + " ===");
        for (int i = 0; i < found.size(); i++) {
            System.out.println((i + 1) + ". " + found.get(i));
        }
    }

    /**
     * Виводить усі об'єкти зі списку через посилання на базовий тип.
     *
     * @param phones список телефонів
     */
    private static void printAll(ArrayList<Phone> phones) {
        if (phones.isEmpty()) {
            System.out.println("Список порожній.");
            return;
        }
        System.out.println("\n=== Список об'єктів ===");
        for (int i = 0; i < phones.size(); i++) {
            Phone phone = phones.get(i);
            System.out.println((i + 1) + ". " + phone);
        }
    }
    
    /**
     * Дає обрати тип нового об'єкта й створює його.
     * Пункт 0 повертає в головне меню без створення.
     *
     * @param scanner джерело введення
     * @param phones  список телефонів
     */
    private static void createObject(Scanner scanner, ArrayList<Phone> phones) {
        System.out.println("\n--- Тип об'єкта ---");
        System.out.println("1. Phone");
        System.out.println("2. SmartPhone");
        System.out.println("3. KeypadPhone");
        System.out.println("4. Tablet");
        System.out.println("5. GamingPhone");
        System.out.println("0. Назад у головне меню");

        int type = readInt(scanner, "Оберіть тип: ");
        if (type == 0) {
            System.out.println("Повернення в головне меню.");
            return;
        }
        if (type < 1 || type > 5) {
            System.out.println("Помилка: оберіть пункт від 0 до 5.");
            return;
        }

        System.out.println("\nВведіть спільні дані:");
        String brand = readNonEmpty(scanner, "Бренд: ");
        String model = readNonEmpty(scanner, "Модель: ");
        double price = readDouble(scanner, "Ціна: ");
        int memory = readInt(scanner, "Пам'ять (ГБ): ");
        Color color = readColor(scanner);
        int year = readInt(scanner, "Рік випуску (2000-2030): ");

        try {
            Phone phone = buildPhone(scanner, type, brand, model, price, memory, color, year);
            phones.add(phone);
            System.out.println("Об'єкт додано.");
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
            System.out.println("Об'єкт не створено.");
        }
    }

    /**
     * Зчитує додаткові поля обраного типу й створює об'єкт.
     *
     * @param scanner джерело введення
     * @param type    номер типу (1-5)
     * @param brand   бренд
     * @param model   модель
     * @param price   ціна
     * @param memory  пам'ять у ГБ
     * @param color   колір
     * @param year    рік випуску
     * @return створений об'єкт
     * @throws IllegalArgumentException якщо дані некоректні
     */
    private static Phone buildPhone(Scanner scanner, int type, String brand, String model,
                                    double price, int memory, Color color, int year) {
        switch (type) {
            case 2: {
                String os = readNonEmpty(scanner, "Операційна система: ");
                int cameras = readInt(scanner, "Кількість камер (1-10): ");
                return new SmartPhone(brand, model, price, memory, color, year, os, cameras);
            }
            case 3: {
                int buttons = readInt(scanner, "Кількість кнопок (10-60): ");
                boolean radio = readYesNo(scanner, "Є FM-радіо (так/ні): ");
                return new KeypadPhone(brand, model, price, memory, color, year, buttons, radio);
            }
            case 4: {
                double inches = readDouble(scanner, "Діагональ, дюймів (7-15): ");
                boolean stylus = readYesNo(scanner, "Підтримка стилуса (так/ні): ");
                return new Tablet(brand, model, price, memory, color, year, inches, stylus);
            }
            case 5: {
                String os = readNonEmpty(scanner, "Операційна система: ");
                int cameras = readInt(scanner, "Кількість камер (1-10): ");
                int hz = readInt(scanner, "Частота екрана, Гц (60-240): ");
                boolean cooler = readYesNo(scanner, "Є активне охолодження (так/ні): ");
                return new GamingPhone(brand, model, price, memory, color, year,
                        os, cameras, hz, cooler);
            }
            default:
                return new Phone(brand, model, price, memory, color, year);
        }
    }

    /**
     * Зчитує відповідь так/ні.
     *
     * @param scanner джерело введення
     * @param message підказка
     * @return true для "так", false для "ні"
     */
    private static boolean readYesNo(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            String s = scanner.nextLine().trim().toLowerCase();
            if (s.equals("так") || s.equals("т") || s.equals("yes") || s.equals("y")) {
                return true;
            }
            if (s.equals("ні") || s.equals("н") || s.equals("no") || s.equals("n")) {
                return false;
            }
            System.out.println("Помилка: введіть \"так\" або \"ні\".");
        }
    }

    /**
     * Зчитує колір, пропонуючи значення перерахування Color.
     *
     * @param scanner джерело введення
     * @return обраний колір
     */
    private static Color readColor(Scanner scanner) {
        Color[] colors = Color.values();
        System.out.println("Оберіть колір:");
        for (int i = 0; i < colors.length; i++) {
            System.out.println((i + 1) + ". " + colors[i]);
        }
        while (true) {
            int number = readInt(scanner, "Номер кольору: ");
            if (number >= 1 && number <= colors.length) {
                return colors[number - 1];
            }
            System.out.println("Помилка: оберіть номер від 1 до " + colors.length + ".");
        }
    }

    /**
     * Зчитує непорожній рядок.
     *
     * @param scanner джерело введення
     * @param message підказка
     * @return непорожній рядок
     */
    private static String readNonEmpty(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            String s = scanner.nextLine().trim();
            if (!s.isEmpty()) {
                return s;
            }
            System.out.println("Помилка: поле не може бути порожнім.");
        }
    }

    /**
     * Зчитує ціле число, повторюючи запит при нечисловому введенні.
     *
     * @param scanner джерело введення
     * @param message підказка
     * @return ціле число
     */
    private static int readInt(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Помилка: введіть ціле число.");
            }
        }
    }

    /**
     * Зчитує дійсне число (кома або крапка), повторюючи запит при помилці.
     *
     * @param scanner джерело введення
     * @param message підказка
     * @return дійсне число
     */
    private static double readDouble(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            try {
                return Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Помилка: введіть число (наприклад, 499.99).");
            }
        }
    }
}
