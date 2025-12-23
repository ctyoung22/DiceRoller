import java.util.HashMap;
import java.util.Map;

import javafx.beans.property.IntegerProperty;
import javafx.scene.control.Button;

public class RollerController {
    RollerModel model;
    RollerView view;
    HashMap<String,Button> buttonMap;
    IntegerProperty rollVal;
    
    public RollerController(RollerModel model, RollerView view) {
        this.model = model;
        this.view = view;
        rollVal = model.getRollVal();
        buttonMap = view.getButtonMap();
        setupRoll();
    }

    public void setupRoll() {
        for(Map.Entry<String,Button> entry : buttonMap.entrySet()) {
            entry.getValue().setOnMouseClicked((e) -> {
                model.roll(entry.getKey(), view.getRollQuant());
                rollVal.set(model.getRollVal().intValue());
            });
        }

        rollVal.addListener((ov) -> view.updateRollLabel(view.getRollQuant(), model.getDieVal(), rollVal.getValue()));
    }
}
