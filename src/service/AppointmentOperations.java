package service;

import exception.SlotNotAvailableException;
import model.Appointment;
import model.Doctor;
import model.Patient;

public class AppointmentOperations {
	private Appointment[] appointments = new Appointment[100];
	private int appointmentCount = 0;

	// Helper method to check if a doctor's slot is already taken
	private boolean isSlotTaken(int doctorId, String date, String timeSlot) {
		for (int i = 0; i < appointmentCount; i++) {
			Appointment existing = appointments[i];
			if (existing.getDoctor().getDoctorID() == doctorId && existing.getDate().equalsIgnoreCase(date)
					&& existing.getTimeSlot().equalsIgnoreCase(timeSlot)
					&& (existing.getStatus().equalsIgnoreCase("BOOKED")
							|| existing.getStatus().equalsIgnoreCase("RESCHEDULED"))) {
				return true;
			}
		}
		return false;
	}

	// Module 3: Book Appointment (throws SlotNotAvailableException + prints
	// receipt)
	public void bookAppointment(Patient patient, Doctor doctor, String date, String timeSlot, String reasonForVisit)
			throws SlotNotAvailableException {
		if (appointmentCount >= appointments.length) {
			throw new SlotNotAvailableException("Booking failed: Appointment limit reached.");
		}

		if (!doctor.isAvailable().equalsIgnoreCase("Available")) {
			throw new SlotNotAvailableException("Booking failed: " + doctor.getName() + " is currently not available.");
		}

		if (isSlotTaken(doctor.getDoctorID(), date, timeSlot)) {
			throw new SlotNotAvailableException(
					"Booking failed: Slot already booked for " + doctor.getName() + " on " + date + " at " + timeSlot);
		}

		Appointment newAppointment = new Appointment(patient, doctor, date, timeSlot, reasonForVisit);
		appointments[appointmentCount++] = newAppointment;
		System.out.println("Appointment Successfully Booked!");
		newAppointment.printReceipt();
	}

	// Module 4.1: Search Appointment by Appointment ID
	public Appointment searchAppointmentById(int appointmentId) {
		for (int i = 0; i < appointmentCount; i++) {
			if (appointments[i].getAppointmentId() == appointmentId) {
				appointments[i].displayAppointmentDetails();
				return appointments[i];
			}
		}
		System.out.println("Appointment with ID A" + appointmentId + " not found.");
		return null;
	}

	// Module 5: Cancel Appointment
	public void cancelAppointment(int appointmentId) {
		for (int i = 0; i < appointmentCount; i++) {
			if (appointments[i].getAppointmentId() == appointmentId) {
				if (appointments[i].getStatus().equalsIgnoreCase("CANCELLED")) {
					System.out.println("Appointment A" + appointmentId + " is already cancelled.");
				} else {
					appointments[i].setStatus("CANCELLED");
					System.out.println("Appointment A" + appointmentId
							+ " cancelled successfully. The slot is now available again.");
				}
				return;
			}
		}
		System.out.println("Invalid Appointment ID: A" + appointmentId + " not found.");
	}

	// Module 6: Reschedule Appointment
	public void rescheduleAppointment(int appointmentId, String newDate, String newTimeSlot)
			throws SlotNotAvailableException {
		for (int i = 0; i < appointmentCount; i++) {
			Appointment existing = appointments[i];
			if (existing.getAppointmentId() == appointmentId) {
				if (existing.getStatus().equalsIgnoreCase("CANCELLED")) {
					System.out.println("Rescheduling failed: Cannot reschedule a cancelled appointment.");
					return;
				}

				if (isSlotTaken(existing.getDoctor().getDoctorID(), newDate, newTimeSlot)) {
					throw new SlotNotAvailableException("Rescheduling failed: Slot already booked for "
							+ existing.getDoctor().getName() + " on " + newDate + " at " + newTimeSlot);
				}

				existing.setDate(newDate);
				existing.setTimeSlot(newTimeSlot);
				existing.setStatus("RESCHEDULED");
				System.out.println("Appointment A" + appointmentId + " rescheduled successfully!");
				existing.displayAppointmentDetails();
				return;
			}
		}
		System.out.println("Invalid Appointment ID: A" + appointmentId + " not found.");
	}

	// Module 7: Generate Appointment Receipt
	public void generateReceipt(int appointmentId) {
		for (int i = 0; i < appointmentCount; i++) {
			if (appointments[i].getAppointmentId() == appointmentId) {
				appointments[i].printReceipt();
				return;
			}
		}
		System.out.println("Invalid Appointment ID: A" + appointmentId + " not found.");
	}

	// Module 4.2: View All Appointments of a Particular Patient
	public void viewAppointmentsByPatient(int patientId) {
		boolean found = false;
		for (int i = 0; i < appointmentCount; i++) {
			if (appointments[i].getPatient().getPatientID() == patientId) {
				appointments[i].displayAppointmentDetails();
				found = true;
			}
		}
		if (!found) {
			System.out.println("No appointments found for Patient ID: " + patientId);
		}
	}

	// Module 4.3: View All Appointments of a Particular Doctor
	public void viewAppointmentsByDoctor(int doctorId) {
		boolean found = false;
		for (int i = 0; i < appointmentCount; i++) {
			if (appointments[i].getDoctor().getDoctorID() == doctorId) {
				appointments[i].displayAppointmentDetails();
				found = true;
			}
		}
		if (!found) {
			System.out.println("No appointments found for Doctor ID: " + doctorId);
		}
	}

	// Module 4.4: Display Upcoming (Active) Appointments
	public void viewUpcomingAppointments() {
		boolean found = false;
		for (int i = 0; i < appointmentCount; i++) {
			String status = appointments[i].getStatus();
			if (status.equalsIgnoreCase("BOOKED") || status.equalsIgnoreCase("RESCHEDULED")) {
				appointments[i].displayAppointmentDetails();
				found = true;
			}
		}
		if (!found) {
			System.out.println("No upcoming appointments found.");
		}
	}

	// View All Appointments (including Cancelled/Completed)
	public void viewAllAppointments() {
		if (appointmentCount == 0) {
			System.out.println("No appointments found.");
			return;
		}
		for (int i = 0; i < appointmentCount; i++) {
			appointments[i].displayAppointmentDetails();
		}
	}
}