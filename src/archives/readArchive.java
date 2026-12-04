package archives;
import clases.Cardiology;
import clases.Ginecology;
import clases.Traumatology;
import clases.Others;
import list.ListPatients;
import exceptions.fullList;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class readArchive {
    /**
     * Reads patient data from a file and adds them to the provided ListPatients object.
     *
     * @param filePath The path to the file containing patient data.
     * @param list The ListPatients object to which the patients will be added.
     * @throws IOException If there is an error reading the file or if the data format is invalid.
     * @throws fullList If the list of patients is full and cannot accommodate more patients.
     */
    
    public String[] readArchive(String filePath) throws IOException, fullList {
    Scanner f = new Scanner(new File(filePath));// create a scanner to read the file
    String data = "";//empty string to store the data read from the file

    while (f.hasNextLine()) {
        data = f.nextLine();
        String[] parts = data.split(";");// check if there are line to read, read the next one ,split the line by the semicolon and store it in an array
}
f.close();//closa the scanner 
}

    public ListPatients outputArchive(String[] readArchive) throws IOException{
        ListPatients list = new ListPatients();// create a new ListPatients object to store the patients read from the file
         String data = "";//empty string to store the data read from the file
         String[] parts = data.split(";");// split the line by the semicolon and store it in an array

        if (parts.length < 4) {
            throw new IOException("Invalid data format in the file.");
        } else if (parts.length == 4) {
        String Department = parts[0];
        String name = parts[1];
        int age = Integer.parseInt(parts[2]);
        Boolean allergy = Boolean.parseBoolean(parts[3]);//check the minimum number of parts in the array, if it is less than 4, throw an exception, if it is equal to 4, read the data and create a patient object 
        
        if (Department.equalsIgnoreCase("Ginecology")) {
            Boolean firstChild = Boolean.parseBoolean(parts[4]);
            Boolean diabetes = Boolean.parseBoolean(parts[5]);
            Ginecology ginecologyPatient = new Ginecology(name, age, allergy, firstChild, diabetes);
            list.addPatient(ginecologyPatient);
        } 
        else if (Department.equalsIgnoreCase("Traumatology")) {
            String injuryZone = parts[4];
            Traumatology traumatologyPatient = new Traumatology(name, age, allergy, injuryZone);
            list.addPatient(traumatologyPatient);
        } 
        else if (Department.equalsIgnoreCase("Cardiology")) {
            Double minutesSinceSymptoms = Double.parseDouble(parts[4]);
            Cardiology cardiologyPatient = new Cardiology(name, age, allergy, minutesSinceSymptoms);
            list.addPatient(cardiologyPatient);
        } 
        else if (Department.equalsIgnoreCase("Others")) {
            String Symptoms = parts[4];
            Others otherPatient = new Others(name, age, allergy, Symptoms);
            list.addPatient(otherPatient);// check the department of the patient and create the corresponding patient object, then add it to the list
        } 
        else {
            throw new IOException("Invalid patient type in the file.");
        }    // if the department is not recognized, throw an exception
}
}
}


