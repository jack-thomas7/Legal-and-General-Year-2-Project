package legalAndGeneral.complaintTool.users;

import java.util.List;

public interface UserComplaintsRepository {
    List<CustomerComplaint> getCustomersComplaints(String customerUserName);
    List<CustomerComplaint> getCustomersComplaintsByReference(String customerUserName, Long findingReference);
    List<User> getAllCustomersByComplaintReference(Long complaintReference);
    String postUserNameToUser_Complaints(String userName, Long complaintReference);
    void deleteUserFromComplaints(String userName, Long complaintReference);

}
