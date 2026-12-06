package archives;

import clases.Cardiology;
import clases.Ginecology;
import clases.Others;
import clases.Traumatology;
import exceptions.fullList;
import list.ListPatients;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class readArchive {

    public static void main(String[] args) throws IOException, fullList {
        readArchive reader = new readArchive();
        String[] lines = reader.readArchive("src/archives/dataPatients.txt");
        ListPatients list = reader.outputArchive(lines);
    }

    /**
     * Reads non-empty lines from a text file and returns them as an array of strings.
     *
     * @param filePath The path to the file containing patient data.
     * @return An array containing each non-empty line from the file.
     * @throws IOException If an error occurs while opening or reading the file.
     */
    public String[] readArchive(String filePath) throws IOException, fullList {
        String[] list = new String[30];
        int count = 0;

        try (Scanner f = new Scanner(new File(filePath))) {
            while (f.hasNextLine()) {
                String line = f.nextLine().trim();
                if (!line.isEmpty()) {
                    if (count == list.length) {
                        throw new fullList("Archive is full");
                    }
                    list[count] = line;
                    count++;
                }
            }
        }

        String[] lines = new String[count];
        for (int i = 0; i < count; i++) {
            lines[i] = list[i];
        }
        return lines;
    }

    /**
     * Parses raw line strings and builds a ListPatients object.
     *
     * @param lines Array of semicolon-separated patient records.
     * @return A populated ListPatients instance.
     * @throws IOException If a line has an invalid format or unknown department.
     * @throws fullList If the waiting room list reaches its maximum capacity.
     */
    public ListPatients outputArchive(String[] lines) throws IOException, fullList {
        ListPatients list = new ListPatients();
        if (lines == null) {
            return list;
        }

        for (int i = 0; i < lines.length; i++) {
            String[] parts = lines[i].split(";");
            if (parts.length < 4) {
                throw new IOException("Invalid data format at line " + (i + 1) + ": " + lines[i]);
            }

            String department = parts[0].trim();
            String name = parts[1].trim();
            int age = Integer.parseInt(parts[2].trim());
            boolean allergy = Boolean.parseBoolean(parts[3].trim());

            if (department.equalsIgnoreCase("Ginecology")) {
                if (parts.length < 6) {
                    throw new IOException("Missing fields for Ginecology at line " + (i + 1));
                }
                boolean firstChild = Boolean.parseBoolean(parts[4].trim());
                boolean diabetes = Boolean.parseBoolean(parts[5].trim());
                Ginecology ginecologyPatient = new Ginecology(name, age, allergy, firstChild, diabetes);
                list.addPatient(ginecologyPatient);

            } else if (department.equalsIgnoreCase("Traumatology")) {
                String injuryZone = parts[4].trim();
                Traumatology traumatologyPatient = new Traumatology(name, age, allergy, injuryZone);
                list.addPatient(traumatologyPatient);

            } else if (department.equalsIgnoreCase("Cardiology")) {
                double minutesSinceSymptoms = Double.parseDouble(parts[4].trim().replace(",", "."));
                Cardiology cardiologyPatient = new Cardiology(name, age, allergy, minutesSinceSymptoms);
                list.addPatient(cardiologyPatient);

            } else if (department.equalsIgnoreCase("Others")) {
                String symptoms = parts[4].trim();
                Others otherPatient = new Others(name, age, allergy, symptoms);
                list.addPatient(otherPatient);

            } else {
                throw new IOException("Invalid patient type at line " + (i + 1) + ": " + department);
            }
        }

        return list;
    }
}