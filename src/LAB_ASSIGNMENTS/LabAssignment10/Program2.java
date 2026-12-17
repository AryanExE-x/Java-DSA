package LAB_ASSIGNMENTS.LabAssignment10;


import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Program2 extends Application {

    @Override
    public void start(Stage stage) {

        // Create labels
        Label title = new Label("Calculate Your Grade");

        Label nameLabel = new Label("Your Name:");
        Label phyLabel = new Label("Physics:");
        Label chemLabel = new Label("Chemistry:");
        Label mathLabel = new Label("Maths:");

        Label totalLabel = new Label("Your Total Marks:");
        Label percentageLabel = new Label("Percentage:");
        Label gradeLabel = new Label("Your Grade:");

        // Input TextFields
        TextField nameField = new TextField();
        TextField phyField = new TextField();
        TextField chemField = new TextField();
        TextField mathField = new TextField();

        // Output TextFields
        TextField totalField = new TextField();
        TextField percentageField = new TextField();
        TextField gradeField = new TextField();

        // Make result fields non-editable
        totalField.setEditable(false);
        percentageField.setEditable(false);
        gradeField.setEditable(false);

        // Create Calculate button
        Button calculateButton = new Button("Calculate");

        // Create GridPane
        GridPane grid = new GridPane();

        grid.setPadding(new Insets(20));
        grid.setHgap(15);
        grid.setVgap(15);
        grid.setAlignment(Pos.CENTER);

        // Left side: Student details
        grid.add(nameLabel, 0, 0);
        grid.add(nameField, 1, 0);

        grid.add(phyLabel, 0, 1);
        grid.add(phyField, 1, 1);

        grid.add(chemLabel, 0, 2);
        grid.add(chemField, 1, 2);

        grid.add(mathLabel, 0, 3);
        grid.add(mathField, 1, 3);

        // Right side: Results
        grid.add(totalLabel, 2, 0);
        grid.add(totalField, 3, 0);

        grid.add(percentageLabel, 2, 1);
        grid.add(percentageField, 3, 1);

        grid.add(gradeLabel, 2, 2);
        grid.add(gradeField, 3, 2);

        // Button position
        grid.add(calculateButton, 1, 4, 2, 1);

        // Button event handling
        calculateButton.setOnAction(e -> {

            try {

                // Read input
                String name = nameField.getText().trim();

                double physics =
                    Double.parseDouble(phyField.getText());

                double chemistry =
                    Double.parseDouble(chemField.getText());

                double maths =
                    Double.parseDouble(mathField.getText());

                // Validate name
                if (name.isEmpty()) {
                    throw new IllegalArgumentException(
                        "Please enter the student's name."
                    );
                }

                // Validate marks
                if (physics < 0 || physics > 100 ||
                    chemistry < 0 || chemistry > 100 ||
                    maths < 0 || maths > 100) {

                    throw new IllegalArgumentException(
                        "Marks must be between 0 and 100."
                    );
                }

                // Calculate total and percentage
                double total = physics + chemistry + maths;

                double percentage = total / 3;

                // Calculate grade
                String grade;

                if (percentage >= 90) {
                    grade = "A";
                }
                else if (percentage >= 80) {
                    grade = "B";
                }
                else if (percentage >= 70) {
                    grade = "C";
                }
                else if (percentage >= 60) {
                    grade = "D";
                }
                else {
                    grade = "F";
                }

                // Display results
                totalField.setText(String.valueOf(total));

                percentageField.setText(
                    String.format("%.2f", percentage)
                );

                gradeField.setText(grade);

            }
            catch (NumberFormatException ex) {

                showError("Please enter valid numeric marks.");

            }
            catch (IllegalArgumentException ex) {

                showError(ex.getMessage());

            }

        });

        // Main layout
        VBox root = new VBox(20);

        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);

        title.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

        root.getChildren().addAll(title, grid);

        // Scene and Stage
        Scene scene = new Scene(root, 750, 350);

        stage.setTitle("Student Grade Calculator");
        stage.setScene(scene);
        stage.show();
    }

    // Method to display error messages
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
