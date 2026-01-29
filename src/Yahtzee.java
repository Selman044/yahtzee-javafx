import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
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

        //question 4--------------------------------------
        HBox hbox = new HBox();
        for (int i = 0; i < 5; i++) {
            hbox.getChildren().add(new Label("1"));
        }
        root.setCenter(hbox);
        hbox.setAlignment(Pos.CENTER);
        //fin question 4-----------------------------------

        stage.show();
    }

    public static void main(String[] args){
        launch(args);
    }
}
