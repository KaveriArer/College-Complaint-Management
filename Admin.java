public class Admin extends User {

    private String designation;

    public Admin(String name, String userId,
                 String password, String designation) {

        super(name, userId, password);
        this.designation = designation;
    }

    public String getDesignation() {
        return designation;
    }

    // Polymorphism: Method overriding
    @Override
    public void displayRole() {
        System.out.println("Welcome to Admin Dashboard");
    }

    public void manageComplaints() {
        System.out.println("Admin can manage student complaints.");
    }
}