import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Hospital hospital = new Hospital();

        // Sample data
        hospital.addDoctor(new Doctor(1, "Dr. Sharma", "Cardiology"));
        hospital.addDoctor(new Doctor(2, "Dr. Mehta", "Neurology"));
        hospital.addPatient(new Patient(1, "Ravi Kumar", 30));
        hospital.addPatient(new Patient(2, "Sneha Patil", 25));
        hospital.addPatient(new Patient(3, "Amit Singh", 40));

        while (true) {
            System.out.println("\n===== Hospital Management System =====");
            System.out.println("1. Add Patient");
            System.out.println("2. Add Doctor");
            System.out.println("3. Book Appointment");
            System.out.println("4. Show Appointments");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Patient ID: ");
                    int pid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Patient Name: ");
                    String pname = sc.nextLine();
                    System.out.print("Enter Patient Age: ");
                    int age = sc.nextInt();
                    hospital.addPatient(new Patient(pid, pname, age));
                    System.out.println("Patient added successfully.");
                    break;

                case 2:
                    System.out.print("Enter Doctor ID: ");
                    int did = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Doctor Name: ");
                    String dname = sc.nextLine();
                    System.out.print("Enter Specialization: ");
                    String spec = sc.nextLine();
                    hospital.addDoctor(new Doctor(did, dname, spec));
                    System.out.println("Doctor added successfully.");
                    break;

                case 3:
                    System.out.print("Enter Appointment ID: ");
                    int aid = sc.nextInt();
                    System.out.print("Enter Patient ID: ");
                    int apid = sc.nextInt();
                    System.out.print("Enter Doctor ID: ");
                    int adid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Date (dd-mm-yyyy): ");
                    String date = sc.nextLine();
                    hospital.bookAppointment(new Appointment(aid, apid, adid, date));
                    System.out.println("Appointment booked successfully.");
                    break;

                case 4:
                    hospital.showAppointments();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
