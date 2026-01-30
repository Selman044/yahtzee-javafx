/* IMPORTANT : Pour garder une trace de mes réponses pour chaque question,
 * je ne modifie pas les questions précédentes pour repondre à la question actuelle,
 * mais je recopie la question precedente et modifie pour l'adapter a la question actuelle.
 * Ce qui crée volontairement des redondances. Par exemple les setOnAction seront tous écrasés
 * par le dernier. Ils sont donc présent volontairement mais sont inutiles dans le code.
 * Une fois tout le TP terminé je réaliserai peut être un réanrangement du code plus propre (sans redondance, en respectant structure java avec attribut au debut de la classe (hors de la methode start)).
 */

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import java.util.Random;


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
        final Random rng = new Random();
        int[] valeurs = new int[5];
        button.setOnAction(event -> {
            System.out.println("C'est lancé"); //question 3

            for (int i = 0; i < 5; i++) {
                valeurs[i] = rng.nextInt(6) + 1;
                des[i].setText(String.valueOf(valeurs[i]));
            }
        });
        //fin question 5 --------------------------------------------


        //question 6 (on le fait dans le buttonSetOnAction de la question 5, je recopie la question 5 pour faire la question 6, par soucis de garder une trace de la seule réponse pour la question 5)
        final int[] compteurYahtzee = {0}; //obligatoirement final pour utiliser dans un lambda, ici la reference du tableau ne changera jamais donc ok (et on pourra changer/incrementer la valeur dedans) donc tout est OK)
        Label yahtzeeLabel;

        //label en haut au milieu ("Nombre de Yahtzee")
        yahtzeeLabel = new Label("Nombre de Yahtzee : 0");
        root.setTop(yahtzeeLabel);
        BorderPane.setAlignment(yahtzeeLabel, Pos.CENTER);

        //recopie de question 5 puis ajout des calculs de Yahtzee à chaque clic
        button.setOnAction(event -> {
            System.out.println("C'est lancé"); //question 3

            for (int i = 0; i < 5; i++) {
                valeurs[i] = rng.nextInt(6) + 1;
                des[i].setText(String.valueOf(valeurs[i]));
            }

            //tester SI Yahtzee (5 valeurs identiques)
            boolean yahtzee = true;
            for (int i = 1; i < 5; i++) {
                if (valeurs[i] != valeurs[0]) {
                    yahtzee = false;
                    break;
                }
            }
            if (yahtzee) {
                compteurYahtzee[0]++;
                yahtzeeLabel.setText("Nombre de Yahtzee : " + compteurYahtzee[0]);
            }
        });
        //fin question 6 ---------------------------------------------------


        //question 7 -------------------------------------------------------
        Button quitterButton = new Button("Quitter");
        HBox bottomBox = new HBox(10); //10 : espace entre les elements
        bottomBox.getChildren().addAll(button, quitterButton); //on met nos deux boutons (lancer et quitter) dans un Hbox
        bottomBox.setAlignment(Pos.CENTER);

        root.setBottom(bottomBox); //ecrasera le root.setBottom de la question 2 (ligne 29); CELA EST VOLONTAIRE, pour garder une trace de la reponse à la question 2, sinon pour un code propre bien sur qu'il faudrait supprimer vu qu'il ne sert plus à rien

        quitterButton.setOnAction(event -> Platform.exit());
        //fin question 7 ---------------------------------------------------

        stage.show();
    }

    public static void main(String[] args){
        launch(args);
    }
}
