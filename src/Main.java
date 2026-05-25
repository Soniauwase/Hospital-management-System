import javax.naming.Name;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        boolean running = true;
        Scanner input = new Scanner(System.in);
        System.out.println("*********  HOSPITAL MANAGEMENT  ******** ");
        System.out.println("--------------------------------------------");


        System.out.println(" please choose your status:");
        System.out.println(" 1.Doctors");
        System.out.println(" 2.Pharmacist");
        System.out.println("3. receptionist");
        System.out.println(" 4.patient");
        System.out.println(" 5. exit");

        while (true) {

            String choices = input.next();

            switch (choices) {
                case "1":
                    List<Doctors> DOC = new ArrayList<>();
                    for (int i = 1; i <= 5; i++) {
                        System.out.println(" *************Doctors " + i + " details ****************** ");

                        System.out.println(" Doctor Name");
                        String DoctorName = input.next();
                        System.out.println(" doctor Id");
                        int doctorId = input.nextInt();
                        System.out.println(" appointment Number");
                        int appointmentNumber = input.nextInt();
                        Persons P1 = new Doctors("kubwimana",67,"doctor");
                        P1.appointmentScheduling();
                        P1.medicalHistoryTracking();

                    }
                case "2":
                    List<Pharmacist> pharma = new ArrayList<>();
                    for (int i = 1; i <= 5; i++) {
                        System.out.println(" Pharmacist " + i + " details");
                        System.out.println(" pharmacist Name");
                        String pharmacistName = input.next();
                        System.out.println("Pharmasist Id ");
                        int pharmasistId = input.nextInt();
                        System.out.println(" pharmacist role");
                        String pharmacistRole = input.next();
                        Persons P2 = new Pharmacist(pharmacistName,pharmasistId,pharmacistRole);
                        P2.billingoperation(0);


                    }
                case "3":
                    List<Patients> patients = new ArrayList<>();
                    for (int i = 1; i <= 5; i++) {
                        System.out.println(" Patient " + i + " details");

                        System.out.println("enter your name:");
                        String name = input.next();
                        System.out.println(" enter your id");
                        int id = input.nextInt();
                        System.out.println(" enter your appointment number");
                        int appointmentNumber = input.nextInt();
                        Persons P3 = new Patients(" kakuze", 3, " patient");
                        P3.display();
                    }
                case "4":
                    List<Receptionists> receptionist = new ArrayList<>();
                    for (int i = 1; i <= 5; i++) {
                        System.out.println(" Receptionist " + i + " details");
                        System.out.println("enter your names");
                        String name = input.next();
                        System.out.println(" enter pending services");
                        String service = input.next();
                        Persons P4 = new Receptionists(" kamundu", 45, "receptionist");
                        P4.patientRegistration();
                        P4.emergencyCaseHandling();
                    }
                case "5":
                    System.out.println("  are you satisfied with the service? if not  reach us out on :4040 free line, THankyou!");
                    }
                     running= false;








//Persons P1= new Doctors("Mukankusi jeanne",2678,"Surgeon");
//P1.display();
//P1.appointmentScheduling();


                    }
            }
        }

