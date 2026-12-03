import java.util.ArrayList;
import java.util.Scanner;

/**
 * Драйвер програми: консольне меню для роботи зі списком телефонів.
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
                    printAll(phones);
                    break;
                case 3:
                    copyPhone(scanner, phones);
                    break;
                case 4:
                    running = false;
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
        System.out.println(" Практична робота №7");
        System.out.println(" Телефони (варіант 3)");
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
        System.out.println("4. Завершити роботу");
    }

    /**
     * Зчитує дані, створює телефон і додає його до списку.
     *
     * @param scanner джерело введення
     * @param phones  список телефонів
     */
    private static void createPhone(Scanner scanner, ArrayList<Phone> phones) {
        System.out.println("\nВведіть дані нового телефону:");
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
     * Виводить усі телефони зі списку.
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
            System.out.println((i + 1) + ". " + phones.get(i));
        }
    }

    /**
     * Копіює телефон за номером за допомогою конструктора копіювання.
     *
     * @param scanner джерело введення
     * @param phones  список телефонів
     */
    private static void copyPhone(Scanner scanner, ArrayList<Phone> phones) {
        if (phones.isEmpty()) {
            System.out.println("Список порожній, копіювати нічого.");
            return;
        }
        int number = readInt(scanner, "Номер телефону для копіювання (1-" + phones.size() + "): ");
        if (number < 1 || number > phones.size()) {
            System.out.println("Помилка: невірний номер.");
            return;
        }
        Phone copy = new Phone(phones.get(number - 1));
        phones.add(copy);
        System.out.println("Копію додано: " + copy);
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