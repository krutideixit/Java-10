import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();

        MenuBar menuBar = new MenuBar();

        Menu menuItemMenu = new Menu("MenuItem");

        MenuItem insertMI = new MenuItem("Insert");
        MenuItem viewMI = new MenuItem("View");
        MenuItem updateMI = new MenuItem("Update");
        MenuItem deleteMI = new MenuItem("Delete");

        menuItemMenu.getItems().addAll(insertMI, viewMI, updateMI, deleteMI);
        menuBar.getMenus().add(menuItemMenu);

        root.setTop(menuBar);

        insertMI.setOnAction(e -> showInsertForm());
        viewMI.setOnAction(e -> showTable());
        updateMI.setOnAction(e -> showUpdateForm());
        deleteMI.setOnAction(e -> showDeleteForm());

        Scene scene = new Scene(root, 600, 400);
        stage.setTitle("Restaurant Management System");
        stage.setScene(scene);
        stage.show();
    }

    public void showInsertForm() {
        System.out.println("Insert Form");
    }

    public void showTable() {
        System.out.println("Display Data");
    }

    public void showUpdateForm() {
        System.out.println("Update Form");
    }

    public void showDeleteForm() {
        System.out.println("Delete Form");
    }

    public static void main(String[] args) {
        launch();
    }
}