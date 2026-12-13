package patient;

import persons.Person;

public class Patient extends Person {
	private static int idCounter = 100;
	private int patientID;
	private String emailID;
	private String address;

	public Patient(String name, int age, String gender, long mobileNumber, String emailID, String address) {
		super(name, age, gender, mobileNumber);
		this.patientID = idCounter++;
		this.emailID = emailID;
		this.address = address;
	}

	public static int getIdCounter() {
		return idCounter;
	}

	public int getPatientID() {
		return patientID;
	}

	public void setPatientID(int patientID) {
		this.patientID = patientID;
	}

	public String getEmailID() {
		return emailID;
	}

	public void setEmailID(String emailID) {
		this.emailID = emailID;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	@Override
	public void displayDetails() {
		System.out.println("Patient ID: " + patientID + " | Name: " + getName() + " | Age: " + getAge() + " | Gender: "
				+ getGender());
	}

}