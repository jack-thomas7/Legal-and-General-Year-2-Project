package legalAndGeneral.complaintTool.users;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserComplaints {

    private String userName;
    private long complaintReference;

}
