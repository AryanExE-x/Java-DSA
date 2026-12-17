package LAB_ASSIGNMENTS.LabAssignment10;


import javax.swing.*;
import java.awt.*;

public class Program4 {

    public static void main(String[] args) {

        // Create JFrame
        JFrame frame = new JFrame("Chessboard");

        // Create GridLayout with 8 rows and 8 columns
        frame.setLayout(new GridLayout(8, 8));

        // Create 64 buttons
        for (int row = 0; row < 8; row++) {

            for (int col = 0; col < 8; col++) {

                JButton button = new JButton();

                // Alternate black and white colors
                if ((row + col) % 2 == 0) {
                    button.setBackground(Color.WHITE);
                }
                else {
                    button.setBackground(Color.BLACK);
                }

                // Ensure background colors are visible
                button.setOpaque(true);
                button.setBorderPainted(false);

                // Set equal button dimensions
                button.setPreferredSize(new Dimension(60, 60));

                // Add button to JFrame
                frame.add(button);
            }
        }

        // Configure JFrame
        frame.setSize(500, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
