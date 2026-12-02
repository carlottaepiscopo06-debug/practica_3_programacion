package list;
import clases.Patients;
import clases.Ginecology;
import clases.Cardiology;
import exceptions.fullList;

public class ListPatients {
    private Patients[] patients;
    private int numPatients;
    private static final int maxPatients = 30;

    public ListPatients() {
        this.patients = new Patients[maxPatients];
        this.numPatients = 0;
    }

    public void addPatient(Patients patient) throws fullList {
        if (numPatients < maxPatients) {
            patients[numPatients] = patient;
            numPatients++;
        } else if (numPatients >= maxPatients) {
            throw new fullList("full list");
        }
    }

    public void addPointsToUrgencyLevel(Double Points) {
        for (int i = 0; i < numPatients; i++) {
            patients[i].setUrgencyLevel(patients[i].calculateUrgencyLevel() + Points);
        }
    }

    public int getCountPatientsByDepartment(String department) {
        int count = 0;
        for (int i = 0; i < numPatients; i++) {
            if (patients[i].getClass().getSimpleName().equals(department) && department.equals("Ginecology")) {
                count++;
            } else if (patients[i].getClass().getSimpleName().equals(department) && department.equals("Traumatology")) {
                count++;
            } else if (patients[i].getClass().getSimpleName().equals(department) && department.equals("Cardiology")) {
                count++;
            } else if (patients[i].getClass().getSimpleName().equals(department) && department.equals("Others")) {
                count++;
            }
        }
        return count;
    }

     public String getMaxUrgencyLevelPatient() {
        if (numPatients == 0) {
            return "No patients in the list.";
        } 
        Patients maxUrgencyPatient = patients[0];
        for (int i = 1; i < numPatients; i++) {
            if (patients[i].calculateUrgencyLevel() > maxUrgencyPatient.calculateUrgencyLevel()) {
                maxUrgencyPatient = patients[i];
            }
        }
        return "Patient with maximum urgency level: " + maxUrgencyPatient.getName() + ", Urgency Level: " + maxUrgencyPatient.calculateUrgencyLevel();
    }

    public int getPatientsWithAllergy() {
        int count = 0;
        for (int i = 0; i < numPatients; i++) {
            if (patients[i].getAllergy() == true) {
                count++;
            }
        }
        return count;
    }

    public int getWomenWithDiabetes() {
        int count = 0;
        for (int i = 0; i < numPatients; i++) {
            if (patients[i] instanceof Ginecology) {
                Ginecology ginecologyPatient = (Ginecology) patients[i];
                if (ginecologyPatient.getDiabetes() == true) {
                    count++;
                }
            }
        }
        return count;
    }

    public Double getPatientsWithMoreThanXMinutesSinceSymptoms(Double minutes) {
        int count = 0;
        for (int i = 0; i < numPatients; i++) {
            if (patients[i] instanceof Cardiology) {
                Cardiology cardiologyPatient = (Cardiology) patients[i];
                if (cardiologyPatient.getMinutesSinceSymptoms() > minutes) {
                    count++;
                }
            }
        }
        return (double) count;
    }

    public void addPointsToAllPatients(double points) {
    for (int i = 0; i < numPatients; i++) {
        if (patients[i] != null) {
            patients[i].AddPoints(points);
        }
    }
}


}
