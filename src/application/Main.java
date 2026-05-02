package application;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

//this is the main class
public class Main extends Application {

	// define variables
	// structures
	private MyDLinkedLest<Patient> patients;
	private MyDLinkedLest<Condition> conditions;
//	private MyDLinkedLest<Treatment> treatments; 
//	private MyDLinkedLest<Medication> medication;

	int tcount;
	int mcount;

	// input var
	private Scanner scan;

	// layout variables
	private Stage stage;
	private HomeScene home;
	private ConditionsScene condition;
	private MedicationsScene medicationSc;
	private PatientsScene patient;
	private SideButtons side;
	private AddScene addAndDelete;
	private TreatmentsScene treatment;
	private SaveScene saveBt;
	
	//manipulate scene
	private Stage seconderyStage;
	private VBox boxSecond;
	private Stage innerStage;
	private VBox innerBox;
	private DatePicker datePicker1;
	private DatePicker datePicker2;
	

	@Override
	// start app and intialization all
	public void start(Stage primaryStage) {

		tcount = 0;
		mcount = 0;
		patients = new MyDLinkedLest<>();
		conditions = new MyDLinkedLest<>();
//		treatments = new MyDLinkedLest<>();
//		medication = new MyDLinkedLest<>();

		primaryStage.setScene(new Scene(new Pane(), 722, 300));
		stage = primaryStage;
		stage.show();
		home();

	}

	// Home page
	public void home() {
		side = new SideButtons();
		home = new HomeScene(stage);

		BorderPane root = new BorderPane();
		root.setLeft(side.getMainLeft());
		root.setCenter(home.getContent());

		side.getBtOpenFile().setOnAction(e -> fileForm(fileChooser()));

		side.getBtSaveFile().setOnAction(e -> saveFile());

		side.getBtHome().setOnAction(e -> home());
		side.getBtPatients().setOnAction(e -> patient());
		side.getBtConditions().setOnAction(e -> condition());
		side.getBtTreatments().setOnAction(e -> treatment());
		side.getBtMedications().setOnAction(e -> medicationSc());
		side.getBtAdd().setOnAction(e -> addAndDelete());
		stage.setScene(new Scene(root, 950, 550));

	}

	// condition page
	public void condition() {
		side = new SideButtons();

		condition = new ConditionsScene(conditions);
		BorderPane root = new BorderPane();
		root.setLeft(side.getMainLeft());
		root.setCenter(condition.getContent());

		side.getBtOpenFile().setOnAction(e -> fileForm(fileChooser()));

		side.getBtSaveFile().setOnAction(e -> saveFile());
		side.getBtHome().setOnAction(e -> home());
		side.getBtPatients().setOnAction(e -> patient());
		side.getBtConditions().setOnAction(e -> condition());
		side.getBtTreatments().setOnAction(e -> treatment());
		side.getBtMedications().setOnAction(e -> medicationSc());
		side.getBtAdd().setOnAction(e -> addAndDelete());
		stage.setScene(new Scene(root, 950, 550));

	}

	// mediction page
	public void medicationSc() {

		side = new SideButtons();
		medicationSc = new MedicationsScene(patients);

		BorderPane root = new BorderPane();
		root.setLeft(side.getMainLeft());
		root.setCenter(medicationSc.getContent());

		side.getBtOpenFile().setOnAction(e -> fileForm(fileChooser()));

		side.getBtSaveFile().setOnAction(e -> saveFile());

		side.getBtHome().setOnAction(e -> home());
		side.getBtPatients().setOnAction(e -> patient());
		side.getBtConditions().setOnAction(e -> condition());
		side.getBtTreatments().setOnAction(e -> treatment());
		side.getBtMedications().setOnAction(e -> medicationSc());
		side.getBtAdd().setOnAction(e -> addAndDelete());
		stage.setScene(new Scene(root, 950, 550));

	}

	// patient page
	public void patient() {

		side = new SideButtons();
		patient = new PatientsScene(patients);

		BorderPane root = new BorderPane();
		root.setLeft(side.getMainLeft());
		root.setCenter(patient.getContent());

		side.getBtOpenFile().setOnAction(e -> fileForm(fileChooser()));

		side.getBtSaveFile().setOnAction(e -> saveFile());

		side.getBtHome().setOnAction(e -> home());
		side.getBtPatients().setOnAction(e -> patient());
		side.getBtConditions().setOnAction(e -> condition());
		side.getBtTreatments().setOnAction(e -> treatment());
		side.getBtMedications().setOnAction(e -> medicationSc());
		side.getBtAdd().setOnAction(e -> addAndDelete());
		stage.setScene(new Scene(root, 950, 550));
		patient.getAddPatient().setOnAction(e ->addPatient());
		patient.getDelete().setOnAction(e-> deletePatient());

	}
	
