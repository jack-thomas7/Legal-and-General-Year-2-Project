package legalAndGeneral.complaintTool.complaints;

import legalAndGeneral.complaintTool.users.User;
import org.springframework.stereotype.Repository;

import java.util.List;

public interface ComplaintRepository {
    List<Complaint> getComplaints();
    Complaint getComplaint(Long reference);
    void submitComplaint(Complaint complaint);
    void deleteComplaint(Long reference);
    Integer getHighestReference();
    void closeComplaint(Long reference);
    List<CustomerComplaint> getCustomersComplaints(String customerUserName);
    List<CustomerComplaint> getCustomersComplaintsByReference(String customerUserName, Long findingReference);
    public List<User> getAllCustomersByComplaintReference(Long complaintReference);
    public String postUserNameToUser_Complaints(String userName, Long complaintReference);

}
