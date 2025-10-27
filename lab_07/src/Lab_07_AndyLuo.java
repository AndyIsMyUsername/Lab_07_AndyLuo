
import javafx.animation.Animation;
import javafx.animation.FadeTransition;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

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
     
     private int currentIndex = 0;
     private double speed = 2000;
     private boolean isPlaying = false;
     
     
    @Override
    public void start(Stage stage) throws Exception {
       
        //go through each image
        Image[] images = new Image[20];
        for (int i = 0; i < 20; i++) {
            int number = 101 + i;
            images[i] = new Image("file:src/Images/" + number + ".jpg");
        }
        //imageView
        ImageView imageView = new ImageView(images[0]);
        imageView.setFitWidth(400);
        imageView.setPreserveRatio(true);

        FadeTransition fadeOut = new FadeTransition(Duration.millis(400), imageView);
        fadeOut.setFromValue(1.0);
        fadeOut.setToValue(0.0);
        
        FadeTransition fadeIn = new FadeTransition(Duration.millis(400), imageView);
        fadeIn.setFromValue(0.0);
        fadeIn.setToValue(1.0);
        
        Timeline timeline = new Timeline();
        timeline.setCycleCount(Animation.INDEFINITE);
        
        timeline.currentTimeProperty().addListener((time,oldTime,newTime) -> { 
            if(newTime.greaterThanOrEqualTo(Duration.millis(speed))) { 
                fadeOut.setOnFinished(e -> { 
                    currentIndex = (currentIndex + 1) % images.length;
                    imageView.setImage(images[currentIndex]);
                    fadeIn.play();
                });
                fadeOut.play();
                timeline.jumpTo(Duration.ZERO);
            }
    });
        
        Button playPauseBtn = new Button("Play");
        Button speedUpBtn = new Button("Speed+");
        Button speedDownBtn = new Button("Speed-");
        
        
        
         playPauseBtn.setOnAction(e -> {
            if (isPlaying) {
                timeline.stop();
                playPauseBtn.setText("Play");
            } else {
                timeline.play();
                playPauseBtn.setText("Pause");
            }
            isPlaying = !isPlaying;
        });

        
        speedUpBtn.setOnAction(e -> {
            if (speed > 500) speed -= 500;
        });

        
        speedDownBtn.setOnAction(e -> {
            if (speed < 5000) speed += 500;
        });
        
        HBox buttonBox = new HBox(10, playPauseBtn, speedUpBtn, speedDownBtn);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(10));

        BorderPane borderRoot = new BorderPane();

        Label labelTop = new Label("ANIMATION Game");
        labelTop.setPadding(new Insets(10));
        borderRoot.setTop(labelTop);
        BorderPane.setMargin(labelTop, new Insets(10));

        VBox centerBox = new VBox(12, imageView, buttonBox);
        centerBox.setAlignment(Pos.CENTER);
        centerBox.setPadding(new Insets(10));
        borderRoot.setCenter(centerBox);

        Scene scene = new Scene(borderRoot, 800, 800);
        stage.setScene(scene);
        stage.show();
    }
}
