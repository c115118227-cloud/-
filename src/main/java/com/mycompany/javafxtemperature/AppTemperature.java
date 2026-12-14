/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javafxtemperature;


import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AppTemperature extends Application {

    private final Temperature temp = new Temperature();

    @Override
    public void start(Stage stage) {
        Label celsiusLabel = new Label("攝氏溫度 (°C):");
        TextField celsiusField = new TextField();
        celsiusField.setPrefWidth(130);

        HBox inputRow = new HBox(10, celsiusLabel, celsiusField);
        inputRow.setAlignment(Pos.CENTER_LEFT);

        Button convertButton = new Button("換算");
        convertButton.setId("convertButton");

        Label resultLabel = new Label("請輸入攝氏溫度後按換算");
        VBox resultBox = new VBox(resultLabel);
        resultBox.setId("resultBox");
        resultBox.setMaxWidth(Double.MAX_VALUE);

        // 把輸入列、按鈕、結果框整組包進大卡片
        VBox mainCard = new VBox(12, inputRow, convertButton, resultBox);
        mainCard.setId("mainCard");

        // 外層留一點邊距，讓大卡片不會貼死視窗邊緣
        StackPane root = new StackPane(mainCard);
        root.setPadding(new Insets(18));

        convertButton.setOnAction(e -> {
            resultBox.getStyleClass().removeAll("box-transparent", "box-hot", "box-cold");
            try {
                double c = Double.parseDouble(celsiusField.getText().trim());
                temp.setCelsius(c);
                double f = temp.toFahrenheit();
                String advice = temp.suggest();

                resultLabel.setText(String.format("%.1f °F，%s", f, advice));

                if ("熱".equals(advice)) {
                    resultBox.getStyleClass().add("box-hot");
                } else if ("冷".equals(advice)) {
                    resultBox.getStyleClass().add("box-cold");
                }
            } catch (NumberFormatException ex) {
                resultLabel.setText("請輸入數字！");
                resultBox.getStyleClass().add("box-error");
            }
        });

        Scene scene = new Scene(root, 380, 240);
        scene.getStylesheets().add(getClass().getResource("/css/style.css").toExternalForm());

        stage.setTitle("溫度換算器");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

/**
 *
 * @author 黃敬恩
 */
