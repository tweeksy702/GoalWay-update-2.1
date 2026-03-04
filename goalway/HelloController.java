package com.example.goalway;

import javafx.animation.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;
import javafx.util.Duration;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class HelloController {

        @FXML
        private VBox dayTasksVBox;
        @FXML
        private VBox monthTasksVBox;
        @FXML
        private Button ButtAddTask;
        @FXML
        private Button ButtAddFullTask;

        private static final int MAX_TASKS = 7;


        public void setupButtons() {
                styleAddButton(ButtAddTask);
                styleAddButton(ButtAddFullTask);
        }

        @FXML
        void ButtAddTask(ActionEvent event) {
                addTask(dayTasksVBox);
                animatePlusButton((Button) event.getSource());
        }

        @FXML
        void ButtAddFullTask(ActionEvent event) {
                addTask(monthTasksVBox);
                animatePlusButton((Button) event.getSource());
        }
        private void styleAddButton(Button button) {
                button.setStyle(
                        "-fx-background-color: #BF8F30; " +
                                "-fx-text-fill: white; " +
                                "-fx-cursor: hand; " +
                                "-fx-background-radius: 50%; " +
                                "-fx-font-weight: bold;"
                );
                button.setFont(Font.font("System", FontWeight.BOLD, 16));
                button.setOnMouseEntered(e -> button.setStyle(
                        "-fx-background-color: #A67B27; " +
                                "-fx-text-fill: white; " +
                                "-fx-cursor: hand; " +
                                "-fx-background-radius: 50%;" +
                                "-fx-font-weight: bold;"
                ));
                button.setOnMouseExited(e -> button.setStyle(
                        "-fx-background-color: #BF8F30; " +
                                "-fx-text-fill: white; " +
                                "-fx-cursor: hand; " +
                                "-fx-background-radius: 50%;" +
                                "-fx-font-weight: bold;"
                ));
                button.setOnMousePressed(e -> {
                        ScaleTransition scaleTransition = new ScaleTransition(Duration.millis(100), button);
                        scaleTransition.setFromX(1);
                        scaleTransition.setToX(0.9);
                        scaleTransition.setFromY(1);
                        scaleTransition.setToY(0.9);
                        scaleTransition.setAutoReverse(true);
                        scaleTransition.setCycleCount(2);
                        scaleTransition.play();
                });
        }
        private void addTask(VBox tasksVBox) {
                if (tasksVBox.getChildren().size() >= MAX_TASKS) return;
                HBox taskBox = new HBox(10);
                TextField taskField = new TextField();
                taskField.setStyle("-fx-background-color: #fdf0d5; -fx-border-color: #BF8F30; -fx-border-width: 1;");
                taskField.setFont(Font.font("System", FontWeight.BOLD, 12));
                taskField.setOpacity(0);
                taskField.setTranslateY(-20);
                Button completeButton = new Button("Complete");
                completeButton.setStyle("-fx-background-color: #BF8F30; -fx-text-fill: white; -fx-cursor: pointer;");
                completeButton.setOpacity(0); completeButton.setTranslateY(-20);

                Button categoryButton = new Button("+");
                categoryButton.setStyle("-fx-background-color: #BF8F30; -fx-text-fill: white; -fx-cursor: hand;");
                categoryButton.setOpacity(0);categoryButton.setTranslateY(-20);

                Label categoryLabel = new Label();
                categoryLabel.setStyle("-fx-background-color: transparent; -fx-padding: 5px; -fx-font-weight: bold;");
                categoryLabel.setOpacity(0);
                categoryLabel.setTranslateY(-20);
                categoryButton.setOnAction(e -> showCategoryContextMenu(categoryButton, categoryLabel));

                completeButton.setOnAction(e -> completeTask(taskBox, tasksVBox, taskField ,completeButton, categoryLabel));
                completeButton.setOnMouseEntered(e -> completeButton.setStyle("-fx-background-color: #A67B27; -fx-text-fill: white; -fx-cursor: pointer;"));
                completeButton.setOnMouseExited(e -> completeButton.setStyle("-fx-background-color: #BF8F30; -fx-text-fill: white; -fx-cursor: pointer;"));
                completeButton.setOnMousePressed(e -> {ScaleTransition scaleTransition = new ScaleTransition(Duration.millis(100), completeButton);
                        scaleTransition.setFromX(1);
                        scaleTransition.setToX(0.9);
                        scaleTransition.setFromY(1);
                        scaleTransition.setToY(0.9);
                        scaleTransition.setAutoReverse(true);
                        scaleTransition.setCycleCount(2);
                        scaleTransition.play();});
                taskBox.getChildren().addAll(taskField, completeButton, categoryButton, categoryLabel);
                HBox.setMargin(taskField, new Insets(0, 5, 0, 0));
                tasksVBox.getChildren().add(0, taskBox);
                VBox.setMargin(taskBox, new Insets(0, 0, 5, 0));

                animateTask(taskField, completeButton, categoryButton, categoryLabel);
                animaButt(categoryButton);
        }
        private void showCategoryContextMenu(Button button, Label categoryLabel) {
                ContextMenu contextMenu = new ContextMenu();
                contextMenu.setStyle("-fx-background-color: #fdf0d5; -fx-border-color: #BF8F30; -fx-border-width: 1;");
                String[] categories = {"Учеба", "Работа", "Прочее", "Личное", "Отмена"};
                for (String category : categories) {
                        MenuItem item = new MenuItem(category);
                        item.setStyle("-fx-background-color: #fdf0d5; -fx-text-fill: #BF8F30;");
                        item.setOnAction(event -> {
                                if (category.equals("Отмена")) { categoryLabel.setText("");
                                        categoryLabel.setStyle("-fx-background-color: transparent;");
                                } else {categoryLabel.setText(category);
                                        categoryLabel.setStyle("-fx-background-color: #A67B27; -fx-text-fill: white; -fx-padding: 5px; -fx-font-weight: bold;");
                                }
                                FadeTransition ft = new FadeTransition(Duration.millis(300), categoryLabel);ft.setFromValue(0);ft.setToValue(1);ft.play();});
                        contextMenu.getItems().add(item); }
                contextMenu.show(button, button.localToScreen(0, 0).getX(), button.localToScreen(0, 0).getY());
        }

        private void animateTask(TextField taskField, Button completeButton, Button categoryButton, Label categoryLabel) {
                FadeTransition ftField = new FadeTransition(Duration.millis(500), taskField);
                ftField.setFromValue(0);ftField.setToValue(1);
                TranslateTransition ttField = new TranslateTransition(Duration.millis(500), taskField);
                ttField.setFromY(-20);ttField.setToY(0);
                FadeTransition ftButton = new FadeTransition(Duration.millis(500), completeButton);
                ftButton.setFromValue(0);ftButton.setToValue(1);
                TranslateTransition ttButton = new TranslateTransition(Duration.millis(500), completeButton);
                ttButton.setFromY(-20);ttButton.setToY(0);
                FadeTransition ftCategoryButton = new FadeTransition(Duration.millis(500), categoryButton);
                ftCategoryButton.setFromValue(0);
                ftCategoryButton.setToValue(1);
                TranslateTransition ttCategoryButton = new TranslateTransition(Duration.millis(500), categoryButton);
                ttCategoryButton.setFromY(-20);ttCategoryButton.setToY(0);

                FadeTransition ftLabel = new FadeTransition(Duration.millis(500), categoryLabel);
                ftLabel.setFromValue(0);ftLabel.setToValue(1);
                TranslateTransition ttLabel = new TranslateTransition(Duration.millis(500), categoryLabel);
                ttLabel.setFromY(-20);ttLabel.setToY(0);
                ParallelTransition pt = new ParallelTransition(ftField, ttField, ftButton, ttButton, ftCategoryButton, ttCategoryButton, ftLabel, ttLabel);
                pt.play();
        }
        private void completeTask(HBox taskBox, VBox tasksVBox, TextField taskField, Button completeButton, Label label) {
                double taskBoxWidth = taskBox.getWidth();
                TranslateTransition ttField = new TranslateTransition(Duration.millis(500), taskField);
                ttField.setToX(-taskBoxWidth);
                TranslateTransition ttButton = new TranslateTransition(Duration.millis(500), completeButton);
                ttButton.setToX(-taskBoxWidth);
                TranslateTransition ttCategoryButton = new TranslateTransition(Duration.millis(500), taskBox.getChildren().get(2));
                ttCategoryButton.setToX(-taskBoxWidth);
                TranslateTransition ttLabel = new TranslateTransition(Duration.millis(500), label);
                ttLabel.setToX(-taskBoxWidth);

                FadeTransition ftField = new FadeTransition(Duration.millis(500), taskField);ftField.setToValue(0);
                FadeTransition ftButton = new FadeTransition(Duration.millis(500), completeButton);ftButton.setToValue(0);
                FadeTransition ftCategoryButton = new FadeTransition(Duration.millis(500), taskBox.getChildren().get(2));ftCategoryButton.setToValue(0);
                FadeTransition ftLabel = new FadeTransition(Duration.millis(500), label);
                ftLabel.setToValue(0);
                ParallelTransition pt = new ParallelTransition(ttField, ttButton,ttCategoryButton, ttLabel, ftField, ftButton, ftCategoryButton, ftLabel);
                pt.setOnFinished(event -> tasksVBox.getChildren().remove(taskBox));
                pt.play();
        }
        private void animatePlusButton(Button button) {
                ScaleTransition scaleTransition = new ScaleTransition(Duration.millis(200), button);
                scaleTransition.setFromX(1);
                scaleTransition.setToX(1.1);
                scaleTransition.setFromY(1);
                scaleTransition.setToY(1.1);
                scaleTransition.setAutoReverse(true);
                scaleTransition.setOnFinished(event -> {scaleTransition.stop();
                        button.setScaleX(1);button.setScaleY(1);
                });
                scaleTransition.play();
        }
        private void animaButt(Button categoryButton){
                categoryButton.setOnMouseEntered(e -> categoryButton.setStyle("-fx-background-color: #A67B27; -fx-text-fill: white; -fx-cursor: pointer;"));
                categoryButton.setOnMouseExited(e -> categoryButton.setStyle("-fx-background-color: #BF8F30; -fx-text-fill: white; -fx-cursor: pointer;"));
                categoryButton.setOnMousePressed(e -> {ScaleTransition scaleTransition = new ScaleTransition(Duration.millis(100), categoryButton);
                        scaleTransition.setFromX(1);
                        scaleTransition.setToX(0.9);
                        scaleTransition.setFromY(1);
                        scaleTransition.setToY(0.9);
                        scaleTransition.setAutoReverse(true);
                        scaleTransition.setCycleCount(2);
                        scaleTransition.play();});
        }

}