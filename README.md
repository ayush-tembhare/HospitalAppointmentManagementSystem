# Hospital Appointment Management System

A modular, console-based Hospital Appointment Management System built in **Core Java (Java 8)** following layered architecture principles.

## Project Structure

```text
HospitalAppointmentManagementSystem/
└── src/
    ├── exception/
    │   ├── PatientNotFoundException.java
    │   └── SlotNotAvailableException.java
    ├── main/
    │   └── Main.java
    ├── model/
    │   ├── Person.java          # Abstract base class
    │   ├── Patient.java         # Extends Person
    │   ├── Doctor.java          # Extends Person
    │   └── Appointment.java
    └── service/
        ├── PatientOperations.java
        ├── DoctorOperations.java
        └── AppointmentOperations.java
```

## Key Features
* **Patient & Doctor Management:** Register, view, and search patient and doctor records with input validation.
* **Appointment Scheduling & Conflict Detection:** Book appointments while preventing overlapping time slots for the same doctor.
* **Custom Exception Handling:** Dedicated domain exceptions (`PatientNotFoundException`, `SlotNotAvailableException`) for invalid IDs and double-booked slots.
* **Cancellation & Receipt Generation:** Cancel existing bookings and print formatted console appointment receipts.
* **Streamlined Console Menu:** Loop-controlled navigation allowing quick continuation or exit without cluttering the terminal.

## Core Java Concepts Applied
* **Object-Oriented Programming:** Inheritance & Abstraction (`Person` extended by `Patient` and `Doctor`), Encapsulation, and separation of concerns across `model`, `service`, and `exception` packages.
* **Custom Exceptions:** Checked and unchecked exception handling for business rule enforcement.
* **Collections & Arrays:** In-memory management and lookup of patient, doctor, and appointment entities.

## How to Run
1. Clone the repository:
   ```bash
   git clone https://github.com/ayush-tembhare/HospitalAppointmentManagementSystem.git
   ```
2. Open the project in **Eclipse IDE** (or any Java 8+ IDE).
3. Run `main/Main.java`.