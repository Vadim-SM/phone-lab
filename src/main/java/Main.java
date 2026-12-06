import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Драйвер програми: консольне меню для роботи з магазином телефонів.
 * Товари зчитуються з input.txt на старті й записуються туди при завершенні.
 * Нові товари додатково зберігаються в базі даних (JDBC).
 */
public class Main {
    private static final String FILE_NAME = "input.txt";

    /**
     * Точка входу в програму.
     *
     * @param args args[0] - шлях до конфігураційного файлу БД
     */
    public static void main(String[] args) {
        printHeader();
        Scanner scanner = new Scanner(System.in);
        DatabaseManager db = connectToDatabase(args);
        Store store = new Store("Phone Shop");
        PhoneFileStorage.load(store, FILE_NAME);
        System.out.println("Завантажено позицій: " + store.size());

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt(scanner, "Ваш вибір: ");

            switch (choice) {
                case 1:
                    searchMenu(scanner, store);
                    break;
                case 2:
                    createObject(scanner, store, db);
                    break;
                case 3:
                    System.out.println("\n" + store);
                    break;
                case 4:
                    running = false;
                    PhoneFileStorage.save(store, FILE_NAME);
                    System.out.println("Роботу завершено.");
                    break;
                default:
                    System.out.println("Помилка: оберіть пункт від 1 до 4.");
            }
        }

        scanner.close();
    }

    /**
     * Створює менеджер БД за шляхом з аргументів. Якщо аргумент не передано
     * або підключення неможливе, повертає null (програма працює без БД).
     *
     * @param args аргументи командного рядка
     * @return менеджер БД або null
     */
    private static DatabaseManager connectToDatabase(String[] args) {
        if (args.length < 1) {
            System.out.println("Шлях до конфігурації БД не передано: працюємо без БД.");
            return null;
        }
        try {
            DatabaseManager db = new DatabaseManager(args[0]);
            if (db.testConnection()) {
                System.out.println("Підключення до БД успішне.");
                return db;
            }
            System.out.println("Працюємо без БД.");
        } catch (IOException e) {
            System.out.println("Конфігурацію не прочитано: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка конфігурації: " + e.getMessage());
        }
        return null;
    }

    /**
     * Виводить інформаційну шапку програми.
     */
    private static void printHeader() {
        System.out.println("==============================");
        System.out.println(" Практична робота №12");
        System.out.println(" Магазин телефонів (варіант 3)");
        System.out.println("==============================");
    }

    /**
     * Виводить головне меню.
     */
    private static void printMenu() {
        System.out.println("\n=== МЕНЮ ===");
        System.out.println("1. Пошук товару");
        System.out.println("2. Додати товар");
        System.out.println("3. Вивести всі товари");
        System.out.println("4. Завершити роботу (зі збереженням)");
    }

    /**
     * Підменю пошуку. Пункт 0 повертає в головне меню.
     *
     * @param scanner джерело введення
     * @param store   магазин
     */
    private static void searchMenu(Scanner scanner, Store store) {
        System.out.println("\n--- Пошук товару ---");
        System.out.println("1. За брендом");
        System.out.println("2. За діапазоном ціни");
        System.out.println("3. За мінімальним обсягом пам'яті");
        System.out.println("0. Назад у головне меню");

        int criterion = readInt(scanner, "Оберіть критерій: ");
        ArrayList<Integer> found;

        switch (criterion) {
            case 0:
                System.out.println("Повернення в головне меню.");
                return;
            case 1:
                found = store.findByBrand(readNonEmpty(scanner, "Бренд: "));
                break;
            case 2:
                found = searchByPrice(scanner, store);
                break;
            case 3:
                found = store.findByMinMemory(readInt(scanner, "Мінімальна пам'ять (ГБ): "));
                break;
            default:
                System.out.println("Помилка: оберіть пункт від 0 до 3.");
                return;
        }
        printSearchResult(store, found);
    }

    /**
     * Зчитує діапазон ціни й виконує пошук.
     *
     * @param scanner джерело введення
     * @param store   магазин
     * @return індекси знайдених позицій
     */
    private static ArrayList<Integer> searchByPrice(Scanner scanner, Store store) {
        double min = readDouble(scanner, "Ціна від: ");
        double max = readDouble(scanner, "Ціна до: ");
        if (min > max) {
            double tmp = min;
            min = max;
            max = tmp;
        }
        return store.findByPriceRange(min, max);
    }

    /**
     * Виводить результат пошуку або повідомлення про відсутність збігів.
     *
     * @param store магазин
     * @param found індекси знайдених позицій
     */
    private static void printSearchResult(Store store, ArrayList<Integer> found) {
        if (found.isEmpty()) {
            System.out.println("Жоден товар не відповідає умовам пошуку.");
            return;
        }
        System.out.println("\n=== Знайдено позицій: " + found.size() + " ===");
        for (int i = 0; i < found.size(); i++) {
            System.out.println((i + 1) + ". " + store.describe(found.get(i)));
        }
    }

    /**
     * Дає обрати тип товару, вводить дані, додає в магазин через addNewPhone
     * і зберігає запис у БД (якщо підключення є). Пункт 0 повертає в меню.
     *
     * @param scanner джерело введення
     * @param store   магазин
     * @param db      менеджер БД або null
     */
    private static void createObject(Scanner scanner, Store store, DatabaseManager db) {
        System.out.println("\n--- Тип товару ---");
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
            int quantity = readInt(scanner, "Кількість: ");
            store.addNewPhone(phone, quantity);
            System.out.println("Товар додано.");
            if (db != null && db.insertPhone(phone, quantity)) {
                System.out.println("Запис збережено в БД.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
            System.out.println("Товар не додано.");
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
