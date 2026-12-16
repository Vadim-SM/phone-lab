import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

/**
 * Драйвер програми: консольне меню для роботи з магазином телефонів.
 * Товари зчитуються з input.txt на старті й записуються туди при завершенні.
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
                    searchMenu(scanner, store);
                    break;
                case 2:
                    createObject(scanner, store);
                    break;
                case 3:
                    System.out.println("\n" + store);
                    break;
                case 4:
                    sortMenu(scanner, store);
                    break;
                case 5:
                    deleteItem(scanner, store);
                    break;
                case 6:
                    editItem(scanner, store);
                    break;
                case 7:
                    searchByUuid(scanner, store);
                    break;
                case 8:
                    running = false;
                    PhoneFileStorage.save(store, FILE_NAME);
                    System.out.println("Роботу завершено.");
                    break;
                default:
                    System.out.println("Помилка: оберіть пункт від 1 до 8.");
            }
        }

        scanner.close();
    }

    /**
     * Виводить інформаційну шапку програми.
     */
    private static void printHeader() {
        System.out.println("==============================");
        System.out.println(" Лабораторна робота №16");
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
        System.out.println("4. Вивести відсортовану інформацію про всі товари");
        System.out.println("5. Видалити товар");
        System.out.println("6. Редагувати товар (ціна, кількість)");
        System.out.println("7. Знайти товар за UUID");
        System.out.println("8. Завершити роботу (зі збереженням)");
    }

    /**
     * Шукає товар за UUID. Некоректний формат обробляється повідомленням.
     *
     * @param scanner джерело введення
     * @param store   магазин
     */
    private static void searchByUuid(Scanner scanner, Store store) {
        String text = readNonEmpty(scanner, "Введіть UUID: ");
        try {
            int index = store.findByUuid(text);
            if (index < 0) {
                System.out.println("Не знайдено.");
                return;
            }
            System.out.println("\nЗнайдено:");
            System.out.println(store.describe(index));
            System.out.println("UUID: " + store.getPhone(index).getUuid());
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: некоректний формат UUID.");
        }
    }

    /**
     * Видаляє позицію за номером.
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
        int number = readInt(scanner, "Номер позиції для видалення (0 - назад): ");
        if (number == 0) {
            System.out.println("Повернення в головне меню.");
            return;
        }
        try {
            store.removePosition(number - 1);
            System.out.println("Позицію видалено.");
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    /**
     * Редагує ціну та кількість позиції за номером.
     *
     * @param scanner джерело введення
     * @param store   магазин
     */
    private static void editItem(Scanner scanner, Store store) {
        if (store.size() == 0) {
            System.out.println("Список порожній.");
            return;
        }
        System.out.println("\n" + store);
        int number = readInt(scanner, "Номер позиції для редагування (0 - назад): ");
        if (number == 0) {
            System.out.println("Повернення в головне меню.");
            return;
        }
        try {
            Phone phone = store.getPhone(number - 1);
            double price = readDouble(scanner, "Нова ціна: ");
            int quantity = readInt(scanner, "Нова кількість: ");
            phone.setPrice(price);
            store.setQuantity(number - 1, quantity);
            System.out.println("Позицію оновлено.");
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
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
        printList(sorted);
    }

    /**
     * Виводить список телефонів.
     *
     * @param phones список телефонів
     */
    private static void printList(ArrayList<Phone> phones) {
        System.out.println("\n=== Відсортований список ===");
        for (int i = 0; i < phones.size(); i++) {
            System.out.println((i + 1) + ". " + phones.get(i));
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
            System.out.println("Товар додано. UUID: " + phone.getUuid());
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
