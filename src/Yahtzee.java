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

        /*//question 4--------------------------------------
        HBox hbox = new HBox();
        for (int i = 0; i < 5; i++) {
            hbox.getChildren().add(new Label("1"));
        }
        root.setCenter(hbox);
        hbox.setAlignment(Pos.CENTER);
        *///fin question 4-----------------------------------

        //modif question 4 pour question 5 -------------------------
        HBox hbox = new HBox();
        Label[] des = new Label[5]; //on va ensuite modifier leur contenu/texte
        for (int i = 0; i < 5; i++) {
            des[i] = new Label("1");
            hbox.getChildren().add(des[i]);
        }
        root.setCenter(hbox);
        hbox.setAlignment(Pos.CENTER);
        //fin modif question 4 pour question 5 --------------------------
        //question 5 ----------------------------------------------------
        button.setOnAction(event -> {
            for (int i = 0; i < 5; i++) {
                int valeur = (int)(Math.random() * 6) + 1;
                des[i].setText(String.valueOf(valeur));
            }
        });
        //fin question 5 --------------------------------------------

        stage.show();
    }

    public static void main(String[] args){
        launch(args);
    }
}
