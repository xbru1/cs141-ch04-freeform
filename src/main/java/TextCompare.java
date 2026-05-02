import javafx.application.*;
import javafx.scene.*;
import javafx.scene.image.*;
import javafx.scene.paint.*;
import javafx.scene.text.*;
import javafx.scene.control.*;
import javafx.stage.*;
import javafx.event.*;

// Graphical program that compares two text fields and states where the first difference is
public class TextCompare extends Application {

    public static Group root = new Group();
    public void start(Stage stage) {

        // Text input areas, compare button, and output text
        TextArea a = textArea("A", 20, 50);
        Text labelA = text("Text A", 20, 30);
        TextArea b = textArea("B", 20, 300);
        Text labelB = text("Text B", 20, 280);
        Button check = button("Compare", 20, 520);
        Text result = text("", 20, 580);

        // Handle the button press and compare the two text areas
        check.setOnAction(e -> {

            // Remove whitespace
            a.setText(a.getText().trim());
            b.setText(b.getText().trim());

            // Search for the first difference in the two strings
            for (int i = 0; i < Math.min(a.getText().length(), b.getText().length()); i++) {

                // End the function upon finding two characters that are different
                if (a.getText().charAt(i) != b.getText().charAt(i)) {
                    result.setText("A/B are different, first difference at char. " + i + " (" + a.getText().charAt(i) + " in A; " + b.getText().charAt(i) + " in B)");
                    result.setFill(Color.RED);
                    return;
                }
            }

            // If we reach this point and the lengths are also the same, then A and B must be the same string
            if (a.getText().length() == b.getText().length()) {
                result.setText("A/B are the same string");
                result.setFill(Color.GREEN);
                // If not, then one string must partially match the other
            } else {
                result.setText("A/B partially matches the other");
                result.setFill(Color.ORANGE);
            }
        });

        stage.setTitle("Text Comparison Tool");
        Scene scene = new Scene(root, 600, 600);
        stage.setScene(scene);
        stage.show();
    }

    // Helper function to create text
    public static Text text(String str, int x, int y, String font, int fontSize) {
        Text text = new Text(str);
        text.setX(x);
        text.setY(y);
        root.getChildren().add(text);
        text.setFont(Font.font(font, FontWeight.MEDIUM, fontSize));
        return text;
    }

    // Overloads to further simplify making text objects
    public static Text text(String str, int x, int y, String font) {
        return text(str, x, y, font, 20);
    }

    public static Text text(String str, int x, int y) {
        return text(str, x, y, "Helvetica");
    }

    // Text field helper function
    public static TextField textField(String str, int x, int y) {
        TextField textField = new TextField(str);
        textField.setLayoutX(x);
        textField.setLayoutY(y);
        root.getChildren().add(textField);
        return textField;
    }

    // Text area helper function
    public static TextArea textArea(String str, int x, int y) {
        TextArea textArea = new TextArea(str);
        textArea.setLayoutX(x);
        textArea.setLayoutY(y);
        root.getChildren().add(textArea);
        return textArea;
    }

    // Button helper function
    public static Button button(String str, int x, int y) {
        Button button = new Button(str);
        button.setLayoutX(x);
        button.setLayoutY(y);
        root.getChildren().add(button);
        return button;
    }

}
