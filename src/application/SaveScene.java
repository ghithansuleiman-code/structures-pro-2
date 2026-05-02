package application;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;

public class SaveScene {

	private Scene scene;
	private VBox content;
	private Button btSaveConditions;
	private Button btSavePatients;
	private Button btSaveTreatments;
	private Button btSaveMeds;

	public SaveScene() {

		btSaveConditions = new Button("Save Conditions");
		btSavePatients = new Button("Save Patients");
		btSaveTreatments = new Button("Save Treatments");
		btSaveMeds = new Button("Save Medications");

		btSaveConditions.setPrefWidth(180);
		btSavePatients.setPrefWidth(180);
		btSaveTreatments.setPrefWidth(180);
		btSaveMeds.setPrefWidth(180);

		content = new VBox(15);
		content.setAlignment(Pos.CENTER);
		content.setPadding(new Insets(20));
		content.getChildren().addAll(btSaveConditions, btSavePatients, btSaveTreatments, btSaveMeds);

		// Scene
		scene = new Scene(content, 350, 300);
	}

	public Scene getScene() {
		return scene;
	}

	public Button getBtSaveConditions() {
		return btSaveConditions;
	}

	public void setBtSaveConditions(Button btSaveConditions) {
		this.btSaveConditions = btSaveConditions;
	}

	public Button getBtSavePatients() {
		return btSavePatients;
	}

	public void setBtSavePatients(Button btSavePatients) {
		this.btSavePatients = btSavePatients;
	}

	public Button getBtSaveTreatments() {
		return btSaveTreatments;
	}

	public void setBtSaveTreatments(Button btSaveTreatments) {
		this.btSaveTreatments = btSaveTreatments;
	}

	public Button getBtSaveMeds() {
		return btSaveMeds;
	}

	public void setBtSaveMeds(Button btSaveMeds) {
		this.btSaveMeds = btSaveMeds;
	}

	public void setScene(Scene scene) {
		this.scene = scene;
	}

	public VBox getContent() {
		return content;
	}

	public void setContent(VBox content) {
		this.content = content;
	}

}
