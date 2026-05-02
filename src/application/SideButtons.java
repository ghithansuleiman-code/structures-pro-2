package application;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;

public class SideButtons {

	private VBox mainLeft;

	private Button btOpenFile;
	private Button btSaveFile;
	private Button btHome;
	private Button btPatients;
	private Button btConditions;
	private Button btTreatments;
	private Button btMedications;
	private Button btAdd;

	public SideButtons() {

		mainLeft = new VBox();
		mainLeft.setAlignment(Pos.CENTER);
		mainLeft.setSpacing(8);

		btOpenFile = makeBtn("Open File");
		btSaveFile = makeBtn("Save File");

		btHome = makeBtn("Home");
		btPatients = makeBtn("Patients");
		btConditions = makeBtn("Conditions");
		btTreatments = makeBtn("Treatments");
		btMedications = makeBtn("Medications");
		btAdd = makeBtn("Delete&Add");

		mainLeft.getChildren().addAll(btOpenFile, btSaveFile, btHome, btPatients, btConditions, btTreatments,
				btMedications, btAdd);
	}

	private Button makeBtn(String text) {
		Button b = new Button(text);
		b.setMinSize(140, 32);
		return b;
	}

	public VBox getMainLeft() {
		return mainLeft;
	}

	public Button getBtOpenFile() {
		return btOpenFile;
	}

	public Button getBtSaveFile() {
		return btSaveFile;
	}

	public Button getBtHome() {
		return btHome;
	}

	public Button getBtPatients() {
		return btPatients;
	}

	public Button getBtConditions() {
		return btConditions;
	}

	public Button getBtTreatments() {
		return btTreatments;
	}

	public Button getBtMedications() {
		return btMedications;
	}

	public Button getBtAdd() {
		return btAdd;
	}
}
