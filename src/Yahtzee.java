import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.util.Random;

public class Yahtzee extends Application {

    private static final int NB_DES = 5;
    private static final double DIE_SIZE = 80;

    private final Random rng = new Random();
    private final int[] valeurs = new int[NB_DES];
    private int compteurYahtzee = 0;

    private BorderPane root;
    private Label yahtzeeLabel;

    //Q9 : les dés deviennent des boutons + état bloqué
    private final Button[] des = new Button[NB_DES];
    private final boolean[] bloques = new boolean[NB_DES];

    private final Image[] imagesDes = new Image[6];

    private Button lancerButton;
    private Button quitterButton;

    @Override
    public void start(Stage stage) {
        // Q1 : fenêtre + BorderPane
        root = new BorderPane();
        stage.setTitle("Yahtzee");

        // icône (petit dé dans la barre)
        stage.getIcons().add(new Image(getClass().getResourceAsStream("/die_faces/die_face_6.png")));

        // Q6 : label en haut
        yahtzeeLabel = new Label("Nombre de Yahtzee : 0.");
        root.setTop(yahtzeeLabel);
        BorderPane.setAlignment(yahtzeeLabel, Pos.CENTER);

        // Q8 : charger les images
        chargerImagesDes();

        // Q4/Q8 : zone centrale (dés)
        root.setCenter(creerZoneDes());

        // Q2/Q7 : zone du bas (boutons)
        root.setBottom(creerZoneBoutons());

        //Q10 Amélioration de l'affichage
        appliquerStyle();

        // Q2 : scene + affichage
        Scene scene = new Scene(root, 700, 400);
        stage.setScene(scene);
        stage.show();
    }

    private void chargerImagesDes() {
        imagesDes[0] = new Image(getClass().getResourceAsStream("/die_faces/die_face_1.png"));
        imagesDes[1] = new Image(getClass().getResourceAsStream("/die_faces/die_face_2.png"));
        imagesDes[2] = new Image(getClass().getResourceAsStream("/die_faces/die_face_3.png"));
        imagesDes[3] = new Image(getClass().getResourceAsStream("/die_faces/die_face_4.png"));
        imagesDes[4] = new Image(getClass().getResourceAsStream("/die_faces/die_face_5.png"));
        imagesDes[5] = new Image(getClass().getResourceAsStream("/die_faces/die_face_6.png"));
    }

    private HBox creerZoneDes() {
        HBox hbox = new HBox(25);
        hbox.setAlignment(Pos.CENTER);
        hbox.setPadding(new Insets(10, 0, 10, 0));

        for (int i = 0; i < NB_DES; i++) {
            final int index = i;

            des[i] = new Button();
            des[i].setPadding(Insets.EMPTY); // contour serré
            des[i].setStyle("-fx-background-color: transparent;"); // pas de bouton gris

            valeurs[i] = 1;
            des[i].setGraphic(creerImageView(imagesDes[0]));

            bloques[i] = false;
            mettreAJourAffichageDe(index);

            // Q9 : clic sur le dé => bloquer/débloquer
            des[i].setOnAction(e -> {
                bloques[index] = !bloques[index];
                mettreAJourAffichageDe(index);
            });

            hbox.getChildren().add(des[i]);
        }

        return hbox;
    }

    private HBox creerZoneBoutons() {
        lancerButton = new Button("Lancer");
        quitterButton = new Button("Quitter");

        // Q3/Q5/Q6/Q8 : clic sur Lancer
        lancerButton.setOnAction(event -> {
            System.out.println("C'est lancé"); // Q3
            lancerLesDes();                    // Q5 + Q8
            verifierEtCompterYahtzee();        // Q6
        });

        // Q7 : quitter
        quitterButton.setOnAction(event -> Platform.exit());

        HBox bottomBox = new HBox(12, lancerButton, quitterButton);
        bottomBox.setAlignment(Pos.CENTER);
        bottomBox.setPadding(new Insets(20, 0, 10, 0));
        return bottomBox;
    }

    private void lancerLesDes() {
        for (int i = 0; i < NB_DES; i++) {

            if (bloques[i]) { //Q9 si le dés est bloqués on ne le change pas
                continue;
            }

            valeurs[i] = rng.nextInt(6) + 1; // 1..6

            // Q8 : afficher l'image correspondant à la valeur
            Image image = imagesDes[valeurs[i] - 1];
            des[i].setGraphic(creerImageView(image));
        }
    }

    private void verifierEtCompterYahtzee() {
        boolean yahtzee = true;
        for (int i = 1; i < NB_DES; i++) {
            if (valeurs[i] != valeurs[0]) {
                yahtzee = false;
                break;
            }
        }

        if (yahtzee) {
            compteurYahtzee++;
            yahtzeeLabel.setText("Nombre de Yahtzee : " + compteurYahtzee + ".");
        }
    }

    //methode permettant d'afficher l'image
    private ImageView creerImageView(Image image) {
        ImageView iv = new ImageView(image);
        iv.setFitWidth(DIE_SIZE); //largeur de l'image
        iv.setFitHeight(DIE_SIZE); //hauteure de l'image
        iv.setPreserveRatio(true); //permet d'empecher JavaFX d'étirer l'image
        return iv;
    }

    private void appliquerStyle() {
        root.setStyle("-fx-background-color: #e6e6e6;");
        root.setPadding(new Insets(20, 20, 20, 20));

        // Gros titre comme sur l'exemple
        yahtzeeLabel.setFont(Font.font("System", FontWeight.BOLD, 44));
        yahtzeeLabel.setPadding(new Insets(20, 0, 10, 0));

        // Boutons un peu plus lisibles
        lancerButton.setFont(Font.font("System", FontWeight.BOLD, 14));
        quitterButton.setFont(Font.font("System", FontWeight.BOLD, 14));
    }

    private void mettreAJourAffichageDe(int i) {
        if (bloques[i]) {
            // contour gris, proche de l'exemple, bien collé
            des[i].setStyle(
                    "-fx-background-color: transparent;" +
                            "-fx-padding: 0;" +
                            "-fx-background-insets: 0;" +
                            "-fx-border-insets: 0;" +
                            "-fx-border-color: #6b6b6b;" +
                            "-fx-border-width: 3;" +
                            "-fx-border-radius: 10;"
            );
        } else {
            des[i].setStyle(
                    "-fx-background-color: transparent;" +
                            "-fx-padding: 0;" +
                            "-fx-background-insets: 0;" +
                            "-fx-border-insets: 0;" +
                            "-fx-border-color: transparent;" +
                            "-fx-border-width: 3;" +
                            "-fx-border-radius: 10;"
            );
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
