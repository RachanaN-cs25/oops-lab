import java.io.*;

class PatientRecord<T1, T2> {
    T1 patientID;
    T2 doctorName;

    void addRecord(T1 id, T2 doctor) {
        patientID = id;
        doctorName = doctor;
    }

    void displayRecord() {
        System.out.println("Patient ID: " + patientID);
        System.out.println("Doctor Name: " + doctorName);
    }
}

public class HospitalRecord {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in));

        PatientRecord<String, String> p1 =
            new PatientRecord<>();

        PatientRecord<String, String> p2 =
            new PatientRecord<>();

        System.out.print("Enter Patient ID (Alphanumeric): ");
        String id1 = br.readLine();

        System.out.print("Enter Doctor Name: ");
        String doctor1 = br.readLine();

        System.out.print("Enter Patient ID (Numeric): ");
        String id2 = br.readLine();

        System.out.print("Enter Doctor Name: ");
        String doctor2 = br.readLine();

        p1.addRecord(id1, doctor1);
        p2.addRecord(id2, doctor2);

        System.out.println("\nPatient Records:");

        p1.displayRecord();
        System.out.println();

        p2.displayRecord();
    }
}
