package legalAndGeneral.complaintTool.users;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserComplaints {

    // Object used to map a db query to pull a username and complaint reference
    // Used to check if a complaint is already assigned to a user
    private String userName;
    private long complaintReference;

}
