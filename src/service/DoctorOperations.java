package service;

import model.Doctor;

public class DoctorOperations {
	private Doctor[] doctors = new Doctor[10];
	private int doctorCount = 0;

	public DoctorOperations() {
		doctors[doctorCount++] = new Doctor("Dr. Amit", 42, "Male", 919876543210L, "Cardiologist", 800.0, "Available");
		doctors[doctorCount++] = new Doctor("Dr. Priya", 36, "Female", 919876543211L, "Dermatologist", 500.0,
				"Available");
		doctors[doctorCount++] = new Doctor("Dr. Rahul", 40, "Male", 919876543212L, "Orthopedic", 700.0,
				"NOt Available");
		doctors[doctorCount++] = new Doctor("Dr. Sneha", 34, "Female", 919876543213L, "Dentist", 400.0, "Available");
		doctors[doctorCount++] = new Doctor("Dr. Raj", 45, "Male", 919876543214L, "Neurologist", 1000.0, "Available");
		doctors[doctorCount++] = new Doctor("Dr. Rajiv", 40, "Male", 919876543214L, "Neurologist", 1200.0, "Available");
	}

	public void searchBySpecialization(String specialization) {
		boolean isEmpty = true;
		boolean isFound = false;
		if (doctors != null) {
			for (int i = 0; i < doctors.length; i++) {
				if (doctors[i] != null) {
					isEmpty = false;
					if (doctors[i].getSpecialization().equalsIgnoreCase(specialization)) {
						doctors[i].displayDetails();
						isFound = true;
					}
				}
			}
			if (isEmpty) {
				System.out.println("Doctor list is empty");
			}
			if (!isFound) {
				System.out.println("No result found");
			}

		}
	}

	public void searchByDrId(int id) {
		boolean isEmpty = true;
		boolean isFound = false;
		if (doctors != null) {
			for (int i = 0; i < doctors.length; i++) {
				if (doctors[i] != null) {
					isEmpty = false;
					if (doctors[i].getDoctorID() == id) {
						doctors[i].displayDetails();
						isFound = true;
						break;
					}
				}
			}
			if (isEmpty) {
				System.out.println("Doctor list is empty");
			}
			if (!isFound) {
				System.out.println("No result found");
			}

		}
	}

	public void displayAllDoctors() {
		boolean isEmpty = true;
		if (doctors != null) {
			for (int i = 0; i < doctors.length; i++) {
				if (doctors[i] != null) {
					doctors[i].displayDetails();
					System.out.println();
					isEmpty = false;
				}
			}
			if (isEmpty) {
				System.out.println("Doctor list is empty");
			}

		}
	}

}
