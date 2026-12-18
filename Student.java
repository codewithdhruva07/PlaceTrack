
interface EligibilityCheck {
    boolean checkEligibility(Company company);
}

class InvalidCGPAException extends Exception {

    public InvalidCGPAException(String message) {
        super(message);
    }
}

public class Student extends User implements EligibilityCheck {

    private String branch;
    private String phone;
    private Double cgpa;

    public Student(String id, String name, String branch,
                   String phone, double cgpa)
                   throws InvalidCGPAException {

        super(id, name);

        if (cgpa < 0 || cgpa > 10) {
            throw new InvalidCGPAException(
                "CGPA must be between 0 and 10."
            );
        }

        this.branch = branch;
        this.phone = phone;
        this.cgpa = cgpa;
    }

    // Overloaded constructor
    public Student(String id, String name, String branch,
                   double cgpa) throws InvalidCGPAException {

        this(id, name, branch, "Not provided", cgpa);
    }

    public String getBranch() {
        return branch;
    }

    public String getPhone() {
        return phone;
    }

    public double getCGPA() {
        return cgpa;
    }

    @Override
    public boolean checkEligibility(Company company) {
        return cgpa >= company.getMinimumCGPA();
    }

    @Override
    public void displayDetails() {

        System.out.println("\nStudent ID : " + getId());
        System.out.println("Name       : " + getName());
        System.out.println("Branch     : " + branch);
        System.out.println("Phone      : " + phone);
        System.out.println("CGPA       : " + cgpa);
    }
}
