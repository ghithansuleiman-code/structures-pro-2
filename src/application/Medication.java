package application;

public class Medication implements Comparable<Medication> {

	private Integer medicationID;
	private String mName;
	private String dosage;
	private String frequency;

	public Medication() {
		
	}
	
	public Medication(Integer medicationID, String mName) {
		this.medicationID = medicationID;
		this.mName = mName;
	}

	public Medication(Integer medicationID, String mName, String dosage, String frequency) {
		
		this.medicationID = medicationID;
		this.mName = mName;
		this.dosage = dosage;
		this.frequency = frequency;
	}

	public Integer getMedicationID() {
		return medicationID;
	}

	public void setMedicationID(Integer medicationID) {
		this.medicationID = medicationID;
	}

	public String getmName() {
		return mName;
	}

	public void setmName(String mName) {
		this.mName = mName;
	}

	public String getDosage() {
		return dosage;
	}

	public void setDosage(String dosage) {
		this.dosage = dosage;
	}

	public String getFrequency() {
		return frequency;
	}

	public void setFrequency(String frequency) {
		this.frequency = frequency;
	}

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return this.mName;
	}
	
	@Override
	public int compareTo(Medication o) {
		// TODO Auto-generated method stub
		return this.medicationID.compareTo(o.medicationID);
	}

}
