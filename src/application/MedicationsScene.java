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

public class MedicationsScene {

	private Scene scene;
	private HBox content;
	private TableView table;
	private TextArea area;
	private TableColumn<Patient, String> pName;
	private TableColumn<Patient, String> medications;
	private TableColumn<Patient, String> frequency;
	private TableColumn<Patient, String> lastRefill;

	public MedicationsScene(MyDLinkedLest<Patient> pList) {

		ObservableList<Patient> pOList = FXCollections.observableArrayList();

		
		
		area = new TextArea();
		
		area.setEditable(false);
		StringBuilder builder = new StringBuilder();
		
		MyDLinkedLest<Patient> pLists = Patient.sort(pList);
		System.out.println("hiii/n gggggg\n hhhhhh\n jhjjhjhjh");
		
		DNode<Patient> curr = pLists.dummyHead.next;
		while (curr != pLists.dummyHead) {
			
			Patient p = curr.data;
			DNode<Medication> currMed = p.getMedicationList().dummyHead.next;
			while (currMed != p.getMedicationList().dummyHead && currMed.data != null) {
				
				Medication m = currMed.data;
				builder.append(p.getName() + " | " + m.getmName() + " | " + m.getFrequency() + " | " + m.getDosage() + "\n");
				currMed = currMed.next;
				
			}
			
			
			curr = curr.next;
			
			
		}
		

//		table = new TableView();
//
//		pName = new TableColumn("Name");
//		table.getColumns().add(pName);
//		pName.setMinWidth(100);
//		pName.setCellValueFactory(new PropertyValueFactory<Patient, String>("Name"));
//
//		medications = new TableColumn("Medications");
//		table.getColumns().add(medications);
//		medications.setMinWidth(200);
//		medications.setCellValueFactory(new PropertyValueFactory<Patient, String>("Medication"));
//
//		table.getColumns().add(new TableColumn("Frequency"));
//		medications.setMinWidth(200);
//		medications.setCellValueFactory(new PropertyValueFactory<Patient, String>("Frequency"));
//
//		table.getColumns().add(new TableColumn("Last Refill"));
//		medications.setMinWidth(200);
//		medications.setCellValueFactory(new PropertyValueFactory<Patient, String>("LastRefill"));
//
//		Patient.sortPatientsByName(pOList);
//		table.setItems(pOList);

		
		area.setText(builder.toString());
		content = new HBox(20, area);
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

}
