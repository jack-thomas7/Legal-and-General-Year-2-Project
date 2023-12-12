package legalAndGeneral.complaintTool.users;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class UserComplaintsRepoImpl implements UserComplaintsRepository{

    private JdbcTemplate jdbc;
    private RowMapper<CustomerComplaint> userComplaintMapper;
    private RowMapper<User> usersByComplaintComplaintMapper;
    private RowMapper<UserComplaints> userIsAlreadyAssignedMapper;

    public UserComplaintsRepoImpl(JdbcTemplate jdbc){
        this.jdbc = jdbc;
        setUserComplaintMapper();
        setUsersByComplaintComplaintMapper();
        setUserIsAlreadyAssignedMapper();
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

    private void setUserIsAlreadyAssignedMapper(){
        userIsAlreadyAssignedMapper = (rs, i) -> new UserComplaints(
                rs.getString("userName"),
                rs.getLong("complaintReference")
        );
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
        if(!(jdbc.query(userIsAlreadyInComplaintsQuery, userIsAlreadyAssignedMapper, userName, complaintReference).isEmpty())){
            return "User is already linked to the complaint";
        } else if(jdbc.query(userExistsQuery, usersByComplaintComplaintMapper, userName).isEmpty()){
            return "User is not real";
        }
        String sql = "insert into user_complaints (username, complaintReference) values (?, ?)";
        jdbc.update(sql, userName, complaintReference);
        return "Success";
    }

    public void deleteUserFromComplaints(String userName){
        String sql = "delete from user_complaints where username = ?";
        jdbc.update(sql, userName);
    }

}
