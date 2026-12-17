package LAB_ASSIGNMENTS.LabAssignment10;


import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Program3 extends Application {

    @Override
    public void start(Stage stage) {

        // Create Labels
        Label investmentLabel = new Label("Investment Amount:");
        Label yearsLabel = new Label("Number of Years:");
        Label rateLabel = new Label("Annual Interest Rate:");
        Label futureLabel = new Label("Future Value:");

        // Create TextFields for input
        TextField investmentField = new TextField();
        TextField yearsField = new TextField();
        TextField rateField = new TextField();

        // TextField for output
        TextField futureField = new TextField();
        futureField.setEditable(false);

        // Create Calculate Button
        Button calculateButton = new Button("Calculate");

        // Create GridPane
        GridPane grid = new GridPane();

        grid.setPadding(new Insets(20));
        grid.setHgap(10);
        grid.setVgap(15);
        grid.setAlignment(Pos.CENTER);

        // Add components to GridPane
        grid.add(investmentLabel, 0, 0);
        grid.add(investmentField, 1, 0);

        grid.add(yearsLabel, 0, 1);
        grid.add(yearsField, 1, 1);

        grid.add(rateLabel, 0, 2);
        grid.add(rateField, 1, 2);

        grid.add(futureLabel, 0, 3);
        grid.add(futureField, 1, 3);

        grid.add(calculateButton, 1, 4);

        // Button Event Handling
        calculateButton.setOnAction(e -> {

            try {

                // Read input values
                double investment =
                    Double.parseDouble(investmentField.getText());

                int years =
                    Integer.parseInt(yearsField.getText());

                double annualRate =
                    Double.parseDouble(rateField.getText());

                // Validate input
                if (investment <= 0 || years <= 0 || annualRate < 0) {

                    throw new IllegalArgumentException(
                        "Investment and years must be positive. Rate cannot be negative."
                    );
                }

                // Calculate monthly interest rate
                double monthlyRate = annualRate / 1200;

                // Calculate number of months
                int numberOfMonths = years * 12;

                // Calculate future value
                double futureValue = investment *
                    Math.pow(1 + monthlyRate, numberOfMonths);

                // Display result
                futureField.setText(
                    String.format("%.2f", futureValue)
                );

            }
            catch (NumberFormatException ex) {

                showError("Please enter valid numeric values.");

            }
            catch (IllegalArgumentException ex) {

                showError(ex.getMessage());

            }

        });

        // Main Layout
        VBox root = new VBox(15);

        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);

        // Add GridPane to VBox
        root.getChildren().add(grid);

        // Create Scene
        Scene scene = new Scene(root, 450, 300);

        // Configure Stage
        stage.setTitle("Future Investment Calculator");
        stage.setScene(scene);
        stage.show();
    }

    // Error Alert Method
    private void showError(String message) {

        Alert alert = new Alert(Alert.AlertType.ERROR);

        alert.setTitle("Input Error");
        alert.setHeaderText("Invalid Input");
        alert.setContentText(message);

        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