	//delete patient
	public void deletePatient() {
		seconderyStage = new Stage();
		
		boxSecond = new VBox(10);
		TextField id = new TextField();
		id.setPromptText("get id");
		
		boxSecond.getChildren().add(id);
		
		Scene scene = new Scene(boxSecond, 200, 300);
		seconderyStage.setScene(scene);
		seconderyStage.show();
		
		id.setOnKeyPressed(e ->{
			if (e.getCode().equals(KeyCode.ENTER)) {
				if (!id.getText().trim().isEmpty()) {
					
					DNode<Patient> dPatient = patients.findReturn(new Patient(Integer.parseInt(id.getText().trim()), "", null, ""));
					
					if (dPatient!=null) {
						Condition c = conditions.findReturn(new Condition(dPatient.data.getCondition())).data;
						c.setPCount(c.getPCount() - 1);
						patients.delete(dPatient.data);
						seconderyStage.close();
					}
				}
				
			}
		});
		
	}
	
	//add patient
	public void addPatient() {
		seconderyStage = new Stage();
		
		boxSecond = new VBox(10);
		TextField name = new TextField();
		TextField condition = new TextField();
		TextField age = new TextField();
		Button treatments = new Button("isert treatments");
		Button medications = new Button("insert medications");
		Button submit = new Button("Submit");
		
		boxSecond.getChildren().addAll(name, condition, age, submit);
		
		Scene scene = new Scene(boxSecond, 200, 300);
		
		seconderyStage.setScene(scene);
		seconderyStage.show();
		
		submit.setOnAction(e -> addPatientToList());
		
	}
	
	//add patient to list
	public void addPatientToList() {
		String name = ((TextField)boxSecond.getChildren().get(0)).getText();
		String condition = ((TextField)boxSecond.getChildren().get(1)).getText();
		String age = ((TextField)boxSecond.getChildren().get(2)).getText();
		
		if (!name.trim().isEmpty() && ! condition.trim().isEmpty() && !age.trim().isEmpty()) {

			DNode<Condition> c =conditions.findReturn(new Condition(condition));
			
			if (c!=null) {
				Patient newPatient = new Patient(Patient.nextID++, name, Integer.parseInt(age), condition);
				c.data.setPCount(c.data.getPCount() + 1);
				
				newPatient.getTreatmentList().addList(c.data.getRecommendedTreatment());
				newPatient.getMedicationList().addList(c.data.getRecommendedMedication());
				
				
				patients.add(newPatient);
				
				
			}
		}
		seconderyStage.close();
		
	}
	
	//add patient treatments
	public void addTreatments() {
		innerStage = new Stage();
		innerBox = new VBox(10);
		
		TextField type = new TextField();
		datePicker1 = new DatePicker();
		datePicker2 = new DatePicker();
		Button submit = new Button("Submit");
		
		innerBox.getChildren().addAll(type, datePicker1, datePicker2, submit);
		
		Scene scene = new Scene(innerBox, 200, 300);
		innerStage.setScene(scene);
		innerStage.show();
		
		
	}
	
	//add patient medications
	public void addMedications() {
		innerStage = new Stage();
		innerBox = new VBox(10);
		
		TextField mName = new TextField();
		TextField dosage = new TextField();
		TextField frequency = new TextField();
		Button submit = new Button("Submit");
		
		innerBox.getChildren().addAll(mName, dosage, frequency, submit);
		
		Scene scene = new Scene(innerBox, 200, 300);
		innerStage.setScene(scene);
		innerStage.show();
		
		
	}
	

