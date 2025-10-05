module fi.metropolia.noteapp {
    requires javafx.controls;
    requires javafx.fxml;

    opens fi.metropolia.notebook.controller to javafx.fxml;
    exports fi.metropolia.notebook.view;
}
