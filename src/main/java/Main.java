import java.util.ArrayList;
import java.util.Scanner;

/**
 * Драйвер програми: консольне меню для роботи зі списком телефонів.
 * Усі об'єкти (Phone, SmartPhone, KeypadPhone) зберігаються в одному
 * списку з базовим типом Phone.
 */
public class Main {

    /**
     * Точка входу в програму.
     *
     * @param args аргументи командного рядка (не використовуються)
     */
    public static void main(String[] args) {
        printHeader();
        Scanner scanner = new Scanner(System.in);
        ArrayList<Phone> phones = new ArrayList<>();

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt(scanner, "Ваш вибір: ");

            switch (choice) {
                case 1:
                    createPhone(scanner, phones);
                    break;
                case 2:
                    createSmartPhone(scanner, phones);
                    break;
                case 3:
                    createKeypadPhone(scanner, phones);
                    break;
                case 4:
                    printAll(phones);
                    break;
                case 5:
                    running = false;
                    System.out.println("Роботу завершено.");
                    break;
                default:
                    System.out.println("Помилка: оберіть пункт від 1 до 5.");
            }
        }

        scanner.close();
    }

    /**
     * Виводить інформаційну шапку програми.
     */
    private static void printHeader() {
        System.out.println("==============================");
        System.out.println(" Практична робота №7");
        System.out.println(" Телефони (варіант 3)");
        System.out.println("==============================");
    }

    /**
     * Виводить меню.
     */
    private static void printMenu() {
        System.out.println("\n=== МЕНЮ ===");
        System.out.println("1. Створити телефон (Phone)");
        System.out.println("2. Створити смартфон (SmartPhone)");
        System.out.println("3. Створити кнопковий телефон (KeypadPhone)");
        System.out.println("4. Вивести всі телефони");
        System.out.println("5. Завершити роботу");
    }

    /**
     * Створює звичайний телефон і додає його до списку.
     *
     * @param scanner джерело введення
     * @param phones  список телефонів
     */
    private static void createPhone(Scanner scanner, ArrayList<Phone> phones) {
        System.out.println("\nВведіть дані телефону:");
        String brand = readNonEmpty(scanner, "Бренд: ");
        String model = readNonEmpty(scanner, "Модель: ");
        double price = readDouble(scanner, "Ціна: ");
        int memory = readInt(scanner, "Пам'ять (ГБ): ");
        Color color = readColor(scanner);
        int year = readInt(scanner, "Рік випуску (2000-2030): ");

        try {
            phones.add(new Phone(brand, model, price, memory, color, year));
            System.out.println("Телефон додано.");
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
            System.out.println("Телефон не створено.");
        }
    }

    /**
     * Створює смартфон і додає його до списку (як об'єкт типу Phone).
     *
     * @param scanner джерело введення
     * @param phones  список телефонів
     */
    private static void createSmartPhone(Scanner scanner, ArrayList<Phone> phones) {
        System.out.println("\nВведіть дані смартфона:");
        String brand = readNonEmpty(scanner, "Бренд: ");
        String model = readNonEmpty(scanner, "Модель: ");
        double price = readDouble(scanner, "Ціна: ");
        int memory = readInt(scanner, "Пам'ять (ГБ): ");
        Color color = readColor(scanner);
        int year = readInt(scanner, "Рік випуску (2000-2030): ");
        String os = readNonEmpty(scanner, "Операційна система: ");
        int cameras = readInt(scanner, "Кількість камер (1-10): ");

        try {
            phones.add(new SmartPhone(brand, model, price, memory, color, year, os, cameras));
            System.out.println("Смартфон додано.");
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
            System.out.println("Смартфон не створено.");
        }
    }

    /**
     * Створює кнопковий телефон і додає його до списку (як об'єкт типу Phone).
     *
     * @param scanner джерело введення
     * @param phones  список телефонів
     */
    private static void createKeypadPhone(Scanner scanner, ArrayList<Phone> phones) {
        System.out.println("\nВведіть дані кнопкового телефона:");
        String brand = readNonEmpty(scanner, "Бренд: ");
        String model = readNonEmpty(scanner, "Модель: ");
        double price = readDouble(scanner, "Ціна: ");
        int memory = readInt(scanner, "Пам'ять (ГБ): ");
        Color color = readColor(scanner);
        int year = readInt(scanner, "Рік випуску (2000-2030): ");
        int buttons = readInt(scanner, "Кількість кнопок (10-60): ");
        boolean hasRadio = readYesNo(scanner, "Є FM-радіо (так/ні): ");

        try {
            phones.add(new KeypadPhone(brand, model, price, memory, color, year, buttons, hasRadio));
            System.out.println("Кнопковий телефон додано.");
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
            System.out.println("Кнопковий телефон не створено.");
        }
    }
    
    /**
     * Виводить усі телефони зі списку через посилання на базовий тип.
     * Для кожного елемента викликається toString() його реального класу
     * (поліморфізм).
     *
     * @param phones список телефонів
     */
    private static void printAll(ArrayList<Phone> phones) {
        if (phones.isEmpty()) {
            System.out.println("Список порожній.");
            return;
        }
        System.out.println("\n=== Список телефонів ===");
        for (int i = 0; i < phones.size(); i++) {
            Phone phone = phones.get(i);
            System.out.println((i + 1) + ". " + phone);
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