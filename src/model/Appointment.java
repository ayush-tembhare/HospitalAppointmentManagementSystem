package model;

public class Appointment {
	private static int idCounter = 1000;

	private int appointmentId;
	private Patient patient;
	private Doctor doctor;
	private String date;
	private String timeSlot;
	private String status;

	public Appointment(Patient patient, Doctor doctor, String date, String timeSlot) {
		this.appointmentId = idCounter++;
		this.patient = patient;
		this.doctor = doctor;
		this.date = date;
		this.timeSlot = timeSlot;
		this.status = "Booked";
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

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public void displayAppointmentDetails() {
		System.out.println("Appointment ID: " + appointmentId + " | Patient: " + patient.getName() + " (ID: "
				+ patient.getPatientID() + ")" + " | Doctor: " + doctor.getName() + " (" + doctor.getSpecialization()
				+ ")" + " | Date: " + date + " | Time: " + timeSlot + " | Status: " + status);
	}
}