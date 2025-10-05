package fi.metropolia.notebook.view;



import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class NoteApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/main_view.fxml"));
        stage.setScene(new Scene(loader.load(), 400, 400));
        stage.setTitle("Note Taking App");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
