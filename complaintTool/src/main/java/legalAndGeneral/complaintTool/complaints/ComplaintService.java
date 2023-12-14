package legalAndGeneral.complaintTool.complaints;

import com.structurizr.annotation.UsedByPerson;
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
    void linkComplaints(Long reference, String policyNumber);
    List<Complaint> getLinkedComplaints(String policyNumber);
    void storeOriginalPolicyNumber(Long reference);
    String getOriginalPolicyNumber(Long reference);
    void unlinkComplaint(Long reference);
}