	// addAndDelete page
	public void addAndDelete() {

		side = new SideButtons();
		addAndDelete = new AddScene(stage);

		BorderPane root = new BorderPane();
		root.setLeft(side.getMainLeft());
		root.setCenter(addAndDelete.getContent());

		side.getBtOpenFile().setOnAction(e -> fileForm(fileChooser()));

		side.getBtSaveFile().setOnAction(e -> saveFile());

		side.getBtHome().setOnAction(e -> home());
		side.getBtPatients().setOnAction(e -> patient());
		side.getBtConditions().setOnAction(e -> condition());
		side.getBtTreatments().setOnAction(e -> treatment());
		side.getBtMedications().setOnAction(e -> medicationSc());
		side.getBtAdd().setOnAction(e -> addAndDelete());
		stage.setScene(new Scene(root, 950, 550));

		addAndDelete.getCAddBtn().setOnAction(null);
		;

	}

	public void addCondition() {

		String cName = addAndDelete.getTfCName().getText();
		DNode<Condition> cNode = new DNode<Condition>(new Condition(cName));
		DNode<Condition> curr = conditions.dummyHead.next;
		while (curr.compareTo(cNode) < 0)
			curr = curr.next;

		if (curr.compareTo(cNode) == 0) {

			String[] treatment = addAndDelete.getTaTreat().getText().split(",");

			for (String string : treatment) {

				curr.data.getRecommendedTreatment().add(new Treatment());

			}

			curr.data.getRecommendedMedication();

		} else {

		}

	}

	// treatment page
	public void treatment() {

		side = new SideButtons();
		treatment = new TreatmentsScene(patients);

		BorderPane root = new BorderPane();
		root.setLeft(side.getMainLeft());
		root.setCenter(treatment.getContent());

		side.getBtOpenFile().setOnAction(e -> fileForm(fileChooser()));

		side.getBtSaveFile().setOnAction(e -> saveFile());

		side.getBtHome().setOnAction(e -> home());
		side.getBtPatients().setOnAction(e -> patient());
		side.getBtConditions().setOnAction(e -> condition());
		side.getBtTreatments().setOnAction(e -> treatment());
		side.getBtMedications().setOnAction(e -> medicationSc());
		side.getBtAdd().setOnAction(e -> addAndDelete());
		stage.setScene(new Scene(root, 950, 550));

	}

	// get file bath
	public String fileChooser() {
		try {
			return new FileChooser().showOpenDialog(stage).getPath();
		} catch (NullPointerException ne) {
			return null;
		}
	}

	// chek the file form and read it
	public void fileForm(String fileBath) {

		try {
			File f = new File(fileBath);
			try {
				scan = new Scanner(f);

				if (!scan.hasNextLine()) {

					System.out.println("empty file");
					return;
				}
				String line = scan.nextLine().trim();

				if (line.contains("|")) {
					readCondition(fileBath);
					return;
				}

				String[] parts = line.split(",");

				if (parts.length == 4) {

					readPatients(fileBath);

				} else if (parts.length == 5 && (parts[0].startsWith("T") || parts[0].startsWith("t"))) {

					readTreatments(fileBath);

				} else if (parts.length == 5 && (parts[0].startsWith("M") || parts[0].startsWith("m"))) {

					readMedications(fileBath);

				} else {
					System.out.println("تتخوثش");
				}

			} catch (FileNotFoundException fe) {
				try (PrintWriter output = new PrintWriter(f)) {
					output.println();
				} catch (FileNotFoundException fee) {
					fee.printStackTrace();
				}
			}

		} catch (NullPointerException e) {
			
			System.out.println("اذا بتعيدها بط*خك");
		}

	}

	// read conditions form
	public void readCondition(String fileBath) {
		try {

			File f = new File(fileBath);

			try {
				scan = new Scanner(f);

				if (!scan.hasNextLine())
					return;
				scan.nextLine();

				while (scan.hasNextLine()) {
					int tid = 1;
					int mid = 1;
					String line = scan.nextLine().trim();

					String[] parts = line.split("\\|");
					Condition c = new Condition(parts[0].trim());
					conditions.add(c);

					String[] treatmentsArr = parts[1].split(",");
					// System.out.println(Arrays.toString(treatmentsArr));
					String[] medsArr = parts[2].split(",");
					// System.out.println(Arrays.toString(medsArr));

					for (String t : treatmentsArr)
						c.getRecommendedTreatment().add(new Treatment(tid++, t.trim()));
					for (String m : medsArr)
						c.getRecommendedMedication().add(new Medication(mid++, m.trim()));

				}

			} catch (FileNotFoundException e) {
				System.out.println("شو اسويلك يعني");
			}
		} catch (NullPointerException e) {
			System.out.println("اذا بتعيدها بط*خك");
		}

	}

