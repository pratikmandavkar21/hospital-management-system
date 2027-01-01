import java.util.*;

public class Hospital {
    private List<Doctor> doctors = new ArrayList<>();
    private List<Patient> patients = new ArrayList<>();
    private List<Appointment> appointments = new ArrayList<>();

    public void addDoctor(Doctor d) {
        doctors.add(d);
    }

    public void addPatient(Patient p) {
        patients.add(p);
    }

    public void bookAppointment(Appointment a) {
        appointments.add(a);
    }

    public void showAppointments() {
        System.out.println("\n--- Appointments ---");
        for (Appointment a : appointments) {
            Patient p = findPatientById(a.getPatientId());
            Doctor d = findDoctorById(a.getDoctorId());
            System.out.println("Appointment ID: " + a.getId() +
                               ", Patient: " + (p != null ? p.getName() : "Unknown") +
                               ", Doctor: " + (d != null ? d.getName() : "Unknown") +
                               ", Date: " + a.getDate());
        }
    }

    private Patient findPatientById(int id) {
        for (Patient p : patients) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    private Doctor findDoctorById(int id) {
        for (Doctor d : doctors) {
            if (d.getId() == id) return d;
        }
        return null;
    }
}
