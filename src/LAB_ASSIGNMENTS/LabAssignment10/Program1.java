package LAB_ASSIGNMENTS.LabAssignment10;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Program1 extends Application {

    private TextField display;

    private double num1 = 0;
    private double num2 = 0;
    private String operator = "";

    private boolean startNewNumber = true;

    @Override
    public void start(Stage stage) {

        // Display area
        display = new TextField();
        display.setEditable(false);
        display.setAlignment(Pos.CENTER_RIGHT);
        display.setText("0");
        display.setPrefHeight(60);
        display.setStyle("-fx-font-size: 24px;");

        // GridPane for calculator buttons
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(8);
        grid.setVgap(8);
        grid.setPadding(new Insets(10));

        // Button labels
        String[][] buttons = {
            {"7", "8", "9", "/"},
            {"4", "5", "6", "*"},
            {"1", "2", "3", "-"},
            {"0", ".", "=", "+"},
            {"C"}
        };

        // Create buttons and add them to GridPane
        for (int row = 0; row < buttons.length; row++) {

            for (int col = 0; col < buttons[row].length; col++) {

                String value = buttons[row][col];

                Button button = new Button(value);

                button.setPrefSize(65, 55);
                button.setStyle("-fx-font-size: 18px;");

                // Event handling
                button.setOnAction(e -> handleButton(value));

                grid.add(button, col, row);
            }
        }

        // Main layout
        VBox root = new VBox(10);
        root.setPadding(new Insets(15));
        root.setAlignment(Pos.CENTER);

        root.getChildren().addAll(display, grid);

        // Scene and Stage
        Scene scene = new Scene(root, 320, 400);

        stage.setTitle("Simple Calculator");
        stage.setScene(scene);
        stage.show();
    }

    // Handle button clicks
    private void handleButton(String value) {

        // Clear button
        if (value.equals("C")) {
            display.setText("0");
            num1 = 0;
            num2 = 0;
            operator = "";
            startNewNumber = true;
            return;
        }

        // Numeric buttons
        if (value.matches("[0-9]")) {

            if (startNewNumber || display.getText().equals("0")) {
                display.setText(value);
                startNewNumber = false;
            } else {
                display.appendText(value);
            }

            return;
        }

        // Decimal point
        if (value.equals(".")) {

            if (startNewNumber) {
                display.setText("0.");
                startNewNumber = false;
            } else if (!display.getText().contains(".")) {
                display.appendText(".");
            }

            return;
        }

        // Arithmetic operators
        if (value.matches("[+\\-*/]")) {

            try {
                num1 = Double.parseDouble(display.getText());
                operator = value;
                startNewNumber = true;
            } catch (NumberFormatException ex) {
                display.setText("Error");
                startNewNumber = true;
            }

            return;
        }

        // Calculate result
        if (value.equals("=")) {

            if (operator.isEmpty() || startNewNumber) {
                return;
            }

            try {

                num2 = Double.parseDouble(display.getText());

                double result = 0;

                switch (operator) {

                    case "+":
                        result = num1 + num2;
                        break;

                    case "-":
                        result = num1 - num2;
                        break;

                    case "*":
                        result = num1 * num2;
                        break;

                    case "/":

                        if (num2 == 0) {
                            display.setText("Cannot divide by zero");
                            operator = "";
                            startNewNumber = true;
                            return;
                        }

                        result = num1 / num2;
                        break;
                }

                // Display result
                display.setText(String.valueOf(result));

                // Reset for next calculation
                operator = "";
                startNewNumber = true;

            } catch (NumberFormatException ex) {

                display.setText("Invalid Input");
                operator = "";
                startNewNumber = true;
            }
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
