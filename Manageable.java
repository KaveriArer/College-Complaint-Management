public interface Manageable {

    void addComplaint(Complaint complaint);

    void viewAllComplaints();

    void searchComplaint(int complaintId);

    void updateComplaint(int complaintId,
                         String status,
                         String remark);
}