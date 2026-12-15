package model;

public class Appointment {
	private static int idCounter = 1000;

	private int appointmentId;
	private Patient patient;
	private Doctor doctor;
	private String date;
	private String timeSlot;
	private String reasonForVisit;
	private String status;

	public Appointment(Patient patient, Doctor doctor, String date, String timeSlot, String reasonForVisit) {
		this.appointmentId = idCounter++;
		this.patient = patient;
		this.doctor = doctor;
		this.date = date;
		this.timeSlot = timeSlot;
		this.reasonForVisit = reasonForVisit;
		this.status = "BOOKED";
	}

	public static int getIdCounter() {
		return idCounter;
	}

	public int getAppointmentId() {
		return appointmentId;
	}

	public Patient getPatient() {
		return patient;
	}

	public void setPatient(Patient patient) {
		this.patient = patient;
	}

	public Doctor getDoctor() {
		return doctor;
	}

	public void setDoctor(Doctor doctor) {
		this.doctor = doctor;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getTimeSlot() {
		return timeSlot;
	}

	public void setTimeSlot(String timeSlot) {
		this.timeSlot = timeSlot;
	}

	public String getReasonForVisit() {
		return reasonForVisit;
	}

	public void setReasonForVisit(String reasonForVisit) {
		this.reasonForVisit = reasonForVisit;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public void displayAppointmentDetails() {
		System.out.println("Appointment ID: A" + appointmentId + " | Patient: " + patient.getName() + " (ID: "
				+ patient.getPatientID() + ")" + " | Doctor: " + doctor.getName() + " (" + doctor.getSpecialization()
				+ ")" + " | Date: " + date + " | Time: " + timeSlot + " | Reason: " + reasonForVisit + " | Status: "
				+ status);
	}

	public void printReceipt() {
		System.out.println("\n=========================================");
		System.out.println("           CITY CARE HOSPITAL            ");
		System.out.println("    APPOINTMENT CONFIRMATION RECEIPT     ");
		System.out.println("=========================================");
		System.out.println("Appointment ID   : A" + appointmentId);
		System.out.println("Patient Name     : " + patient.getName());
		System.out.println("Patient ID       : " + patient.getPatientID());
		System.out.println("Doctor Name      : " + doctor.getName());
		System.out.println("Specialization   : " + doctor.getSpecialization());
		System.out.println("Appointment Date : " + date);
		System.out.println("Appointment Time : " + timeSlot);
		System.out.println("Reason for Visit : " + reasonForVisit);
		System.out.println("Consultation Fee : Rs." + doctor.getFees());
		System.out.println("Status           : " + status);
		System.out.println("=========================================\n");
	}
}