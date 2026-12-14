package service;

import exception.PatientNotFoundException;
import model.Patient;

public class PatientOperations {

	private Patient[] patients = new Patient[100];
	private int patientCount = 0;

	public void registerNewPatient(String name, int age, String gender, long mobile, String email, String address) {
		for (int i = 0; i < patientCount; i++) {
			if (patients[i].getMobileNumber() == mobile) {
				System.out.println("Registration failed: Mobile number already registered!");
				return;
			}
		}
		patients[patientCount++] = new Patient(name, age, gender, mobile, email, address);
		System.out.println("Patient registered successfully!");
	}

	public Patient searchPatientById(int id) throws PatientNotFoundException {
		for (int i = 0; i < patientCount; i++) {
			if (patients[i].getPatientID() == id) {
				patients[i].displayDetails();
				return patients[i];
			}
		}
		throw new PatientNotFoundException("Patient with ID " + id + " not found.");
	}

	public void displayPatient() {
		boolean isEmpty = true;

		if (patients != null) {
			for (int i = 0; i < patients.length; i++) {
				if (patients[i] != null) {
					patients[i].displayDetails();
					System.out.println();
					isEmpty = false;
				}
			}
		}

		if (isEmpty) {
			System.out.println("Patient list is empty");
		}
	}

}
