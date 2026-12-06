import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Properties;

/**
 * Робота з базою даних PostgreSQL через JDBC.
 * Усі об'єкти ієрархії Phone зберігаються в одній таблиці phones,
 * тип об'єкта записується в поле type.
 */
public class DatabaseManager {
    private static final String INSERT_SQL =
            "INSERT INTO phones (type, brand, model, price, memory_gb, color, year, quantity, "
                    + "os, cameras, buttons, has_radio, screen_inches, has_stylus, "
                    + "refresh_rate_hz, has_cooler) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    private final String url;
    private final String user;
    private final String password;

    /**
     * Створює менеджер БД із параметрами з конфігураційного файлу.
     *
     * @param configPath шлях до файлу з db.url, db.user, db.password
     * @throws IOException              якщо файл не прочитано
     * @throws IllegalArgumentException якщо в файлі бракує параметрів
     */
    public DatabaseManager(String configPath) throws IOException {
        Properties props = new Properties();
        try (FileInputStream in = new FileInputStream(configPath)) {
            props.load(in);
        }
        this.url = props.getProperty("db.url");
        this.user = props.getProperty("db.user");
        this.password = props.getProperty("db.password");
        if (url == null || user == null || password == null) {
            throw new IllegalArgumentException(
                    "У файлі потрібні параметри db.url, db.user, db.password");
        }
    }

    /**
     * Перевіряє підключення до БД.
     *
     * @return true, якщо підключення успішне
     */
    public boolean testConnection() {
        try (Connection connection = DriverManager.getConnection(url, user, password)) {
            return connection.isValid(3);
        } catch (SQLException e) {
            System.out.println("Помилка підключення до БД: " + e.getMessage());
            return false;
        }
    }

    /**
     * Зберігає телефон у таблицю phones через PreparedStatement.
     *
     * @param phone    телефон
     * @param quantity кількість
     * @return true, якщо запис додано
     */
    public boolean insertPhone(Phone phone, int quantity) {
        try (Connection connection = DriverManager.getConnection(url, user, password);
             PreparedStatement ps = connection.prepareStatement(INSERT_SQL)) {

            ps.setString(1, phone.getClass().getSimpleName());
            ps.setString(2, phone.getBrand());
            ps.setString(3, phone.getModel());
            ps.setBigDecimal(4, java.math.BigDecimal.valueOf(phone.getPrice()));
            ps.setInt(5, phone.getMemoryGb());
            ps.setString(6, phone.getColor().name());
            ps.setInt(7, phone.getYear());
            ps.setInt(8, quantity);

            ps.setNull(9, Types.VARCHAR);
            ps.setNull(10, Types.INTEGER);
            ps.setNull(11, Types.INTEGER);
            ps.setNull(12, Types.BOOLEAN);
            ps.setNull(13, Types.NUMERIC);
            ps.setNull(14, Types.BOOLEAN);
            ps.setNull(15, Types.INTEGER);
            ps.setNull(16, Types.BOOLEAN);

            if (phone instanceof SmartPhone) {
                SmartPhone s = (SmartPhone) phone;
                ps.setString(9, s.getOs());
                ps.setInt(10, s.getCameras());
            }
            if (phone instanceof GamingPhone) {
                GamingPhone g = (GamingPhone) phone;
                ps.setInt(15, g.getRefreshRateHz());
                ps.setBoolean(16, g.isHasCooler());
            }
            if (phone instanceof KeypadPhone) {
                KeypadPhone k = (KeypadPhone) phone;
                ps.setInt(11, k.getButtons());
                ps.setBoolean(12, k.isHasRadio());
            }
            if (phone instanceof Tablet) {
                Tablet t = (Tablet) phone;
                ps.setBigDecimal(13, java.math.BigDecimal.valueOf(t.getScreenInches()));
                ps.setBoolean(14, t.isHasStylus());
            }

            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Помилка запису в БД: " + e.getMessage());
            return false;
        }
    }
}