package menu;
import list.ListPatients;
import exceptions.fullList;
import archives.readArchive;
import archives.serializationArchive;
import java.io.IOException;
import java.util.Scanner;

//menages the interaction with the user, it reads the data from the file and creates a list of patients, then it shows a menu to the user to select an option and it executes the selected option
public class Menu {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);// create a scanner to read the input from the user
        ListPatients list = new ListPatients();// create a new ListPatients object to store the patients read from the file
        readArchive reader = new readArchive();// create a new readArchive object to read the data from the file
        String filePath = "src/archives/dataPatients.txt";
        try {
            reader.readArchive(filePath);
            String[] lines = reader.readArchive(filePath);
            list = reader.outputArchive(lines);
            System.out.println("Patients loaded successfully.");
        } catch (IOException e) {
            System.err.println("Error reading the file: " + e.getMessage());
        } catch (fullList e) {
            System.err.println("Cannot add more patients: " + e.getMessage());
        }// catch any exceptions that may occur while reading the file and adding patients to the list, and print an error message to the console


        int option = 0;
        do {
        System.out.println("Select an option: \n1. Count patients by department\n2. Show the most urgent patient\n3. Get patients with allergy\n4. Get women with diabetes\n5. Get patients with more than X minutes since symptoms\n6. Show the waiting room list\n7. Exit");
        option = scanner.nextInt();// read the option selected by the user
        switch (option) {
            case 1:
                list.getCountPatientsByDepartment("Ginecology");
                list.getCountPatientsByDepartment("Cardiology");
                list.getCountPatientsByDepartment("Traumatology");
                list.getCountPatientsByDepartment("Others");
                System.out.println("Patients counted by department:" + "\nGinecology: " + list.getCountPatientsByDepartment("Ginecology") + "\nCardiology: " + list.getCountPatientsByDepartment("Cardiology") + "\nTraumatology: " + list.getCountPatientsByDepartment("Traumatology") + "\nOthers: " + list.getCountPatientsByDepartment("Others"));
                break;
            //display the number of patients in each department by calling the getCountPatientsByDepartment method for each department
            case 2:
                System.out.println(list.getMaxUrgencyLevelPatient());
                break;//display the patient with the highest urgency level by calling the getMaxUrgencyLevelPatient method and printing the result to the console

            case 3:
                list.getPatientsWithAllergy();
                System.out.println("Number of patients with allergy: " + list.getPatientsWithAllergy());
                break;//get the number of patients with allergy by calling the getPatientsWithAllergy method and printing the result to the console

            case 4:
                list.getWomenWithDiabetes();
                System.out.println("Number of women with diabetes: " + list.getWomenWithDiabetes());
                break;//get the number of women with diabetes by calling the getWomenWithDiabetes method and printing the result to the console

            case 5:
                System.out.print("Enter the number of minutes: ");
                int minutes = scanner.nextInt();
                list.getPatientsWithMoreThanXMinutesSinceSymptoms((double) minutes);
                System.out.println("Number of patients with more than " + minutes + " minutes since symptoms: " + list.getPatientsWithMoreThanXMinutesSinceSymptoms((double) minutes));
                break;//display the number of patients with more than X minutes since symptoms by calling the getPatientsWithMoreThanXMinutesSinceSymptoms method and printing the result to the console

            case 6:
                serializationArchive serializer = new serializationArchive();
                String serFile = "src/archives/waitingRoom.dat";
                try {
                    serializer.saveList(list, serFile);
                    System.out.println("Waiting room saved successfully.");
                } catch (IOException e) {
                System.out.println("Error during saving: " + e.getMessage());
              }

                try {
                list = serializer.loadList(serFile);
               System.out.println("Waiting room loaded successfully.");
                } catch (IOException | ClassNotFoundException e) {
               System.out.println("Error during loading: " + e.getMessage());
                }
              break;//serialize and save the waiting room list to a binary file by calling the saveList method of the SerializationArchive class, and then load the list from the binary file by calling the loadList method of the SerializationArchive class, printing appropriate messages to the console for success or error


            case 7:
                System.out.print("Closing the program...");
                scanner.close();
                break;//exit the program
        
            default:
                System.out.print("Invalid option. Please select a valid option.");
                break;//display an error message if the user selects an invalid option
        }

        System.out.print("How many points do you want to add to the urgency of all patients? ");
        double points = scanner.nextDouble(); //how many points do you want to add to the urgency of all patients in waiting
        list.addPointsToAllPatients(points);// call the addPointsToAllPatients method to add the specified points to the urgency level of all patients in the list
        System.out.println("Urgency level updated for all patients in waiting.");// display a message to the user indicating that the urgency level has been updated for all patients in the list
        
    } while (option != 7);//repeat the menu until the user selects the exit option

    
    }
}