	// read patient form
	public void readPatients(String fileBath) {
		if (conditions.dummyHead.next == conditions.dummyHead) {
			System.out.println("you have to enter conditions first");
			return;
		}
		try {

			File f = new File(fileBath);

			try {
				scan = new Scanner(f);

				if (!scan.hasNextLine())
					return;
				scan.nextLine();

				while (scan.hasNextLine()) {

					String line = scan.nextLine().trim();

					String[] parts = line.split(",");

					DNode<Condition> c = conditions.findReturn(new Condition(parts[3].trim()));
					if (c != null && c.data.getCondName().equals(parts[3].trim())
							&& !patients.find(new Patient(Integer.parseInt(parts[0].trim()), "", 0, ""))) {

						c.data.setPCount(c.data.getPCount() + 1);

						Patient.nextID = Integer.parseInt(parts[0].trim())+1;
						patients.add(new Patient(Integer.parseInt(parts[0].trim()), parts[1].trim(),
								Integer.parseInt(parts[2].trim()), parts[3].trim()));
					}

				}

			} catch (FileNotFoundException e) {
				System.out.println("شو اسويلك يعني");
			}
		} catch (NullPointerException e) {
			System.out.println("اذا بتعيدها بط*خك");
		}
	}

	// read treatment form
	public void readTreatments(String fileBath) {
		try {

			File f = new File(fileBath);

			try {
				scan = new Scanner(f);

				if (!scan.hasNextLine())
					return;
				scan.nextLine();

				while (scan.hasNextLine()) {

					String line = scan.nextLine().trim();

					String[] parts = line.split(",");

					DNode<Patient> findP = patients.findReturn(new Patient(Integer.parseInt(parts[1].trim()), "", 0, ""));
					if (!(findP == null)) {
						findP.data.addTreatment(new Treatment(Integer.parseInt((parts[0].trim()).substring(1)),
								parts[2].trim(), parts[3].trim(), parts[4].trim()));
						System.out.println(findP.data.getTreatment());

					}
						
				}

			} catch (FileNotFoundException e) {
				System.out.println("شو اسويلك يعني");
			}
		} catch (NullPointerException e) {
			System.out.println("اذا بتعيدها بط*خك");
		}
	}

	// read medication form O(n^2)
	public void readMedications(String fileBath) {
		try {

			File f = new File(fileBath);

			try {
				scan = new Scanner(f);

				if (!scan.hasNextLine())
					return;
				scan.nextLine();

				while (scan.hasNextLine()) {

					String line = scan.nextLine().trim();

					String[] parts = line.split(",");

					DNode<Patient> findP = patients
							.findReturn(new Patient(Integer.parseInt(parts[1].trim()), "", 0, ""));
					if (!(findP == null))
						findP.data.addMedication(new Medication(Integer.parseInt((parts[0].trim()).substring(1)),
								parts[2].trim(), parts[3].trim(), parts[4].trim()));
				}

			} catch (FileNotFoundException e) {
				System.out.println("شو اسويلك يعني");
			}
		} catch (NullPointerException e) {
			System.out.println("اذا بتعيدها بط*خك");
		}
	}

	// which file form do you want to save
	public void saveFile() {
		side = new SideButtons();
		saveBt = new SaveScene();

		BorderPane root = new BorderPane();
		root.setLeft(side.getMainLeft());
		root.setCenter(saveBt.getContent());

		side.getBtOpenFile().setOnAction(e -> fileForm(fileChooser()));

		side.getBtSaveFile().setOnAction(e -> saveFile());

		side.getBtHome().setOnAction(e -> home());
		side.getBtPatients().setOnAction(e -> patient());
		side.getBtConditions().setOnAction(e -> condition());
		side.getBtTreatments().setOnAction(e -> treatment());
		side.getBtMedications().setOnAction(e -> medicationSc());
		side.getBtAdd().setOnAction(e -> addAndDelete());
		stage.setScene(new Scene(root, 950, 550));

		saveBt.getBtSaveConditions().setOnAction(e -> SaveConditions(fileChooser()));
		saveBt.getBtSaveMeds().setOnAction(e -> SaveMedications(fileChooser()));
		saveBt.getBtSavePatients().setOnAction(e -> SavePatients(fileChooser()));
		saveBt.getBtSaveTreatments().setOnAction(e -> SaveTreatments(fileChooser()));

	}

