package application;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Treatment implements Comparable<Treatment> {

	private Integer treatmentID;
	private String type;
	private LocalDate startDate;
	private LocalDate endDate;

	public Treatment() {

	}
	public Treatment(Integer treatmentID, String type) {
		this.treatmentID = treatmentID;
		this.type = type;
	}

	public Treatment(Integer treatmentID, String type, String startDate, String endDate) {

		this.treatmentID = treatmentID;
		this.type = type;

		DateTimeFormatter format = DateTimeFormatter.ofPattern("dd.M.yyyy");

		this.startDate = LocalDate.parse(startDate, format);
		this.endDate = LocalDate.parse(endDate, format);

	}

	public Integer getTreatmentID() {
		return treatmentID;
	}

	public void setTreatmentID(Integer treatmentID) {
		this.treatmentID = treatmentID;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}
	
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return this.type;
	}

	@Override
	public int compareTo(Treatment o) {
		// TODO Auto-generated method stub
		return this.treatmentID.compareTo(o.getTreatmentID());
	}

}
