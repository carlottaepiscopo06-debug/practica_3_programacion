package menu;
import list.ListPatients;
import exceptions.fullList;
import archives.readArchive;
import java.io.IOException;
import java.util.Scanner;


public class Menu {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        ListPatients list = new ListPatients();
        readArchive reader = new readArchive();
        String filePath = "src/archives/dataPatients.txt";
        try {
            reader.readArchive(filePath, list);
            System.out.println("Patients loaded successfully.");
        } catch (IOException e) {
            System.err.println("Error reading the file: " + e.getMessage());
        } catch (fullList e) {
            System.err.println("Cannot add more patients: " + e.getMessage());
        }

        System.out.println("Select an option: \n1. Count patients by department\n2. Show the most urgent patient\n3. Get patients with allergy\n4. Get women with diabetes\n5. Get patients with more than X minutes since symptoms\n6. Exit");
        int option = scanner.nextInt();
        switch (option) {
            case 1:
                list.getCountPatientsByDepartment("Ginecology");
                list.getCountPatientsByDepartment("Cardiology");
                list.getCountPatientsByDepartment("Traumatology");
                list.getCountPatientsByDepartment("Others");
                break;
            
            case 2:
                System.out.println(list.getMaxUrgencyLevelPatient());
                break;

            case 3:
                list.getPatientsWithAllergy();
                break;

            case 4:
                list.getWomenWithDiabetes();
                break;

            case 5:
                System.out.print("Enter the number of minutes: ");
                int minutes = scanner.nextInt();
                list.getPatientsWithMoreThanXMinutesSinceSymptoms((double) minutes);
                break;

            case 6:
                System.out.print("Closing the program...");
                break;
        
            default:
                System.out.print("Invalid option. Please select a valid option.");
                break;
        }

    System.out.print("How many points do you want to add to the urgency of all patients? ");
    double points = scanner.nextDouble(); 
    list.addPointsToAllPatients(points);
    System.out.println("Urgency level updated for all patients in waiting.");

    scanner.close();
        
    }
}
