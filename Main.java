import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ComplaintDAO dao = new ComplaintDAO();

        while (true) {

            System.out.println("\n===== COLLEGE COMPLAINT MANAGEMENT SYSTEM =====");
            System.out.println("1. Register Complaint");
            System.out.println("2. View All Complaints");
            System.out.println("3. Search Complaint");
            System.out.println("4. Update Complaint Status");
            System.out.println("5. Exit");
            System.out.println("6. Check Complaint Status");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Student ID: ");
                    String id = sc.nextLine();

                    System.out.print("Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Category: ");
                    String category = sc.nextLine();

                    System.out.print("Description: ");
                    String description = sc.nextLine();

                    if (dao.addComplaint(id, name, category, description)) {
                        System.out.println("Complaint Registered Successfully!");
                    } else {
                        System.out.println("Complaint Registration Failed!");
                    }
                    break;

                case 2:
                    dao.viewComplaints();
                    break;

                case 3:
                    System.out.print("Enter Complaint ID: ");
                    int searchId = sc.nextInt();
                    dao.searchComplaint(searchId);
                    break;

                case 4:
                    System.out.print("Enter Complaint ID: ");
                    int complaintId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Status: ");
                    String status = sc.nextLine();

                    if (dao.updateStatus(complaintId, status)) {
                        System.out.println("Status Updated Successfully!");
                    } else {
                        System.out.println("Complaint Not Found or Update Failed!");
                    }
                    break;

                case 5:
                    System.out.println("Thank you!");
                    sc.close();
                    
                    break;

                case 6:
                    System.out.print("Enter Complaint ID: ");
                    int cid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Student ID: ");
                    String sid = sc.nextLine();

                    dao.checkStudentStatus(cid, sid);
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}