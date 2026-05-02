package application;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class AddScene {

	private Scene scene;
	private HBox content;
	private TextField tfCName;
	private TextField taTreat;
	private TextField taMed;
	private Button cAddBtn;
	private TextField tfCnamed;
	private Button cDelelteBtn;

	
	private TextField tfType;
	private Button tDeleteBtn;

	
	private TextField tfMName;
	private Button mDeleteBtn;

	/*
	 * private DatePicker dpStart; private DatePicker dpEnd;
	 */

	public AddScene(Stage window) {

		VBox formC = new VBox(10);
		formC.setPadding(new Insets(10));

		tfCName = new TextField();
		tfCName.setPromptText("Condition Name");
		tfCName.setMinWidth(300);

		taTreat = new TextField();
		taTreat.setPromptText("Treatment1,Treatment2,...");
		taTreat.setMinWidth(300);

		taMed = new TextField();
		taMed.setPromptText("Medications1,Medications2,...");
		taMed.setMinWidth(300);

		cAddBtn = new Button("Add Condition");
		cAddBtn.setPrefWidth(150);
		
		tfCnamed = new TextField();
		tfCnamed.setPromptText("Condition Name");
		tfCnamed.setMinWidth(300);

		cDelelteBtn = new Button("Delete Condition");
		cDelelteBtn.setPrefWidth(150);

		formC.getChildren().addAll(new Label("Condition Name:"), tfCName, new Label("Treatments:"), taTreat,
				new Label("Medications:"), taMed, cAddBtn,new Label("Condition Name:"),tfCnamed,cDelelteBtn);

		VBox formT = new VBox(10);
		formT.setPadding(new Insets(10));

		

		tfType = new TextField();
		tfType.setPromptText("Treatment Type");

		tDeleteBtn = new Button("Delete Treatment");
		tDeleteBtn.setPrefWidth(150);

		formT.getChildren().addAll( new Label("Type:"), tfType, tDeleteBtn);

		VBox formM = new VBox(10);
		formM.setPadding(new Insets(10));

		

		tfMName = new TextField();
		tfMName.setPromptText("Medications name");

		mDeleteBtn = new Button("Delete Medications");
		mDeleteBtn.setPrefWidth(150);

		formT.getChildren().addAll( new Label("Name:"), tfMName, mDeleteBtn);

		content = new HBox(20, formC, formT);
		content.setPadding(new Insets(15));

	}

	public Scene getScene() {
		return scene;
	}

	public Button getCAddBtn() {
		return cAddBtn;
	}

	public void setCAddBtn(Button addBtn) {
		this.cAddBtn = addBtn;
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

	public TextField getTfCName() {
		return tfCName;
	}

	public void setTfCName(TextField tfCName) {
		this.tfCName = tfCName;
	}

	public TextField getTaTreat() {
		return taTreat;
	}

	public void setTaTreat(TextField taTreat) {
		this.taTreat = taTreat;
	}

	public TextField getTaMed() {
		return taMed;
	}

	public void setTaMed(TextField taMed) {
		this.taMed = taMed;
	}

	public Button gettDeleteBtn() {
		return tDeleteBtn;
	}

	public void settDeleteBtn(Button tDeleteBtn) {
		this.tDeleteBtn = tDeleteBtn;
	}

	

	public TextField getTfMName() {
		return tfMName;
	}

	public void setTfMName(TextField tfMName) {
		this.tfMName = tfMName;
	}

	public Button getmDeleteBtn() {
		return mDeleteBtn;
	}

	public void setmDeleteBtn(Button mDeleteBtn) {
		this.mDeleteBtn = mDeleteBtn;
	}

	

	public TextField getTfType() {
		return tfType;
	}

	public void setTfType(TextField tfType) {
		this.tfType = tfType;
	}

	public Button getTAddBtn() {
		return tDeleteBtn;
	}

	public void setTAddBtn(Button addTBtn) {
		this.tDeleteBtn = addTBtn;
	}

	public Button getcAddBtn() {
		return cAddBtn;
	}

	public void setcAddBtn(Button cAddBtn) {
		this.cAddBtn = cAddBtn;
	}

	public TextField getTfCnamed() {
		return tfCnamed;
	}

	public void setTfCnamed(TextField tfCnamed) {
		this.tfCnamed = tfCnamed;
	}

	public Button getcDelelteBtn() {
		return cDelelteBtn;
	}

	public void setcDelelteBtn(Button cDelelteBtn) {
		this.cDelelteBtn = cDelelteBtn;
	}
	
	
	/*
	 * public DatePicker getDpStart() { return dpStart; }
	 * 
	 * public void setDpStart(DatePicker dpStart) { this.dpStart = dpStart; }
	 * 
	 * public DatePicker getDpEnd() { return dpEnd; }
	 * 
	 * public void setDpEnd(DatePicker dpEnd) { this.dpEnd = dpEnd; }
	 */
}
