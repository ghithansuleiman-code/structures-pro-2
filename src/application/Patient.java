package application;

import java.util.Comparator;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Patient implements Comparable<Patient> , Cloneable {
	public static int nextID = 1;
	private Integer ID;
	private String name;
	private Integer age;
	private String condition;
	private MyDLinkedLest<Treatment> treatment;
	private MyDLinkedLest<Medication> medication;
	private MyDLinkedLest<Symptom> Symptoms;

	public Patient() {

	}

	public Patient(Integer ID, String name, Integer age, String condition) {

		this.ID = ID;
		this.name = name;
		this.age = age;
		this.condition = condition;

		this.treatment = new MyDLinkedLest<>();
		this.medication = new MyDLinkedLest<>();
		this.Symptoms = new MyDLinkedLest<>();
	}

	public Integer getID() {
		return ID;
	}

	public void setID(Integer iD) {
		ID = iD;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	public String getCondition() {
		return condition;
	}

	public void setCondition(String condition) {
		this.condition = condition;
	}

	public void addMedication(Medication m) {
		this.medication.add(m);
	}

	public void addTreatment(Treatment t) {
		this.treatment.add(t);
	}

	public void addSymptom(Symptom s) {
		this.Symptoms.add(s);
	}

	public MyDLinkedLest<Treatment> getTreatmentList() {
		return treatment;
	}

	public String getTreatment() {
		return treatment.toString();
	}

	public void setTreatment(MyDLinkedLest<Treatment> treatment) {
		this.treatment = treatment;
	}

	public MyDLinkedLest<Medication> getMedicationList() {
		return medication;
	}

	public String getMedication() {
		return medication.toString();
	}

	public void setMedication(MyDLinkedLest<Medication> medication) {
		this.medication = medication;
	}

	public MyDLinkedLest<Symptom> getSymptomsList() {
		return Symptoms;
	}

	public String getSymptoms() {
		return Symptoms.toString();
	}

	public void setSympotoms(MyDLinkedLest<Symptom> symptoms) {
		Symptoms = symptoms;
	}

	public static void sortPatientsByName(ObservableList<Patient> pOList) {
		FXCollections.sort(pOList, Comparator.comparing(p -> p.getName().toLowerCase()));
	}

	public String getFrequency() {
		DNode<Medication> curr = medication.dummyHead.next;
		StringBuilder s = new StringBuilder();
		while (curr != medication.dummyHead) {
			s.append(curr.data.getFrequency() + ", ");
			curr = curr.next;
		}

		return s.toString();
	}

	public String getLastRefill() {
		DNode<Treatment> curr = treatment.dummyHead.next;
		StringBuilder s = new StringBuilder();
		while (curr != treatment.dummyHead) {
			s.append(curr.data.getEndDate() + ", ");
			curr = curr.next;
		}

		return s.toString();
	}

	public static MyDLinkedLest<Patient> sort(MyDLinkedLest<Patient> list) {
		MyDLinkedLest<Patient> lists = new MyDLinkedLest<Patient>();
		
		if (list.length() > 1) {
			DNode<Patient> newNode = list.dummyHead.next;
			while(newNode != list.dummyHead) {
				DNode<Patient> current = lists.dummyHead.next;

				while (current != lists.dummyHead && current.data.getName().compareToIgnoreCase(newNode.data.getName()) < 0) {
					current = current.next;
				}
		
				DNode<Patient> nnewNode = new DNode<Patient>(newNode.data);
				nnewNode.next = current;
				nnewNode.prev = current.prev;
				current.prev.next = nnewNode;
				current.prev = nnewNode;
				
				newNode = newNode.next;
				
			}
			return lists;
		}return list;
	
			
	}
	
	@Override
	public String toString() {
		return "Patient [ID=" + ID + ", name=" + name + "]";
	}

	@Override
	public int compareTo(Patient o) {
		// TODO Auto-generated method stub
		return this.ID.compareTo(o.ID);
	}

	@Override
	public boolean equals(Object obj) {
		// TODO Auto-generated method stub
		if (obj instanceof Patient) {
			return this.compareTo((Patient) obj) == 0;
		}

		return false;
	}

}
