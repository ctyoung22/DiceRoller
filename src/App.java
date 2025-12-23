import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application{

    public void start(Stage primaryStage) {
        RollerModel model = new RollerModel();
        RollerView view = new RollerView();
        RollerController con = new RollerController(model, view);

        Scene scene = new Scene(view, 700, 400);

        primaryStage.setTitle("Conner's Dice Roller");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    public static void main(String[] args) throws Exception {
        launch(args);
    }
}
