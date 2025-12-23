import java.util.HashMap;
import java.util.Map;
import java.util.function.UnaryOperator;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.util.converter.IntegerStringConverter;

public class RollerView extends BorderPane {
    GridPane diceSelect;
    HashMap<String, Button> buttonMap;
    Label rollLabel;
    VBox quantBox;
    TextField intField;
    IntegerStringConverter converter;
    TextFormatter<Integer> formatter;
    
    public RollerView() {
        buttonMap = new HashMap<>();
        diceSelect = new GridPane();
        rollLabel = new Label("Enter quantity, then click a die to roll!");
        quantBox = new VBox();

        diceSelect.setHgap(20);
        diceSelect.setVgap(20);
        diceSelect.setMaxWidth(Double.MAX_VALUE);
        diceSelect.setAlignment(Pos.CENTER);

        rollLabel.setMaxWidth(Double.MAX_VALUE);
        rollLabel.setAlignment(Pos.CENTER);
        rollLabel.setFont(new Font(20));

        quantBox.setMaxWidth(Double.MAX_VALUE);
        quantBox.setAlignment(Pos.TOP_CENTER);
        quantBox.setPadding(new Insets(20));

        intField = new TextField();
        intField.setMaxWidth(200);
        intField.setAlignment(Pos.CENTER);
        intField.setFont(new Font(20));

        UnaryOperator<TextFormatter.Change> integerFilter = change -> {
            String newText = change.getControlNewText();
            if (newText.matches("-?\\d*")) {
                return change;
            }
            return null;
        };

        converter = new IntegerStringConverter();

        formatter = new TextFormatter<>(converter, 1, integerFilter);

        intField.setTextFormatter(formatter);

        Label fieldLabel = new Label("Set dice quantity here:");
        fieldLabel.setAlignment(Pos.CENTER);
        fieldLabel.setFont(new Font(20));

        quantBox.getChildren().add(fieldLabel);
        quantBox.getChildren().add(intField);

        setCenter(diceSelect);
        initializeButtons();
        setBottom(rollLabel);
        setRight(quantBox);
    }

    public void initializeButtons() {
        buttonMap.put("d20", new Button("d20"));
        buttonMap.put("d12", new Button("d12"));
        buttonMap.put("d10", new Button("d10"));
        buttonMap.put("d100", new Button("d100"));
        buttonMap.put("d8", new Button("d8"));
        buttonMap.put("d6", new Button("d6"));
        buttonMap.put("d4", new Button("d4"));

        for(Map.Entry<String,Button> entry : buttonMap.entrySet()) {
            entry.getValue().setMinSize(100, 100);
            entry.getValue().setFont(new Font(20));
            diceSelect.getChildren().add(entry.getValue());
        }

        GridPane.setConstraints(buttonMap.get("d20"), 0, 0);
        GridPane.setConstraints(buttonMap.get("d12"), 1, 0);
        GridPane.setConstraints(buttonMap.get("d10"), 2, 0);
        GridPane.setConstraints(buttonMap.get("d100"), 0, 1);
        GridPane.setConstraints(buttonMap.get("d8"), 1, 1);
        GridPane.setConstraints(buttonMap.get("d6"), 2, 1);
        GridPane.setConstraints(buttonMap.get("d4"), 1, 2);
    }

    public HashMap<String,Button> getButtonMap() {
        return buttonMap;
    }

    public void updateRollLabel(int dieQuant, int dieValue, int rollValue) {
        rollLabel.setText("You rolled " + dieQuant + " d" + dieValue + " for a total of " + rollValue);
    }

    public int getRollQuant() {
        return formatter.getValue();
    }
}
