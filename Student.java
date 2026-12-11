public class Student extends User {

    private String department;

    public Student(String name, String userId,
                   String password, String department) {

        super(name, userId, password);
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    // Polymorphism: Method overriding
    @Override
    public void displayRole() {
        System.out.println("Welcome to Student Portal");
    }

    public void submitComplaint() {
        System.out.println("Student can submit a complaint.");
    }
}