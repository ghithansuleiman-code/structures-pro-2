package application;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Symptom implements Comparable<Symptom> {
	private String symptomDescription;
	private LocalDate dateRecorded;

	public Symptom() {

	}

	public Symptom(String symptomDescription, String dateRecorded) {
		this.symptomDescription = symptomDescription;
		DateTimeFormatter format = DateTimeFormatter.ofPattern("dd.mm.yyyy");
		this.dateRecorded = LocalDate.parse(dateRecorded, format);
	}

	public String getSymptomDescription() {
		return symptomDescription;
	}

	public void setSymptomDescription(String symptomDescription) {
		this.symptomDescription = symptomDescription;
	}

	public LocalDate getDateRecorded() {
		return dateRecorded;
	}

	public void setDateRecorded(LocalDate dateRecorded) {
		this.dateRecorded = dateRecorded;
	}

	@Override
	public int compareTo(Symptom o) {
		// TODO Auto-generated method stub
		return this.symptomDescription.compareToIgnoreCase(o.symptomDescription);
	}

}
