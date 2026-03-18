package org.example.gui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.core.DataProcessor;

import java.util.List;

public class WindowApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Lab4");

        TextArea inputArea = new TextArea();
        inputArea.setPrefHeight(120);

        TextField thresholdInput = new TextField("2");
        thresholdInput.setPromptText("n (мин. повторов)");
        thresholdInput.setPrefColumnCount(5);

        Button processButton = new Button("Получить");

        ListView<String> outputList = new ListView<>();
        outputList.setPrefHeight(200);

        VBox root = new VBox(10);
        root.setPadding(new Insets(15));
        root.getChildren().addAll(
                new Label("Ввод (TextArea):"), inputArea,
                new Label("Порог повторений (n):"), thresholdInput,
                processButton,
                new Label("Результат (ListView):"), outputList
        );

        processButton.setOnAction(e -> {
            String rawText = inputArea.getText();

            // 1. Считываем n
            int n;
            try {
                n = Integer.parseInt(thresholdInput.getText().trim());
            } catch (NumberFormatException ex) {
                showAlert("Ошибка", "Введите корректное число для порога (n)");
                return;
            }

            List<Integer> parsedList = DataProcessor.ProcessPipeline(rawText);
            List<Integer> result = DataProcessor.processData(parsedList, n);
            outputList.getItems().clear();
            if (result.isEmpty()) {
                outputList.getItems().add("Нет результатов");
            } else {
                for (Integer val : result) {
                    outputList.getItems().add(val.toString());
                }
            }
        });

        Scene scene = new Scene(root, 450, 500);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}