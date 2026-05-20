package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.awt.*;
//import java.awt.Button;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        Button button = new Button("Haz clic aqui");
        Button button1 = new Button("Pulsa!!!");
        button.setOnAction(event -> System.out.println("Has pulsado"));
        button1.setOnAction(event -> System.out.println("Otro boton pulsado"));
        HBox hbox = new HBox(button1); //horizontal
        VBox vbox = new VBox(hbox, button);

        Scene scene = new Scene(vbox, 300, 200);
        primaryStage.setTitle("Clic en botón, mensaje en consola, Ejercicio 2");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}