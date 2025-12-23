import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class RollerModel {
    int rollVal, dieVal;

    public RollerModel() {
        rollVal = 0;
    }

    public IntegerProperty getRollVal() {
        IntegerProperty rollProperty = new SimpleIntegerProperty(rollVal);
        return rollProperty;
    }

    public int getDieVal() {
        return dieVal;
    }

    public void roll(String rollType, int rollQuant) {
        switch(rollType) {
            case "d20" -> {
                rollHelper(20, rollQuant);
            }
            case "d12" -> {
                rollHelper(12, rollQuant);
            }
            case "d10" -> {
                rollHelper(10, rollQuant);
            }
            case "d100" -> {
                rollHelper(100, rollQuant);
            }
            case "d8" -> {
                rollHelper(8, rollQuant);
            }
            case "d6" -> {
                rollHelper(6, rollQuant);
            }
            case "d4" -> {
                rollHelper(4, rollQuant);
            }
        }
    }

    public void rollHelper(int val, int quant) {
        int rollTotal = 0;
        for(int i = 0; i < quant; i++) {
            dieVal = val;
            rollTotal += (int)(Math.random() * val) + 1;
        }
        rollVal = rollTotal;
    }
}
