import java.util.Scanner;

/**
 * Драйвер програми: консольне меню для роботи з магазином телефонів.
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
        PhoneStore store = new PhoneStore("Phone Shop");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt(scanner, "Ваш вибір: ");

            switch (choice) {
                case 1:
                    createPhone(scanner, store);
                    break;
                case 2:
                    System.out.println("\n" + store);
                    break;
                case 3:
                    copyPhone(scanner, store);
                    break;
                case 4:
                    System.out.println("Створено об'єктів Phone: " + Phone.getCount());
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
        System.out.println(" Практична робота №6");
        System.out.println(" Магазин телефонів (варіант 3)");
        System.out.println("==============================");
    }

    /**
     * Виводить меню.
     */
    private static void printMenu() {
        System.out.println("\n=== МЕНЮ ===");
        System.out.println("1. Створити новий телефон");
        System.out.println("2. Вивести всі телефони");
        System.out.println("3. Копіювати телефон");
        System.out.println("4. Показати лічильник створених об'єктів");
        System.out.println("5. Завершити роботу");
    }

    /**
     * Зчитує дані, створює телефон і додає його до магазину.
     *
     * @param scanner джерело введення
     * @param store   магазин
     */
    private static void createPhone(Scanner scanner, PhoneStore store) {
        System.out.println("\nВведіть дані нового телефону:");
        String brand = readNonEmpty(scanner, "Бренд: ");
        String model = readNonEmpty(scanner, "Модель: ");
        double price = readDouble(scanner, "Ціна: ");
        int memory = readInt(scanner, "Пам'ять (ГБ): ");
        Color color = readColor(scanner);
        int year = readInt(scanner, "Рік випуску (2000-2030): ");

        try {
            store.addPhone(new Phone(brand, model, price, memory, color, year));
            System.out.println("Телефон додано.");
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
            System.out.println("Телефон не створено.");
        }
    }

    /**
     * Копіює телефон за номером за допомогою конструктора копіювання.
     *
     * @param scanner джерело введення
     * @param store   магазин
     */
    private static void copyPhone(Scanner scanner, PhoneStore store) {
        if (store.size() == 0) {
            System.out.println("Список порожній, копіювати нічого.");
            return;
        }
        int number = readInt(scanner, "Номер телефону для копіювання (1-" + store.size() + "): ");
        try {
            Phone copy = new Phone(store.getPhone(number - 1));
            store.addPhone(copy);
            System.out.println("Копію додано: " + copy);
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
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