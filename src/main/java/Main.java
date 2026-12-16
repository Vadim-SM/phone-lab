import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

/**
 * Драйвер програми: консольне меню для роботи з магазином телефонів.
 * Товари зчитуються з input.txt на старті й записуються туди при завершенні.
 * Зміни колекції виконуються лише через методи класу Store.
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
        Store store = new Store("Phone Shop");
        PhoneFileStorage.load(store, FILE_NAME);
        System.out.println("Завантажено позицій: " + store.size());

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt(scanner, "Ваш вибір: ");

            switch (choice) {
                case 1:
                    createObject(scanner, store);
                    break;
                case 2:
                    System.out.println("\n" + store);
                    break;
                case 3:
                    modifyItem(scanner, store);
                    break;
                case 4:
                    deleteItem(scanner, store);
                    break;
                case 5:
                    searchMenu(scanner, store);
                    break;
                case 6:
                    sortMenu(scanner, store);
                    break;
                case 7:
                    running = false;
                    PhoneFileStorage.save(store, FILE_NAME);
                    System.out.println("Роботу завершено.");
                    break;
                default:
                    System.out.println("Помилка: оберіть пункт від 1 до 7.");
            }
        }

        scanner.close();
    }

    /**
     * Виводить інформаційну шапку програми.
     */
    private static void printHeader() {
        System.out.println("==============================");
        System.out.println(" Лабораторна робота №17");
        System.out.println(" Магазин телефонів (варіант 3)");
        System.out.println("==============================");
    }

    /**
     * Виводить головне меню.
     */
    private static void printMenu() {
        System.out.println("\n=== МЕНЮ ===");
        System.out.println("1. Додати товар");
        System.out.println("2. Вивести всі товари");
        System.out.println("3. Модифікувати товар");
        System.out.println("4. Видалити товар");
        System.out.println("5. Пошук товару");
        System.out.println("6. Вивести відсортовану інформацію про всі товари");
        System.out.println("7. Завершити роботу (зі збереженням)");
    }

    /**
     * Модифікує товар: обирає позицію й атрибут, вводить нове значення
     * та виконує store.update(...) або зміну кількості.
     *
     * @param scanner джерело введення
     * @param store   магазин
     */
    private static void modifyItem(Scanner scanner, Store store) {
        if (store.size() == 0) {
            System.out.println("Список порожній.");
            return;
        }
        System.out.println("\n" + store);
        int number = readInt(scanner, "Номер товару для модифікації (0 - назад): ");
        if (number == 0) {
            System.out.println("Повернення в головне меню.");
            return;
        }
        if (number < 1 || number > store.size()) {
            System.out.println("Помилка: такого товару немає.");
            return;
        }
        int index = number - 1;
        Phone existing = store.getPhone(index);

        System.out.println("\nЩо змінити?");
        System.out.println("1. Бренд");
        System.out.println("2. Модель");
        System.out.println("3. Ціна");
        System.out.println("4. Пам'ять");
        System.out.println("5. Рік випуску");
        System.out.println("6. Кількість");
        System.out.println("0. Назад у головне меню");
        int attribute = readInt(scanner, "Оберіть атрибут: ");

        String brand = existing.getBrand();
        String model = existing.getModel();
        double price = existing.getPrice();
        int memory = existing.getMemoryGb();
        int year = existing.getYear();

        switch (attribute) {
            case 0:
                System.out.println("Повернення в головне меню.");
                return;
            case 1:
                brand = readNonEmpty(scanner, "Новий бренд: ");
                break;
            case 2:
                model = readNonEmpty(scanner, "Нова модель: ");
                break;
            case 3:
                price = readDouble(scanner, "Нова ціна: ");
                break;
            case 4:
                memory = readInt(scanner, "Нова пам'ять (ГБ): ");
                break;
            case 5:
                year = readInt(scanner, "Новий рік (2000-2030): ");
                break;
            case 6:
                changeQuantity(scanner, store, index);
                return;
            default:
                System.out.println("Помилка: оберіть пункт від 0 до 6.");
                return;
        }

        try {
            Phone updated = rebuild(existing, brand, model, price, memory, year);
            if (store.update(existing, updated)) {
                System.out.println("Товар модифіковано.");
            } else {
                System.out.println("Товар не знайдено.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
            System.out.println("Товар не змінено.");
        }
    }

    /**
     * Змінює кількість товару за індексом.
     *
     * @param scanner джерело введення
     * @param store   магазин
     * @param index   індекс позиції
     */
    private static void changeQuantity(Scanner scanner, Store store, int index) {
        int quantity = readInt(scanner, "Нова кількість: ");
        try {
            store.setQuantity(index, quantity);
            System.out.println("Кількість змінено.");
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    /**
     * Створює новий об'єкт того самого типу, що й existing, з новими
     * спільними полями (колір і поля підкласу беруться з existing).
     *
     * @param existing наявний товар
     * @param brand    бренд
     * @param model    модель
     * @param price    ціна
     * @param memory   пам'ять
     * @param year     рік
     * @return новий об'єкт
     * @throws IllegalArgumentException якщо дані некоректні
     */
    private static Phone rebuild(Phone existing, String brand, String model,
                                 double price, int memory, int year) {
        Color color = existing.getColor();
        if (existing instanceof GamingPhone) {
            GamingPhone g = (GamingPhone) existing;
            return new GamingPhone(brand, model, price, memory, color, year,
                    g.getOs(), g.getCameras(), g.getRefreshRateHz(), g.isHasCooler());
        }
        if (existing instanceof SmartPhone) {
            SmartPhone s = (SmartPhone) existing;
            return new SmartPhone(brand, model, price, memory, color, year,
                    s.getOs(), s.getCameras());
        }
        if (existing instanceof KeypadPhone) {
            KeypadPhone k = (KeypadPhone) existing;
            return new KeypadPhone(brand, model, price, memory, color, year,
                    k.getButtons(), k.isHasRadio());
        }
        Tablet t = (Tablet) existing;
        return new Tablet(brand, model, price, memory, color, year,
                t.getScreenInches(), t.isHasStylus());
    }

    /**
     * Видаляє товар за номером після підтвердження через store.delete(...).
     *
     * @param scanner джерело введення
     * @param store   магазин
     */
    private static void deleteItem(Scanner scanner, Store store) {
        if (store.size() == 0) {
            System.out.println("Список порожній.");
            return;
        }
        System.out.println("\n" + store);
        int number = readInt(scanner, "Номер товару для видалення (0 - назад): ");
        if (number == 0) {
            System.out.println("Повернення в головне меню.");
            return;
        }
        if (number < 1 || number > store.size()) {
            System.out.println("Помилка: такого товару немає.");
            return;
        }
        Phone existing = store.getPhone(number - 1);
        if (!readYesNo(scanner, "Видалити \"" + existing.getBrand() + " "
                + existing.getModel() + "\"? (так/ні): ")) {
            System.out.println("Видалення скасовано.");
            return;
        }
        if (store.delete(existing)) {
            System.out.println("Товар видалено.");
        } else {
            System.out.println("Товар не знайдено.");
        }
    }
    
    /**
     * Підменю вибору критерію сортування. Пункт 0 повертає в головне меню.
     *
     * @param scanner джерело введення
     * @param store   магазин
     */
    private static void sortMenu(Scanner scanner, Store store) {
        if (store.size() == 0) {
            System.out.println("Список порожній.");
            return;
        }
        System.out.println("\nОберіть критерій сортування:");
        System.out.println("1. За ціною (за зростанням)");
        System.out.println("2. За обсягом пам'яті (за спаданням)");
        System.out.println("3. За роком випуску (від новіших)");
        System.out.println("0. Повернутися в головне меню");

        int criterion = readInt(scanner, "Ваш вибір: ");
        Comparator<Phone> cmp;

        switch (criterion) {
            case 0:
                System.out.println("Повернення в головне меню.");
                return;
            case 1:
                cmp = (o1, o2) -> {
                    int result = Double.compare(o1.getPrice(), o2.getPrice());
                    return result != 0 ? result : o1.compareTo(o2);
                };
                break;
            case 2:
                cmp = (o1, o2) -> {
                    int result = Integer.compare(o2.getMemoryGb(), o1.getMemoryGb());
                    return result != 0 ? result : o1.compareTo(o2);
                };
                break;
            case 3:
                cmp = (o1, o2) -> {
                    int result = Integer.compare(o2.getYear(), o1.getYear());
                    return result != 0 ? result : Double.compare(o1.getPrice(), o2.getPrice());
                };
                break;
            default:
                System.out.println("Помилка: оберіть пункт від 0 до 3.");
                return;
        }

        ArrayList<Phone> sorted = new ArrayList<>();
        for (int i = 0; i < store.size(); i++) {
            sorted.add(store.getPhone(i));
        }
        Collections.sort(sorted, cmp);
        System.out.println("\n=== Відсортований список ===");
        for (int i = 0; i < sorted.size(); i++) {
            System.out.println((i + 1) + ". " + sorted.get(i));
        }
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
     * Дає обрати тип товару, вводить дані й додає в магазин через addNewPhone.
     * Пункт 0 повертає в головне меню.
     *
     * @param scanner джерело введення
     * @param store   магазин
     */
    private static void createObject(Scanner scanner, Store store) {
        System.out.println("\n--- Тип товару ---");
        System.out.println("1. SmartPhone");
        System.out.println("2. KeypadPhone");
        System.out.println("3. Tablet");
        System.out.println("4. GamingPhone");
        System.out.println("0. Назад у головне меню");

        int type = readInt(scanner, "Оберіть тип: ");
        if (type == 0) {
            System.out.println("Повернення в головне меню.");
            return;
        }
        if (type < 1 || type > 4) {
            System.out.println("Помилка: оберіть пункт від 0 до 4.");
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
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
            System.out.println("Товар не додано.");
        }
    }

    /**
     * Зчитує додаткові поля обраного типу й створює об'єкт.
     *
     * @param scanner джерело введення
     * @param type    номер типу (1-4)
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
                int buttons = readInt(scanner, "Кількість кнопок (10-60): ");
                boolean radio = readYesNo(scanner, "Є FM-радіо (так/ні): ");
                return new KeypadPhone(brand, model, price, memory, color, year, buttons, radio);
            }
            case 3: {
                double inches = readDouble(scanner, "Діагональ, дюймів (7-15): ");
                boolean stylus = readYesNo(scanner, "Підтримка стилуса (так/ні): ");
                return new Tablet(brand, model, price, memory, color, year, inches, stylus);
            }
            case 4: {
                String os = readNonEmpty(scanner, "Операційна система: ");
                int cameras = readInt(scanner, "Кількість камер (1-10): ");
                int hz = readInt(scanner, "Частота екрана, Гц (60-240): ");
                boolean cooler = readYesNo(scanner, "Є активне охолодження (так/ні): ");
                return new GamingPhone(brand, model, price, memory, color, year,
                        os, cameras, hz, cooler);
            }
            default: {
                String os = readNonEmpty(scanner, "Операційна система: ");
                int cameras = readInt(scanner, "Кількість камер (1-10): ");
                return new SmartPhone(brand, model, price, memory, color, year, os, cameras);
            }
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
