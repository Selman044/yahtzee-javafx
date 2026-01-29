import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
public class HelloWorldApp extends Application {
    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();
        Label label = new Label("Hello World");
        root.setCenter(label);
        Scene scene = new Scene(root, 800, 600);
        stage.setScene(scene);
        stage.setTitle("My first JavaFX application");
        stage.show();
    }

    public static void main(String[] args){
        launch(args);
    }
}