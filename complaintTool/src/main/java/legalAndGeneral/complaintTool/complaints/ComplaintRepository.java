package legalAndGeneral.complaintTool.complaints;

import legalAndGeneral.complaintTool.users.CustomerComplaint;
import legalAndGeneral.complaintTool.users.User;

import java.util.List;

public interface ComplaintRepository {
    List<Complaint> getComplaints();
    Complaint getComplaint(Long reference);
    void submitComplaint(Complaint complaint);
    void deleteComplaint(Long reference);
    Integer getHighestReference();
    void submitExistingComplaint(Complaint existingComplaint);
    void closeComplaint(Long reference);
    void linkComplaints(Long reference, String policyNumber);
    List<Complaint> getLinkedComplaints(String policyNumber);
    void storeOriginalPolicyNumber(Long reference);
    String getOriginalPolicyNumber(Long reference);
    void unlinkComplaint(Long reference);
}
