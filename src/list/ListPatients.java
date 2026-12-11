package list;
import clases.Patients;
import clases.Ginecology;
import clases.Cardiology;
import exceptions.fullList;
import java.io.Serializable;

public class ListPatients implements Serializable {
    private static final long serialVersionUID = 1L;
    private Patients[] patients;// array of patients
    private int numPatients;// number of patients in the list
    private static final int maxPatients = 30;// maximum number of patients in the list

    public ListPatients() {
        this.patients = new Patients[maxPatients];
        this.numPatients = 0;
    }// constructor of the class that initializes the array of patients and the number of patients to 0

    public void addPatient(Patients patient) throws fullList {
        if (numPatients < maxPatients) {
            patients[numPatients] = patient;
            numPatients++;
        } else if (numPatients >= maxPatients) {
            throw new fullList("full list");
        }
    }// method to add a patient to the list, if the list is full, it throws an exception

     
    public void addPointsToAllPatients(Double points) {
        for (int i = 0; i < numPatients; i++) {
            Double UrgencyLevel = patients[i].getUrgencyLevel() + points;
            patients[i].setUrgencyLevel(UrgencyLevel);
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
            }//method to iterate through the list of patients and count how many patients belong to a specific department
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
    }// method to confront the urgency level of all patients and return the patient with the highest urgency level, if there are no patients in the list, it returns null

    public int getPatientsWithAllergy() {
        int count = 0;
        for (int i = 0; i < numPatients; i++) {
            if (patients[i].getAllergy() == true) {
                count++;
            }
        }
        return count;
    }//method to get the number of patients with allergy 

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
    }// method to get the number of women with diabetes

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
    }// method to get the number of patients with more than X minutes since symptoms

    public String toString() {
        String DataPatients = "";
        for (int i = 0; i < numPatients; i++) {
            DataPatients += patients[i].toString() + "\n";
        }
        return DataPatients;
    }
    }
