
import java.util.Random;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
//https://github.com/AndyIsMyUsername/Lab_02AndyLuo
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 * 
 * @author 6223602
 */
public class Lab_07_AndyLuo extends Application {

     public static void main(String[] args) {
        launch(args);
    }
     
    @Override
    public void start(Stage stage) throws Exception {
       
        BorderPane root = new BorderPane();
        
        //TOP
        Label label1 = new Label("Random Game");
        label1.setPadding(new Insets(15, 20, 10,10));
        root.setTop(label1);
        BorderPane.setMargin(root, new Insets(10,10,10,10));
        
        //BOTTOM
        Label label2 = new Label("Waiting...");
        label2.setPadding(new Insets(15, 20, 10,10));
        root.setBottom(label2);
        BorderPane.setMargin(root, new Insets(10,10,10,10));
        
        //LEFT
        Label label3 = new Label();
        root.setLeft(label3);
        
        //RIGHT
        Label label4 = new Label();
        root.setLeft(label4);
        
        
        //CENTER
        Label lblImage = new Label();
        //random image
        Random random = new Random();
        int max = 120;
        int min = 100;
        int randomNumber = random.nextInt(max - min +1) + min;
        //String stringRandom = String.valueOf(randomNumber);
        
      
        Image image = new Image("file:images/" + randomNumber + ".jpg");
        
        lblImage.setGraphic(new ImageView(image));
        VBox vb = new VBox(lblImage);
        vb.setAlignment(Pos.CENTER);
        root.setCenter(vb);
        
        
        Scene scene = new Scene(root,250,300);
        stage.setTitle("Java Games");
        stage.setScene(scene);
        stage.show();
    }
}
