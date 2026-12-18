
import java.util.ArrayList;

public class PlacementManager {

    private ArrayList<Student> students;
    private ArrayList<Company> companies;
    private ArrayList<Application> applications;

    public PlacementManager() {

        students = new ArrayList<>();
        companies = new ArrayList<>();
        applications = new ArrayList<>();

        // Sample companies
        companies.add(new Company(
            "C101", "Infosys", "Software Developer", 7.0));

        companies.add(new Company(
            "C102", "TCS", "System Engineer", 6.5));

        companies.add(new Company(
            "C103", "Wipro", "Project Engineer", 6.0));
    }

    // Register student
    public void registerStudent(Student student) {

        students.add(student);

        System.out.println(
            "Student registered successfully!"
        );
    }

    // Display students
    public void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No students registered.");
            return;
        }

        for (Student student : students) {

            User user = student;
            user.displayDetails();
        }
    }

    // Display companies
    public void displayCompanies() {

        for (Company company : companies) {
            company.displayDetails();
        }
    }

    // Find student by ID
    public Student findStudent(String id) {

        for (Student student : students) {

            if (student.getId().equalsIgnoreCase(id)) {
                return student;
            }
        }

        return null;
    }

    // Find company by ID
    public Company findCompany(String id) {

        for (Company company : companies) {

            if (company.getId().equalsIgnoreCase(id)) {
                return company;
            }
        }

        return null;
    }

    // Check eligibility
    public void checkEligibility(String studentId,
                                 String companyId) {

        Student student = findStudent(studentId);
        Company company = findCompany(companyId);

        if (student == null || company == null) {
            System.out.println("Invalid student or company ID.");
            return;
        }

        if (student.checkEligibility(company)) {

            System.out.println("Student is eligible!");

        } else {

            System.out.println("Student is not eligible.");

            System.out.println(
                "Required CGPA: " + company.getMinimumCGPA()
            );
        }
    }

    // Apply for job
    public void applyForJob(String studentId,
                            String companyId) {

        Student student = findStudent(studentId);
        Company company = findCompany(companyId);

        if (student == null || company == null) {
            System.out.println("Invalid student or company ID.");
            return;
        }

        if (!student.checkEligibility(company)) {
            System.out.println(
                "Application rejected: CGPA requirement not met."
            );
            return;
        }

        // Prevent duplicate applications
        for (Application application : applications) {

            if (application.student.getId()
                .equalsIgnoreCase(studentId)
                && application.company.getId()
                .equalsIgnoreCase(companyId)) {

                System.out.println(
                    "You have already applied for this company."
                );
                return;
            }
        }

        applications.add(new Application(
            student, company, ApplicationStatus.APPLIED
        ));

        System.out.println("Application submitted successfully!");

        // Multithreading demonstration
        Thread notification = new Thread(() -> {

            System.out.println(
                "Notification: Application recorded for "
                + company.getName()
            );
        });

        notification.start();

        try {
            notification.join();

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            System.out.println("Notification interrupted.");
        }
    }

    // Display application status
    public void displayApplicationStatus(String studentId) {

        boolean found = false;

        for (Application application : applications) {

            if (application.student.getId()
                .equalsIgnoreCase(studentId)) {

                System.out.println(
                    "Company: " + application.company.getName()
                );

                System.out.println(
                    "Role: " + application.company.getJobRole()
                );

                System.out.println(
                    "Status: " + application.status
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println("No applications found.");
        }
    }

    // Inner class
    private static class Application {

        Student student;
        Company company;
        ApplicationStatus status;

        Application(Student student, Company company,
                    ApplicationStatus status) {

            this.student = student;
            this.company = company;
            this.status = status;
        }
    }
}
