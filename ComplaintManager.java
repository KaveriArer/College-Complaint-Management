import java.util.ArrayList;

public class ComplaintManager implements Manageable {

    private ArrayList<Complaint> complaints =
            new ArrayList<>();

    @Override
    public void addComplaint(Complaint complaint) {
        complaints.add(complaint);
        System.out.println("Complaint submitted successfully!");
        System.out.println("Complaint ID: "
                + complaint.getComplaintId());
    }

    @Override
    public void viewAllComplaints() {

        if (complaints.isEmpty()) {
            System.out.println("No complaints available.");
            return;
        }

        for (Complaint complaint : complaints) {
            complaint.displayComplaint();
            System.out.println("----------------------");
        }
    }

    @Override
    public void searchComplaint(int complaintId) {

        for (Complaint complaint : complaints) {

            if (complaint.getComplaintId() == complaintId) {
                complaint.displayComplaint();
                return;
            }
        }

        System.out.println("Complaint not found!");
    }

    @Override
    public void updateComplaint(int complaintId,
                               String status,
                               String remark) {

        for (Complaint complaint : complaints) {

            if (complaint.getComplaintId() == complaintId) {

                complaint.setStatus(status);
                complaint.setRemark(remark);

                System.out.println(
                    "Complaint updated successfully!");
                return;
            }
        }

        System.out.println("Complaint ID not found!");
    }
}