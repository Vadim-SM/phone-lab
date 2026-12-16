import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * JavaFX GUI: додавання товарів, короткий список з UUID
 * та пошук за UUID з повною інформацією.
 */
public class MainApp extends Application {
    private final Store store = new Store("Phone Shop");
    private final ObservableList<String> shortList = FXCollections.observableArrayList();

    /**
     * Будує інтерфейс і показує вікно.
     *
     * @param stage головне вікно
     */
    @Override
    public void start(Stage stage) {
        ComboBox<String> typeBox = new ComboBox<>();
        typeBox.getItems().addAll("SmartPhone", "KeypadPhone", "Tablet", "GamingPhone");
        typeBox.setValue("SmartPhone");

        TextField brandField = new TextField();
        brandField.setPromptText("Бренд");
        TextField modelField = new TextField();
        modelField.setPromptText("Модель");
        TextField priceField = new TextField();
        priceField.setPromptText("Ціна");
        TextField memoryField = new TextField();
        memoryField.setPromptText("Пам'ять, ГБ");
        TextField yearField = new TextField();
        yearField.setPromptText("Рік");
        TextField qtyField = new TextField();
        qtyField.setPromptText("Кількість");

        Label message = new Label();
        Button addButton = new Button("Додати");
        addButton.setOnAction(e -> {
            try {
                Phone phone = createPhone(typeBox.getValue(), brandField.getText(),
                        modelField.getText(),
                        Double.parseDouble(priceField.getText().trim().replace(',', '.')),
                        Integer.parseInt(memoryField.getText().trim()),
                        Integer.parseInt(yearField.getText().trim()));
                store.addNewPhone(phone, Integer.parseInt(qtyField.getText().trim()));
                refreshList();
                message.setText("Додано. UUID: " + phone.getUuid());
            } catch (NumberFormatException ex) {
                message.setText("Помилка: введіть числа в числових полях.");
            } catch (IllegalArgumentException ex) {
                message.setText("Помилка: " + ex.getMessage());
            }
        });

        ListView<String> listView = new ListView<>(shortList);
        listView.setPrefHeight(180);

        TextField uuidField = new TextField();
        uuidField.setPromptText("UUID для пошуку");
        uuidField.setPrefWidth(380);
        TextArea result = new TextArea();
        result.setEditable(false);
        result.setPrefRowCount(4);
        result.setWrapText(true);
        Button findButton = new Button("Знайти");
        findButton.setOnAction(e -> {
            try {
                int index = store.findByUuid(uuidField.getText());
                if (index < 0) {
                    result.setText("Не знайдено.");
                } else {
                    result.setText(store.describe(index) + "\nUUID: "
                            + store.getPhone(index).getUuid());
                }
            } catch (IllegalArgumentException ex) {
                result.setText("Помилка: некоректний формат UUID.");
            }
        });

        HBox row1 = new HBox(8, typeBox, brandField, modelField);
        HBox row2 = new HBox(8, priceField, memoryField, yearField, qtyField, addButton);
        HBox searchRow = new HBox(8, uuidField, findButton);

        VBox root = new VBox(10,
                new Label("Додати товар (SmartPhone/GamingPhone: ОС Android, 3 камери; "
                        + "Keypad: 20 кнопок; Tablet: 11 дюймів за замовчуванням)"),
                row1, row2, message,
                new Label("Колекція (коротко):"), listView,
                new Label("Пошук за UUID:"), searchRow, result);
        root.setPadding(new Insets(12));

        stage.setTitle("Магазин телефонів");
        stage.setScene(new Scene(root, 760, 560));
        stage.show();
    }

    /**
     * Створює телефон обраного типу із типовими значеннями додаткових полів.
     *
     * @param type   тип
     * @param brand  бренд
     * @param model  модель
     * @param price  ціна
     * @param memory пам'ять
     * @param year   рік
     * @return створений об'єкт
     * @throws IllegalArgumentException якщо дані некоректні
     */
    private Phone createPhone(String type, String brand, String model,
                              double price, int memory, int year) {
        switch (type) {
            case "KeypadPhone":
                return new KeypadPhone(brand, model, price, memory, Color.GRAY, year, 20, true);
            case "Tablet":
                return new Tablet(brand, model, price, memory, Color.GRAY, year, 11, true);
            case "GamingPhone":
                return new GamingPhone(brand, model, price, memory, Color.BLACK, year,
                        "Android", 3, 144, true);
            default:
                return new SmartPhone(brand, model, price, memory, Color.BLACK, year,
                        "Android", 3);
        }
    }

    /**
     * Оновлює короткий список колекції.
     */
    private void refreshList() {
        shortList.clear();
        for (int i = 0; i < store.size(); i++) {
            shortList.add(store.getPhone(i).toShortString());
        }
    }

    /**
     * Запускає GUI.
     *
     * @param args аргументи командного рядка
     */
    public static void main(String[] args) {
        launch(args);
    }
}