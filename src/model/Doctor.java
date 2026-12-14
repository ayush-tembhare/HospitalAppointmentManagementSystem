package model;

public class Doctor extends Person {

	private static int idCounter = 100;
	private int doctorID;
	private String specialization;
	private double fees;
	private String isAvailable;

	public Doctor(String name, int age, String gender, long mobileNumber, String specialization, double fees,
			String isAvailable) {
		super(name, age, gender, mobileNumber);
		this.doctorID = idCounter++;
		this.specialization = specialization;
		this.fees = fees;
		this.isAvailable = isAvailable;
	}

	public static int getIdCounter() {
		return idCounter;
	}

	public static void setIdCounter(int idCounter) {
		Doctor.idCounter = idCounter;
	}

	public int getDoctorID() {
		return doctorID;
	}

	public String getSpecialization() {
		return specialization;
	}

	public void setSpecialization(String specialization) {
		this.specialization = specialization;
	}

	public double getFees() {
		return fees;
	}

	public void setFees(double fees) {
		this.fees = fees;
	}

	public String isAvailable() {
		return isAvailable;
	}

	public void setAvailable(String isAvailable) {
		this.isAvailable = isAvailable;
	}

	@Override
	public void displayDetails() {
		System.out.println("Doctor ID: " + getDoctorID() + " | Name: " + getName() + " | Age: " + getAge()
				+ " | Gender: " + getGender() + " | Specialization: " + getSpecialization() + " | Fees: " + getFees()
				+ " | Availability: " + isAvailable());
	}

}
