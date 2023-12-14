package legalAndGeneral.complaintTool.complaints;

import legalAndGeneral.complaintTool.users.CustomerComplaint;
import legalAndGeneral.complaintTool.users.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ComplaintService {
    List<Complaint> getComplaints();
    Complaint getComplaint(Long reference);
    void submitComplaint(Complaint complaint);
    // void updateComplaint(Long id, Complaint complaint);
    void deleteComplaint(Long reference);
    void closeComplaint(Long reference);
    void updateComplaint(Complaint complaint);
    List<CustomerComplaint> getCustomersComplaints(String customerUserName);
    List<CustomerComplaint> getCustomersComplaintsByReference(String customerUserName, Long findingReference);
    List<User> getAllCustomersByComplaintReference(Long complaintReference);
    String postUserNameToUser_Complaints(String userName, Long complaintReference);
    void deleteUserFromComplaints(String userName, Long complaintReference);
    void linkComplaints(Long reference, String policyNumber);
    List<Complaint> getLinkedComplaints(String policyNumber);
    void storeOriginalPolicyNumber(Long reference);
    String getOriginalPolicyNumber(Long reference);
    void unlinkComplaint(Long reference);
}