	// save conditions form
	public void SaveConditions(String fileBath) {
		try {
			File f = new File(fileBath);

			try (PrintWriter out = new PrintWriter(f)) {

				out.println("ConditionName|Treatments|Medications");

				DNode<Condition> curr = conditions.dummyHead.next;

				while (curr != conditions.dummyHead) {

					Condition c = curr.data;

					StringBuilder treatments = new StringBuilder();
					DNode<Treatment> t = c.getRecommendedTreatment().dummyHead.next;
					while (t != c.getRecommendedTreatment().dummyHead) {

						treatments.append(t.data);
						if (t.next != c.getRecommendedTreatment().dummyHead)
							treatments.append(",");
						t = t.next;
					}
					StringBuilder meds = new StringBuilder();
					DNode<Medication> m = c.getRecommendedMedication().dummyHead.next;
					while (m != c.getRecommendedMedication().dummyHead) {
						meds.append(m.data);
						if (m.next != c.getRecommendedMedication().dummyHead)
							meds.append(",");
						m = m.next;
					}

					out.println(c.getCondName() + "|" + treatments + "|" + meds);

					curr = curr.next;
				}

			} catch (FileNotFoundException e) {

			}
		} catch (NullPointerException e) {

		}

	}

	// save medication form
	public void SaveMedications(String fileBath) {

		try {
			File f = new File(fileBath);

			try (PrintWriter out = new PrintWriter(f)) {
				out.println("MedicationID,PatientID,MedicationName,Dosage,Frequency");
				DNode<Patient> curr = patients.dummyHead.next;
				while (curr != patients.dummyHead) {
					Patient p = curr.data;
					DNode<Medication> mCurr = p.getMedicationList().dummyHead.next;
					while (mCurr != p.getMedicationList().dummyHead) {
						Medication m = mCurr.data;

						out.println(formatMedicationID(m.getMedicationID()) + "," + p.getID() + "," + m.getmName() + ","
								+ m.getDosage() + "," + m.getFrequency());
						mCurr = mCurr.next;
					}

					curr = curr.next;

				}
			} catch (FileNotFoundException e) {

			}
		} catch (NullPointerException e) {

		}

	}

	// save patient form
	public void SavePatients(String fileBath) {

		try {
			File f = new File(fileBath);

			try (PrintWriter out = new PrintWriter(f)) {
				out.println("PatientID,Name,Age,Condition");
				DNode<Patient> curr = patients.dummyHead.next;
				while (curr != patients.dummyHead) {
					Patient p = curr.data;
					out.println(p.getID() + "," + p.getName() + "," + p.getAge() + "," + p.getCondition());

					curr = curr.next;

				}

			} catch (FileNotFoundException e) {
				e.printStackTrace();
			}
		} catch (NullPointerException e) {
			e.printStackTrace();
		}

	}

	// save treatment form
	public void SaveTreatments(String fileBath) {

		try {
			File f = new File(fileBath);

			try (PrintWriter out = new PrintWriter(f)) {

				out.println("TreatmentID,PatientID,TreatmentType,StartDate,EndDate");
				DNode<Patient> curr = patients.dummyHead.next;
				while (curr != patients.dummyHead) {
					Patient p = curr.data;
					DNode<Treatment> tCurr = p.getTreatmentList().dummyHead.next;

					while (tCurr != p.getTreatmentList().dummyHead) {
						Treatment t = tCurr.data;
						out.println(formatTreatmentID(t.getTreatmentID()) + "," + p.getID() + "," + t.getType() + ","
								+ t.getStartDate() + "," + t.getStartDate());

						tCurr = tCurr.next;

					}

					curr = curr.next;

				}

			} catch (FileNotFoundException e) {

			}
		} catch (NullPointerException e) {

		}

	}

	// format the id from int to string (1->T001)
	public String formatTreatmentID(int id) {
		if (id < 0) {
			throw new IllegalArgumentException("ID cannot be negative");
		}

		if (id < 10)
			return "T00" + id;
		if (id < 100)
			return "T0" + id;
		return "T" + id;
	}

	// format the id from int to string (1->M001)
	public String formatMedicationID(int id) {
		if (id < 0) {
			throw new IllegalArgumentException("ID cannot be negative");
		}

		if (id < 10)
			return "M00" + id;
		if (id < 100)
			return "M0" + id;
		return "M" + id;
	}

	public static void main(String[] args) {
		launch(args);
	}
}
