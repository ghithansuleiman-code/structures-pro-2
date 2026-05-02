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

public class TreatmentsScene {

	private Scene scene;
	private HBox content;
	private TableView table;
	private TableColumn<Patient, String> pName;
	private TableColumn<Patient, String> condition;
	private TableColumn<Patient, String> treatments;
	private TableColumn<Patient, String> medications;

	public TreatmentsScene(MyDLinkedLest<Patient> pList) {

		ObservableList<Patient> pOList = FXCollections.observableArrayList();

		DNode<Patient> curr = pList.dummyHead.next;
		while (curr != pList.dummyHead) {
			pOList.add(curr.data);
			curr = curr.next;
		}

		table = new TableView();

		pName = new TableColumn("Name");
		table.getColumns().add(pName);
		pName.setMinWidth(100);
		pName.setCellValueFactory(new PropertyValueFactory<Patient, String>("Name"));
		condition = new TableColumn("Condition");
		table.getColumns().add(condition);
		condition.setMinWidth(150);
		condition.setCellValueFactory(new PropertyValueFactory<Patient, String>("Condition"));
		treatments = new TableColumn("Treatments");
		table.getColumns().add(treatments);
		treatments.setMinWidth(200);
		treatments.setCellValueFactory(new PropertyValueFactory<Patient, String>("Treatment"));
		medications = new TableColumn("Medications");
		table.getColumns().add(medications);
		medications.setMinWidth(200);
		medications.setCellValueFactory(new PropertyValueFactory<Patient, String>("Medication"));

		Patient.sortPatientsByName(pOList);
		table.setItems(pOList);

		content = new HBox(20, table);
		content.setPadding(new Insets(15));

	}

	public Scene getScene() {
		return scene;
	}

	public HBox getContent() {
		return content;
	}

	public void setContent(HBox content) {
		this.content = content;
	}

}
