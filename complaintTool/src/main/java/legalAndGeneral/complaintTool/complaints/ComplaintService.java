package legalAndGeneral.complaintTool.complaints;

import java.util.List;

public interface ComplaintService {
    List<Complaint> getComplaints();
    Complaint getComplaint(Long complaintReference);
    void submitComplaint(Complaint complaint);
    // void updateComplaint(Long id, Complaint complaint);
    void deleteComplaint(Long reference);
}
