
package App;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/Views/Enrollment.fxml"));
        Scene scene = new Scene(root);
        stage.setTitle("University Enrollment System - JPA Version");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) { launch(args); }
}