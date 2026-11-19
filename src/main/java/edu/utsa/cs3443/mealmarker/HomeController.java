
package edu.utsa.cs3443.mealmarker;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;

public class HomeController {

    @FXML
    private Label caloriesLabel;

    @FXML
    private Label proteinLabel;

    @FXML
    private Label weeklyBudgetLabel;

    @FXML
    private ListView<String> todaysMealsListView;

    @FXML
    private void initialize() {
        caloriesLabel.setText("0 kcal");
        proteinLabel.setText("0 g");
        weeklyBudgetLabel.setText("$0.00");
    }
}
