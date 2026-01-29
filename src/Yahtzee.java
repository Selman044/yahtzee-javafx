import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;


public class Yahtzee extends Application {
    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane(); //question 1
        stage.setTitle("Yahtzee"); //question 1

        Button button = new Button("Lancer"); //question 2
        root.setBottom(button); //question 2

        Scene scene = new Scene(root, 800, 600); //question 2
        stage.setScene(scene); //question 2

        button.setOnAction(
                event -> System.out.println("C'est lancé")
        );//question 3

        stage.show();
    }

    public static void main(String[] args){
        launch(args);
    }
}
