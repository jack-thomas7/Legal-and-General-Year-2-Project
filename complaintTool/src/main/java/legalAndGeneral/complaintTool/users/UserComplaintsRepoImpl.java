package legalAndGeneral.complaintTool.users;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class UserComplaintsRepoImpl implements UserComplaintsRepository{


    // Repository used for grabbing all complaints associated with a user and showing it to them on /complaints
    // and other similar tasks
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

    // Used to map to the CustomerComplaint object, used for grabbing all complaints associated with a user and showing it to them on /complaints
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

    // Used for grabbing all users associated with a complaint
    private void setUsersByComplaintComplaintMapper(){
        usersByComplaintComplaintMapper = (rs, i) -> new User(
                rs.getString("userName"),
                rs.getString("realName"),
                rs.getString("authority")
        );
    }

    // Used to check if a user is already assigned to a complaint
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

    // Gets all customers that are attached to a complaint reference
    public List<User> getAllCustomersByComplaintReference(Long complaintReference){
        String sql = "SELECT users.username, users.realName, user_roles.authority FROM users INNER JOIN user_complaints_view ON users.username = user_complaints_view.username INNER JOIN user_roles on users.username = user_roles.username WHERE complaintReference = ?";
        // String sql = "select * from user_complaints_view where complaintReference = ?";
        return jdbc.query(sql, usersByComplaintComplaintMapper, complaintReference);
    }

    // Used for adding a new user to a complaint, checks if the user is already in the complaint, if the user exists, and if all passes then it adds them to the db
    public String postUserNameToUser_Complaints(String userName, Long complaintReference){
        String userIsAlreadyInComplaintsQuery = "select * from user_complaints where username = ? AND complaintReference = ?";
        String userExistsQuery = "select users.username, users.realName, user_roles.authority from users INNER JOIN user_roles ON users.username = user_roles.username where users.username = ?";

        if(!(jdbc.query(userIsAlreadyInComplaintsQuery, userIsAlreadyAssignedMapper, userName, complaintReference).isEmpty())){
            return "User is already linked to the complaint";
        } else if(jdbc.query(userExistsQuery, usersByComplaintComplaintMapper, userName).isEmpty()){
            return "User is not real";
        }
        String sql = "insert into user_complaints (username, complaintReference) values (?, ?)";
        jdbc.update(sql, userName, complaintReference);
        return "Success";
    }

    // Remove a user from a complaint
    public void deleteUserFromComplaints(String userName, Long complaintReference){
        String sql = "delete from user_complaints where username = ? AND complaintReference = ?";
        jdbc.update(sql, userName, complaintReference);
    }

}
