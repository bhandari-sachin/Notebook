package fi.metropolia.notebook.controller;

import fi.metropolia.notebook.model.Note;
import fi.metropolia.notebook.model.Notebook;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class MainViewController {

    @FXML
    private TextField titleField;

    @FXML
    private TextArea contentArea;

    @FXML
    private ListView<Note> notesList;

    private final Notebook notebook = new Notebook();

    @FXML
    private void initialize() {
        // When user clicks a note, show it in text fields
        notesList.getSelectionModel().selectedItemProperty().addListener((obs, oldNote, selectedNote) -> {
            if (selectedNote != null) {
                titleField.setText(selectedNote.getTitle());
                contentArea.setText(selectedNote.getContent());
            }
        });
    }

    @FXML
    private void handleAddNote() {
        String title = titleField.getText().trim();
        String content = contentArea.getText().trim();

        if (!title.isEmpty() && !content.isEmpty()) {
            Note note = new Note(title, content);
            notebook.addNote(note);
            notesList.getItems().add(note);
            titleField.clear();
            contentArea.clear();
        }
    }

    @FXML
    private void handleUpdateNote() {
        Note selectedNote = notesList.getSelectionModel().getSelectedItem();
        if (selectedNote != null) {
            selectedNote.setTitle(titleField.getText());
            selectedNote.setContent(contentArea.getText());

            // Refresh ListView display
            notesList.refresh();
        }
    }

    @FXML
    private void handleDeleteNote() {
        Note selectedNote = notesList.getSelectionModel().getSelectedItem();
        if (selectedNote != null) {
            notebook.getNotes().remove(selectedNote);
            notesList.getItems().remove(selectedNote);
            titleField.clear();
            contentArea.clear();
        }
    }
}
