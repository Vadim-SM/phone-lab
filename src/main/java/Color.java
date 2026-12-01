/**
 * Перерахування допустимих кольорів телефону.
 */
public enum Color {
    BLACK("Чорний"),
    WHITE("Білий"),
    BLUE("Синій"),
    RED("Червоний"),
    GREEN("Зелений"),
    GRAY("Сірий");

    private final String title;

    /**
     * Створює значення перерахування.
     *
     * @param title назва кольору для виводу
     */
    Color(String title) {
        this.title = title;
    }

    /**
     * Повертає назву кольору для виводу.
     *
     * @return назва кольору
     */
    public String getTitle() {
        return title;
    }

    /**
     * Повертає назву кольору як текстове представлення.
     *
     * @return назва кольору
     */
    @Override
    public String toString() {
        return title;
    }
}