package archives;
import clases.Patients;
import list.ListPatients;
import exceptions.fullList;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Archive {
    private ListPatients listPatients;

    public Archive() {
        this.listPatients = new ListPatients();
    }

    public void loadPatientsFromFile(String filePath) throws FileNotFoundException, fullList {
        File file = new File(filePath);
        Scanner scanner = new Scanner(file);

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            String[] parts = line.split(",");

            
        scanner.close();
    }

    public ListPatients getListPatients() {
        return listPatients;
    }
}
