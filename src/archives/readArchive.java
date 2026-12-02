package archives;
import clases.Cardiology;
import clases.Ginecology;
import clases.Patients;
import clases.Traumatology;
import list.ListPatients;
import exceptions.fullList;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class readArchive {
    
    public static void readArchive(String[] args) throws IOException, fullList {
    Scanner f = new Scanner(new File("src/archives/dataPatients.txt"));
    String data = "";

    while (f.hasNextLine()) {
        data = f.nextLine();
        String[] parts = data.split(",");

        if (parts.length < 4) {
            throw new IOException("Invalid data format in the file.");
        } else if (parts.length == 4) {
        String Department = parts[0];
        String name = parts[1];
        int age = Integer.parseInt(parts[2]);
        Boolean allergy = Boolean.parseBoolean(parts[3]);
        
        if (Department.equals("Ginecology")) {
            Boolean firstChild = Boolean.parseBoolean(parts[4]);
            Boolean diabetes = Boolean.parseBoolean(parts[5]);
            Department ginecologyPatient = new Ginecology(name, age, allergy, firstChild, diabetes);
            ListPatients.addPatient(ginecologyPatient);
        } 
        else if (Department.equals("Traumatology")) {
            String injuryZone = parts[4];
            Traumatology traumatologyPatient = new Traumatology(name, age, allergy, injuryZone);
            ListPatients.addPatient(traumatologyPatient);
        } 
        else if (Department.equals("Cardiology")) {
            Double minutesSinceSymptoms = Double.parseDouble(parts[4]);
            Cardiology cardiologyPatient = new Cardiology(name, age, allergy, minutesSinceSymptoms);
            ListPatients.addPatient(cardiologyPatient);
        } 
        else if (Department.equals("Others")) {
            Patients otherPatient = new Patients(name, age, allergy);
            ListPatients.addPatient(otherPatient);
        } 
        else {
            throw new IOException("Invalid patient type in the file.");
        }
    
        f.close();
}
}
}
}


