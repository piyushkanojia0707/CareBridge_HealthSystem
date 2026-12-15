public class Appointment {

    int appointmentId;
    int patientId;
    int doctorId;
    String date;
    String reason;

    public Appointment(int appointmentId, int patientId,
                       int doctorId, String date, String reason) {

        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.date = date;
        this.reason = reason;
    }

    public void displayAppointment() {

        System.out.println("Appointment ID: " + appointmentId);
        System.out.println("Patient ID: " + patientId);
        System.out.println("Doctor ID: " + doctorId);
        System.out.println("Date: " + date);
        System.out.println("Reason: " + reason);
        System.out.println("--------------------------");
    }
}