
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        PlacementManager manager = new PlacementManager();

        int studentCount = 101;

        int choice = 0;

        do {

            System.out.println("\n==================================");
            System.out.println("          PLACETRACK");
            System.out.println("   CAMPUS PLACEMENT MANAGEMENT");
            System.out.println("==================================");

            System.out.println("1. Register Student");
            System.out.println("2. Display Students");
            System.out.println("3. View Available Companies");
            System.out.println("4. Check Eligibility");
            System.out.println("5. Apply for Job");
            System.out.println("6. View Application Status");
            System.out.println("7. Exit");

            System.out.print("\nEnter your choice: ");

            try {

                choice = Integer.parseInt(sc.nextLine());

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number.");
                continue;
            }

            switch (choice) {

                case 1:

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Branch: ");
                    String branch = sc.nextLine();

                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();

                    System.out.print("Enter CGPA: ");

                    try {

                        double cgpa = Double.parseDouble(
                            sc.nextLine()
                        );

                        String id = "S" + studentCount;

                        Student student = new Student(
                            id, name, branch, phone, cgpa
                        );

                        manager.registerStudent(student);

                        System.out.println(
                            "Your Student ID is: " + id
                        );

                        studentCount++;

                    } catch (NumberFormatException e) {

                        System.out.println(
                            "Invalid CGPA. Enter a numeric value."
                        );

                    } catch (InvalidCGPAException e) {

                        System.out.println(
                            "Error: " + e.getMessage()
                        );
                    }

                    break;

                case 2:

                    manager.displayStudents();
                    break;

                case 3:

                    manager.displayCompanies();
                    break;

                case 4:

                    System.out.print("Enter Student ID: ");
                    String checkStudent = sc.nextLine();

                    System.out.print("Enter Company ID: ");
                    String checkCompany = sc.nextLine();

                    manager.checkEligibility(
                        checkStudent, checkCompany
                    );

                    break;

                case 5:

                    System.out.print("Enter Student ID: ");
                    String applyStudent = sc.nextLine();

                    System.out.print("Enter Company ID: ");
                    String applyCompany = sc.nextLine();

                    manager.applyForJob(
                        applyStudent, applyCompany
                    );

                    break;

                case 6:

                    System.out.print("Enter Student ID: ");
                    String statusStudent = sc.nextLine();

                    manager.displayApplicationStatus(
                        statusStudent
                    );

                    break;

                case 7:

                    System.out.println(
                        "Thank you for using PlaceTrack!"
                    );

                    break;

                default:

                    System.out.println(
                        "Invalid choice. Please try again."
                    );
            }

        } while (choice != 7);

        sc.close();
    }
}
