package application;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class ConditionsScene {

	private Scene scene;
	private HBox content;
	private TableView table;
	private TableColumn<Condition, String> condition;
	private TableColumn<Condition, Integer> Patients;
	private TableColumn<Condition, String> treatments;
	private TableColumn<Condition, String> medications;

	public ConditionsScene(MyDLinkedLest<Condition> List) {

		ObservableList<Condition> cOList = FXCollections.observableArrayList();

		DNode<Condition> curr = List.dummyHead.next;
		while (curr != List.dummyHead) {
			cOList.add(curr.data);
			curr = curr.next;
		}
		
		
		
		table = new TableView();
		condition = new TableColumn("Condition");
		condition.setMinWidth(100);
		condition.setCellValueFactory(new PropertyValueFactory<Condition, String>("CondName"));
		Patients = new TableColumn("Patients");
		Patients.setMinWidth(100);
		Patients.setCellValueFactory(new PropertyValueFactory<Condition, Integer>("PCount"));
		treatments = new TableColumn("Treatments");
		treatments.setMinWidth(200);
		treatments.setCellValueFactory(new PropertyValueFactory<Condition, String>("RecommendedTreatment"));
		medications = new TableColumn("Medications");
		medications.setMinWidth(200);
		medications.setCellValueFactory(new PropertyValueFactory<Condition, String>("RecommendedMedication"));

		table.getColumns().addAll(condition, Patients, treatments, medications);
		table.setItems(cOList);

		content = new HBox(20, table);
		content.setPadding(new Insets(15));

	}

	public Scene getScene() {
		return scene;
	}

	public TableView getTable() {
		return table;
	}

	public void setTable(TableView table) {
		this.table = table;
	}

	public void setScene(Scene scene) {
		this.scene = scene;
	}

	public HBox getContent() {
		return content;
	}

	public void setContent(HBox content) {
		this.content = content;
	}

	public TableColumn<Condition, String> getCondition() {
		return condition;
	}

	public void setCondition(TableColumn<Condition, String> condition) {
		this.condition = condition;
	}

	public TableColumn<Condition, Integer> getPatients() {
		return Patients;
	}

	public void setPatients(TableColumn<Condition, Integer> patients) {
		Patients = patients;
	}

	public TableColumn<Condition, String> getTreatments() {
		return treatments;
	}

	public void setTreatments(TableColumn<Condition, String> treatments) {
		this.treatments = treatments;
	}

	public TableColumn<Condition, String> getMedications() {
		return medications;
	}

	public void setMedications(TableColumn<Condition, String> medications) {
		this.medications = medications;
	}

}
