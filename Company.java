
public class Company extends User {

    private String jobRole;
    private double minimumCGPA;

    public Company(String id, String name,
                   String jobRole, double minimumCGPA) {

        super(id, name);

        this.jobRole = jobRole;
        this.minimumCGPA = minimumCGPA;
    }

    public String getJobRole() {
        return jobRole;
    }

    public double getMinimumCGPA() {
        return minimumCGPA;
    }

    @Override
    public void displayDetails() {

        System.out.println("\nCompany ID : " + getId());
        System.out.println("Company    : " + getName());
        System.out.println("Job Role   : " + jobRole);
        System.out.println("Min CGPA   : " + minimumCGPA);
    }
}
