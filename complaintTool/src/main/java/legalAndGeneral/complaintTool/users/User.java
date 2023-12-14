package legalAndGeneral.complaintTool.users;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class User {

    // Object used to map a db query of grabbing a users details based on complaint reference
    private String userName;
    private String realName;
    private String authority;
}
