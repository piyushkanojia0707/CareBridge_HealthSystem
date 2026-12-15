
public class Doctor {

    int doctorId;
    String name;
    String specialization;
    String phone;

    public Doctor(int doctorId, String name,
                  String specialization, String phone) {

        this.doctorId = doctorId;
        this.name = name;
        this.specialization = specialization;
        this.phone = phone;
    }

    public void displayDoctor() {

        System.out.println("Doctor ID: " + doctorId);
        System.out.println("Name: " + name);
        System.out.println("Specialization: " + specialization);
        System.out.println("Phone: " + phone);
        System.out.println("--------------------------");
    }
}
