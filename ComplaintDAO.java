import java.sql.Connection;
import java.sql.PreparedStatement;

public class ComplaintDAO {

    public boolean addComplaint(
        String studentId,
        String studentName,
        String category,
        String description
    ) {
        String sql = "INSERT INTO complaints " +
            "(student_id, student_name, category, description) " +
            "VALUES (?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, studentId);
            ps.setString(2, studentName);
            ps.setString(3, category);
            ps.setString(4, description);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
    public void viewComplaints() {

    String sql = "SELECT * FROM complaints";

    try (Connection con = DatabaseConnection.getConnection();
         java.sql.Statement st = con.createStatement();
         java.sql.ResultSet rs = st.executeQuery(sql)) {

        while (rs.next()) {
            System.out.println("Complaint ID: " + rs.getInt("complaint_id"));
            System.out.println("Student Name: " + rs.getString("student_name"));
            System.out.println("Category: " + rs.getString("category"));
            System.out.println("Description: " + rs.getString("description"));
            System.out.println("Status: " + rs.getString("status"));
            System.out.println("-------------------------");
        }

    } catch (Exception e) {
        System.out.println(e.getMessage());
    }
}
public boolean updateStatus(int complaintId, String newStatus) {

    String sql = "UPDATE complaints SET status = ? WHERE complaint_id = ?";

    try (Connection con = DatabaseConnection.getConnection();
         java.sql.PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, newStatus);
        ps.setInt(2, complaintId);

        return ps.executeUpdate() > 0;

    } catch (Exception e) {
        System.out.println(e.getMessage());
        return false;
    }
}
public void searchComplaint(int complaintId) {

    String sql = "SELECT * FROM complaints WHERE complaint_id = ?";

    try (Connection con = DatabaseConnection.getConnection();
         java.sql.PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, complaintId);

        java.sql.ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("Complaint Found!");
            System.out.println("ID: " + rs.getInt("complaint_id"));
            System.out.println("Student: " + rs.getString("student_name"));
            System.out.println("Category: " + rs.getString("category"));
            System.out.println("Description: " + rs.getString("description"));
            System.out.println("Status: " + rs.getString("status"));
        } else {
            System.out.println("Complaint Not Found!");
        }

    } catch (Exception e) {
        System.out.println(e.getMessage());
    }
}
public void checkStudentStatus(int complaintId, String studentId) {

    String sql = "SELECT status FROM complaints " +
                 "WHERE complaint_id = ? AND student_id = ?";

    try (Connection con = DatabaseConnection.getConnection();
         java.sql.PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, complaintId);
        ps.setString(2, studentId);

        java.sql.ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("Latest Complaint Status: "
                    + rs.getString("status"));
        } else {
            System.out.println("Complaint not found!");
        }

    } catch (Exception e) {
        System.out.println(e.getMessage());
    }
}
}