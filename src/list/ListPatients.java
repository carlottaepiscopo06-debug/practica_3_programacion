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

     
    public void addPointsToAllPatients(Double Points) {
        Double UrgencyLevel = getUrgencyLevel();
        for (int i = 0; i < numPatients; i++) {
            patients[i].setUrgencyLevel(patients[i].calculateUrgencyLevel() + Points);
        }
    }


    public int getCountPatientsByDepartment(String department) {
        int count = 0;
        if (department == null) {
        return 0;
    }
        for (int i = 0; i < numPatients; i++) {
            if (patients[i].getClass().getSimpleName().equals(department) && department.equalsIgnoreCase("Ginecology")) {
                count++;
            } else if (patients[i].getClass().getSimpleName().equals(department) && department.equalsIgnoreCase("Traumatology")) {
                count++;
            } else if (patients[i].getClass().getSimpleName().equals(department) && department.equalsIgnoreCase("Cardiology")) {
                count++;
            } else if (patients[i].getClass().getSimpleName().equals(department) && department.equalsIgnoreCase("Others")) {
                count++;
            }
        }
        return count;
    }


     public Patients getMaxUrgencyLevelPatient() {
        if (numPatients == 0) {
            return null;
        }
        Patients maxUrgencyPatient = patients[0];
        for (int i = 1; i < numPatients; i++) {
            if (patients[i].calculateUrgencyLevel() > maxUrgencyPatient.calculateUrgencyLevel()) {
                maxUrgencyPatient = patients[i];
            }
        }
        return maxUrgencyPatient.Copy();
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
