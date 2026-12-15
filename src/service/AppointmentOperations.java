package service;

import model.Appointment;
import model.Doctor;
import model.Patient;

public class AppointmentOperations {
	private Appointment[] appointments = new Appointment[100];
	private int appointmentCount = 0;

	public void bookAppointment(Patient patient, Doctor doctor, String date, String timeSlot) {
		if (appointmentCount >= appointments.length) {
			System.out.println("Booking failed: Appointment limit reached.");
			return;
		}

		if (!doctor.isAvailable().equalsIgnoreCase("Available")) {
			System.out.println("Booking failed: " + doctor.getName() + " is currently not available.");
			return;
		}

		// Prevent double booking for the same doctor, date, and time slot
		for (int i = 0; i < appointmentCount; i++) {
			Appointment existing = appointments[i];
			if (existing.getDoctor().getDoctorID() == doctor.getDoctorID() && existing.getDate().equalsIgnoreCase(date)
					&& existing.getTimeSlot().equalsIgnoreCase(timeSlot)
					&& existing.getStatus().equalsIgnoreCase("Booked")) {
				System.out.println("Booking failed: Slot already booked for " + doctor.getName() + " on " + date
						+ " at " + timeSlot);
				return;
			}
		}

		Appointment newAppointment = new Appointment(patient, doctor, date, timeSlot);
		appointments[appointmentCount++] = newAppointment;
		System.out.println("Appointment booked successfully! Appointment ID: " + newAppointment.getAppointmentId());
	}

	public void viewAllAppointments() {
		if (appointmentCount == 0) {
			System.out.println("No appointments found.");
			return;
		}

		for (int i = 0; i < appointmentCount; i++) {
			appointments[i].displayAppointmentDetails();
		}
	}

	public void cancelAppointment(int appointmentId) {
		for (int i = 0; i < appointmentCount; i++) {
			if (appointments[i].getAppointmentId() == appointmentId) {
				if (appointments[i].getStatus().equalsIgnoreCase("Cancelled")) {
					System.out.println("Appointment ID " + appointmentId + " is already cancelled.");
				} else {
					appointments[i].setStatus("Cancelled");
					System.out.println("Appointment ID " + appointmentId + " cancelled successfully.");
				}
				return;
			}
		}
		System.out.println("Appointment with ID " + appointmentId + " not found.");
	}
}