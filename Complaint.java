public class Complaint {

    private int complaintId;
    private String studentName;
    private String studentId;
    private String department;
    private String category;
    private String description;
    private String status;
    private String remark;

    public Complaint(int complaintId, String studentName,
                     String studentId, String department,
                     String category, String description) {

        this.complaintId = complaintId;
        this.studentName = studentName;
        this.studentId = studentId;
        this.department = department;
        this.category = category;
        this.description = description;

        this.status = "Pending";
        this.remark = "Waiting for admin response";
    }

    public int getComplaintId() {
        return complaintId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getDepartment() {
        return department;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }

    public String getRemark() {
        return remark;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public void displayComplaint() {
        System.out.println("\nComplaint ID: " + complaintId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Student ID: " + studentId);
        System.out.println("Department: " + department);
        System.out.println("Category: " + category);
        System.out.println("Description: " + description);
        System.out.println("Status: " + status);
        System.out.println("Admin Remark: " + remark);
    }
}