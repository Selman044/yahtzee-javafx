import javafx.application.Application;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;


public class Yahtzee extends Application {
    @Override
    //question 1 : une fenetre nommee Yahtzee (avec le strict minimum)
    public void start(Stage stage) {
        BorderPane root = new BorderPane();
        stage.setTitle("Yahtzee");
        stage.show();
    }

    public static void main(String[] args){
        launch(args);
    }
}
