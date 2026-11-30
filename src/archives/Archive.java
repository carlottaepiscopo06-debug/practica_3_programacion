package archives;
import clases.Patients;
import list.ListPatients;
import exceptions.fullList;

public class Archive {
    private ListPatients patients;

    public Archive() {
        this.patients = new ListPatients();
    }

    public void addPatient(Patients patient) throws fullList {
        patients.addPatient(patient);
    }

    public ListPatients getPatients() {
        return patients;
    }
}
