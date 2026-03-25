package controller;

import dao.CVDAO;
import model.CV;
import model.User;
import service.AiService;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.TextArea;
import javafx.scene.control.Label;

import java.util.List;

public class CVController {

    @FXML private TextField titleField;
    @FXML private TextArea descriptionArea;
    @FXML private Label statusLabel;

    private final CVDAO cvDAO = new CVDAO();
    private final AiService aiService = new AiService();

    private User currentUser; // should be set after login

    public void setCurrentUser(User user) {
        this.currentUser = user;
        statusLabel.setText("Welcome, " + user.getUsername() + "! Create your CV below.");
    }

    @FXML
    private void handleCreateCV() {
        if (currentUser == null) {
            statusLabel.setText("No user logged in!");
            return;
        }

        String title = titleField.getText().trim();
        String description = descriptionArea.getText().trim();

        if (title.isEmpty() || description.isEmpty()) {
            statusLabel.setText("Title and description are required!");
            return;
        }

        CV cv = new CV(currentUser.getId(), title, description);
        boolean saved = cvDAO.save(cv);

        if (saved) {
            statusLabel.setText("CV saved successfully!");
        } else {
            statusLabel.setText("Failed to save CV.");
        }
    }

    @FXML
    private void handleGenerateSuggestions() {
        if (currentUser == null) {
            statusLabel.setText("No user logged in!");
            return;
        }

        CV[] cvs = cvDAO.getCVsByUser(currentUser.getId());
        if (cvs.length == 0) {
            statusLabel.setText("No CV found for suggestions.");
            return;
        }

        CV cv = cvs[0]; // pick first CV for simplicity
        List<String> suggestions = aiService.generateCVSuggestions(cv.toProfile());

        statusLabel.setText("Suggestions: " + String.join(", ", suggestions));
    }
}