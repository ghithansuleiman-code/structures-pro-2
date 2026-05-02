package application;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class PatientsScene {

	private Scene scene;
	private VBox content;
	private TableView<Patient> table;
	private TableColumn<Patient, Integer> ID;
	private TableColumn<Patient, String> name;
	private TableColumn<Patient, Integer> age;
	private TableColumn<Patient, String> condition;
	private Label title;
	private Button addPatient;
	private Button delete;
	private Button updateAndSearch;

	public PatientsScene(MyDLinkedLest<Patient> pList) {

		ObservableList<Patient> pOList = FXCollections.observableArrayList();

		DNode<Patient> curr = pList.dummyHead.next;
		while (curr != pList.dummyHead) {
			pOList.add(curr.data);
			curr = curr.next;
		}

		title = new Label("Patients");
		title.setStyle("-fx-font-size: 22; -fx-font-weight: bold;");

		table = new TableView();
		table.setPrefWidth(600);
		ID = new TableColumn<>("ID");
		ID.setMinWidth(100);
		ID.setCellValueFactory(new PropertyValueFactory<Patient, Integer>("ID"));

		ID.setCellFactory(column -> new TableCell<Patient, Integer>() {
			@Override
			protected void updateItem(Integer item, boolean empty) {
				super.updateItem(item, empty);

				if (empty || item == null) {
					setText(null);
				} else {
					setText(String.format("%03d", item)); //
				}
			}
		});

		name = new TableColumn<>("Name");
		name.setMinWidth(100);
		name.setCellValueFactory(new PropertyValueFactory<Patient, String>("Name"));
		age = new TableColumn<>("Age");
		age.setMinWidth(100);
		age.setCellValueFactory(new PropertyValueFactory<Patient, Integer>("Age"));
		condition = new TableColumn<>("Condition");
		condition.setMinWidth(100);
		condition.setCellValueFactory(new PropertyValueFactory<Patient, String>("Condition"));

		table.getColumns().addAll(ID, name, age, condition);
		Patient.sortPatientsByName(pOList);
		table.setItems(pOList);

		addPatient = new Button("Add Patient");
		delete = new Button("Delete");
		updateAndSearch = new Button("Update And Search");

		HBox buttons = new HBox(10, addPatient, delete, updateAndSearch);
		buttons.setAlignment(Pos.CENTER);

		content = new VBox(15, title, table, buttons);
		content.setPadding(new Insets(15));

	}

	public Scene getScene() {
		return scene;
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

	public TableView getTable() {
		return table;
	}

	public void setTable(TableView table) {
		this.table = table;
	}

	public TableColumn<Patient, Integer> getID() {
		return ID;
	}

	public void setID(TableColumn<Patient, Integer> iD) {
		ID = iD;
	}

	public TableColumn<Patient, String> getName() {
		return name;
	}

	public void setName(TableColumn<Patient, String> name) {
		this.name = name;
	}

	public TableColumn<Patient, Integer> getAge() {
		return age;
	}

	public void setAge(TableColumn<Patient, Integer> age) {
		this.age = age;
	}

	public TableColumn<Patient, String> getCondition() {
		return condition;
	}

	public void setCondition(TableColumn<Patient, String> condition) {
		this.condition = condition;
	}

	public Label getTitle() {
		return title;
	}

	public void setTitle(Label title) {
		this.title = title;
	}

	public Button getAddPatient() {
		return addPatient;
	}

	public void setAddPatient(Button addPatient) {
		this.addPatient = addPatient;
	}

	public Button getDelete() {
		return delete;
	}

	public void setDelete(Button delete) {
		this.delete = delete;
	}

	public Button getUpdate() {
		return updateAndSearch;
	}

	public void setUpdate(Button update) {
		this.updateAndSearch = update;
	}

}
