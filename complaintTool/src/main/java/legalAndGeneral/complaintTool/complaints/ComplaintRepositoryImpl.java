package legalAndGeneral.complaintTool.complaints;

import legalAndGeneral.complaintTool.users.User;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ComplaintRepositoryImpl implements ComplaintRepository{
    private JdbcTemplate jdbc;
    private RowMapper<Complaint> complaintMapper;
    private RowMapper<CustomerComplaint> userComplaintMapper;
    private RowMapper<User> usersByComplaintComplaintMapper;

    public ComplaintRepositoryImpl(JdbcTemplate jdbc){
        this.jdbc = jdbc;
        setComplaintMapper();
        setUserComplaintMapper();
        setUsersByComplaintComplaintMapper();
    }

    private void setComplaintMapper(){
        complaintMapper = (rs, i) -> new Complaint(
                rs.getLong("complaintReference"),
                rs.getString("complainantName"),
                rs.getString("policyHolder"),
                rs.getString("policyNumber"),
                rs.getString("handlerName"),
                rs.getString("dateLogged"),
                rs.getString("fiveDayDue"),
                rs.getString("fourWeekDue"),
                rs.getString("eightWeekDue"),
                rs.getString("dateSubmitted"),
                rs.getString("dateResolved"),
                rs.getString("street"),
                rs.getString("houseNumber"),
                rs.getString("city"),
                rs.getString("postcode"),
                rs.getString("complainantAddress"),
                rs.getString("telephoneNumber"),
                rs.getString("methodLogged"),
                rs.getBoolean("distress"),
                rs.getBoolean("inconvenience"),
                rs.getBoolean("financialLoss"),
                rs.getBoolean("dissatisfaction"),
                rs.getBoolean("isRegulatory"),
                rs.getString("FCA_Comment"),
                rs.getString("additionalComments"),
                rs.getBoolean("isOpen")
        );
    }

    private void setUserComplaintMapper(){
        userComplaintMapper = (rs, i) -> new CustomerComplaint(
                rs.getString("userName"),
                rs.getLong("complaintReference"),
                rs.getString("complainantName"),
                rs.getBoolean("distress"),
                rs.getBoolean("inconvenience"),
                rs.getBoolean("financialLoss"),
                rs.getBoolean("dissatisfaction"),
                rs.getBoolean("isOpen"),
                rs.getString("dateLogged")
        );
    }

    private void setUsersByComplaintComplaintMapper(){
        usersByComplaintComplaintMapper = (rs, i) -> new User(
                rs.getString("userName"),
                rs.getString("realName")
        );
    }

    public List<Complaint> getComplaints(){
        String sql ="select * from complaints";
        return jdbc.query(sql, complaintMapper);
    }

    public Complaint getComplaint(Long reference){
        String sql ="select * from complaints where complaintReference = ?";
        return jdbc.queryForObject(sql, complaintMapper, reference);
    }

    public Integer getHighestReference(){
        String sql = "select MAX(complaintReference) FROM complaints";
        return jdbc.queryForObject(sql, Integer.class);
    }

    public void submitComplaint(Complaint complaint){
        String complaintInsertSQL = "insert into complaints " +
                                    "(complainantName, policyHolder, policyNumber, handlerName, " +
                                    "dateLogged, fiveDayDue, fourWeekDue, eightWeekDue, dateSubmitted, " +
                                    "dateResolved, street, houseNumber, city, postcode, " +
                                    "complainantAddress, telephoneNumber, methodLogged, distress, " +
                                    "inconvenience, financialLoss, dissatisfaction, isRegulatory, " +
                                    "FCA_Comment, additionalComments, isOpen) " +
                                    " values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        jdbc.update(
                complaintInsertSQL,
                complaint.getComplainantName(),
                complaint.getPolicyHolder(),
                complaint.getPolicyNumber(),
                complaint.getHandlerName(),
                complaint.getDateLogged(),
                complaint.getFiveDayDue(),
                complaint.getFourWeekDue(),
                complaint.getEightWeekDue(),
                complaint.getDateSubmitted(),
                complaint.getDateResolved(),
                complaint.getStreet(),
                complaint.getHouseNumber(),
                complaint.getCity(),
                complaint.getPostcode(),
                complaint.getComplainantAddress(),
                complaint.getTelephoneNumber(),
                complaint.getMethodLogged(),
                complaint.getDistress(),
                complaint.getInconvenience(),
                complaint.getFinancialLoss(),
                complaint.getDissatisfaction(),
                complaint.getIsRegulatory(),
                complaint.getFCA_Comment(),
                complaint.getAdditionalComments(),
                complaint.getIsOpen()
        );
    }

    public void deleteComplaint(Long reference) {
        String sql1 = "delete from comments where complaintReference = ?"; // Must be deleted from comments table first due to foreign key issue.
        String sql2 = "delete from complaints where complaintReference = ?";
        jdbc.update(sql1, reference);
        jdbc.update(sql2, reference);
    }

    // Closes complaint if it is open and vice versa.
    public void closeComplaint(Long reference){
        String currentDate = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")); // Captures current date.
        String sqlClose = "UPDATE complaints SET isOpen = false WHERE complaintReference = ?"; // Sets isOpen false.
        String sqlResolve = "UPDATE complaints SET dateResolved = ? WHERE complaintReference = ?"; // Sets dateResolved to the current date.
        String sqlOpen = "UPDATE complaints SET isOpen = true WHERE complaintReference = ?"; // Sets isOpen true.
        String sqlUnresolved = "UPDATE complaints SET dateResolved = 'Unresolved.' WHERE complaintReference = ?"; // Marks dateResolved as unresolved.
        if(getComplaint(reference).getIsOpen()){
            jdbc.update(sqlClose, reference);
            jdbc.update(sqlResolve, currentDate, reference);
        }else{
            jdbc.update(sqlOpen, reference);
            jdbc.update(sqlUnresolved, reference);
        }
    }

    public void updateComplaint(Complaint complaint) {
        Complaint existingComplaint = getComplaint(complaint.getComplaintReference());

        if (existingComplaint != null) {
            existingComplaint.setComplainantName(complaint.getComplainantName());
            existingComplaint.setPolicyHolder(complaint.getPolicyHolder());


            // Save the updated complaint
            submitComplaint(existingComplaint);
        }
    }

    // Get the customers complaints as a whole list
    public List<CustomerComplaint> getCustomersComplaints(String customerUserName){
        String sql = "select * from user_complaints_view where username = ?";
        return jdbc.query(sql, userComplaintMapper, customerUserName);
    }

    // Overloaded method to get just get the complaint that matches the finding reference from a customer
    // Currently only used to see if the logged in user also is authenticated to view the complaint/{id} page
    public List<CustomerComplaint> getCustomersComplaintsByReference(String customerUserName, Long findingReference){
        String sql = "select * from user_complaints_view where username = ? AND complaintReference = ?";
        return jdbc.query(sql, userComplaintMapper, customerUserName, findingReference);
    }

    public List<User> getAllCustomersByComplaintReference(Long complaintReference){
        // need the sql to grab the user name and real name from the user_complaints_view
//        String sql ="select username, realName from users where username = (select username from user_complaints_view where complaintReference = ?)";

        String sql = "SELECT users.username, users.realName FROM users INNER JOIN user_complaints_view ON users.username = user_complaints_view.username WHERE complaintReference = ?";
        // String sql = "select * from user_complaints_view where complaintReference = ?";
        return jdbc.query(sql, usersByComplaintComplaintMapper, complaintReference);
    }

    public String postUserNameToUser_Complaints(String userName, Long complaintReference){
        String userIsAlreadyInComplaintsQuery = "select * from user_complaints where username = ? AND complaintReference = ?";
        String userExistsQuery = "select username, realName from users where username = ?";
        System.out.println("User name: " + userName + " Complaint Reference: " + complaintReference);
        if(!(jdbc.query(userIsAlreadyInComplaintsQuery, userComplaintMapper, userName, complaintReference).isEmpty())){
            return "User is already linked to the complaint";
        } else if(jdbc.query(userExistsQuery, usersByComplaintComplaintMapper, userName).isEmpty()){
            return "User is not real";
        }
        String sql = "insert into user_complaints (username, complaintReference) values (?, ?)";
        jdbc.update(sql, userName, complaintReference);
        return "Success";
    }

}
