package legalAndGeneral.complaintTool.complaints;


import legalAndGeneral.complaintTool.users.CustomerComplaint;
import legalAndGeneral.complaintTool.users.User;
import legalAndGeneral.complaintTool.users.UserComplaintsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class ComplaintCreatorListImpl implements ComplaintService, ComplaintProcessor {
    @Autowired
    private ComplaintRepository complaintRepository;

    @Autowired
    private UserComplaintsRepository userComplaintsRepository;

    public ComplaintCreatorListImpl(ComplaintRepository aComplaintRepository, UserComplaintsRepository aUserComplaintsRepository) {
        this.complaintRepository = aComplaintRepository;
        this.userComplaintsRepository = aUserComplaintsRepository;
    }

    private List<Complaint> complaints;

    // Sample data used to create complaint objects that allow us to test the functionality of the site separate from the database.
    public ComplaintCreatorListImpl() {
        complaints = new ArrayList<>();
        complaints.addAll(List.of(
                new Complaint(1L, "Matt Murdock", "Matthew Murdock", "16665-ABP-001", "Franklin Nelson", "12/04/2023 15:45:54",
                        "17/04/2023 15:45:54", "12/05/2023 15:45:54", "12/06/2023 15:45:54", "16/04/2023 15:45:54", "29/07/2023 15:45:54", "Brownstone", "66",
                        "Hell\'s Kitchen NYC", "DD18 BJM", "66 Brownstone, Hell\"s Kitchen NYC", "07456893457", "Telephone",
                        false, true, false, false, true,
                        "You\'d think accessibility for the blind would be a bare minimum these days.",
                        "Kingpin blew my house up.", true),

                new Complaint(2L, "Heather Glenn", "Maxwell Glenn", "12745-DDF-002", "Karen Page", "22/07/2023 11:27:33",
                        "27/07/2023 11:27:33", "22/08/2023 11:27:33", "22/09/2023 11:27:33", "02/07/2023 11:27:33", "", "High Balcony", "12",
                        "Central Park West NYC", "GI60 FGN", "12 High Balcony, Central Park West NYC", "07432343457", "Letter",
                        false, true, false, false, true,
                        "The heads of my company keep trying to get me to sign away my rights. I know something suspicious is afoot!",
                        "My fiance keeps running off.", true),

                new Complaint(3L, "Melvin Potter", "Betsy Beatty", "34523-RGL-171", "Becky Blake",
                        "31/10/2023 20:03:47", "05/11/2023 20:03:47", "31/11/2023 20:03:47", "31/12/2023 20:03:47", "31/12/2023 20:03:47", "", "Costume Shop",
                        "150", "Hell's Kitchen NYC", "GL89 7EZ", "150 Costume Shop, Hell's Kitchen NYC", "07986475936", "Webchat", true, true, false, false, true,
                        "I am being prosecuted for someone else's crimes!", "They all think I'm still bad.", true)

        ));
    }

    // Marks a complaint as regulatory if non-regulatory box is left un-ticked.
    public void setRegulatory(Complaint complaint) {
        if (complaint.getDissatisfaction() == false) {
            complaint.setIsRegulatory(true);
        }
    }

    // Sets policy holder name to the same as complainant name if it is left blank.
    public void setEmptyPolicyHolder(Complaint complaint) {
        if (complaint.getPolicyHolder() == "") {
            complaint.setPolicyHolder(complaint.getComplainantName());
        }
    }

    // Sets additional comment variable to "N/A" if none was given.
    public void setEmptyAdditionalComments(Complaint complaint) {
        if (complaint.getAdditionalComments() == "") {
            complaint.setAdditionalComments("N/A");
        }
    }

    // Combines the inputted street, house number and city into one address field.
    public void addressCreator(Complaint complaint) {
        complaint.setComplainantAddress(complaint.getHouseNumber() + " " + complaint.getStreet() + ", " + complaint.getCity());
    }

    // Calculates the due dates based on the original date the complaint was logged.
    public void calculateDates(Complaint complaint) {
        LocalDate dateLogged = LocalDate.parse(complaint.getDateLogged());
        complaint.setFiveDayDue(dateLogged.plusDays(5).toString());
        complaint.setFourWeekDue(dateLogged.plusDays(28).toString());
        complaint.setEightWeekDue(dateLogged.plusDays(56).toString());
    }

    public List<Complaint> getComplaints() {
        return complaintRepository.getComplaints();
    }

    // Gets a complaint based on its reference number.
    public Complaint getComplaint(Long reference) {
        return complaintRepository.getComplaint(reference);
    }

    // Code gives new complaints the highest reference number as well as setting other variable values that the user does not give in the form.
    public void submitComplaint(Complaint complaint) {
        // Gets the highest reference number currently in the database and sets it 1 higher for the new complaint.
        complaint.setComplaintReference(getHighestReference().longValue() + 1);

        // Marks a complaint as regulatory if non-regulatory box is left un-ticked.
        setRegulatory(complaint);

        // Sets policy holder name to the same as complainant name if it is left blank.
        setEmptyPolicyHolder(complaint);

        // Sets additional comment variable to "N/A" if none was given.
        setEmptyAdditionalComments(complaint);

        // Combines the inputted street, house number and city into one address field.
        addressCreator(complaint);

        // Calculates the due dates based on the original date the complaint was logged.
        calculateDates(complaint);

        complaintRepository.submitComplaint(complaint);
    }

    @Override
    public Complaint processComplaint(Complaint complaint) {
        submitComplaint(complaint);
        return complaint;
    }

    public void deleteComplaint(Long reference) {
        complaintRepository.deleteComplaint(reference);
    }

    public Integer getHighestReference() {
        return complaintRepository.getHighestReference();
    }

    public void closeComplaint(Long reference) {
        complaintRepository.closeComplaint(reference);
    }
    public void linkComplaints(Long reference, String policyNumber){complaintRepository.linkComplaints(reference, policyNumber);}

    public void updateComplaint(Complaint complaint) {
        // Find the existing complaint
        Complaint existingComplaint = complaint;
        System.out.print(existingComplaint);
        LocalDate dateLogged = LocalDate.parse(complaint.getDateLogged());
        boolean Regulatory = false;
        if(complaint.getDissatisfaction() == false){Regulatory = true;};

        if (existingComplaint != null) {
            existingComplaint.setComplaintReference(complaint.getComplaintReference());
            existingComplaint.setComplainantName(complaint.getComplainantName());
            existingComplaint.setPolicyHolder(complaint.getPolicyHolder());
            existingComplaint.setPolicyNumber(complaint.getPolicyNumber());
            existingComplaint.setHandlerName(complaint.getHandlerName());
            existingComplaint.setDateLogged(complaint.getDateLogged());
            existingComplaint.setFiveDayDue(dateLogged.plusDays(5).toString());
            existingComplaint.setFourWeekDue(dateLogged.plusDays(28).toString());
            existingComplaint.setEightWeekDue(dateLogged.plusDays(56).toString());
            existingComplaint.setDateResolved(complaint.getDateResolved());
            existingComplaint.setPostcode(complaint.getPostcode());
            existingComplaint.setComplainantAddress(complaint.getComplainantAddress());
            existingComplaint.setTelephoneNumber(complaint.getTelephoneNumber());
            existingComplaint.setMethodLogged(complaint.getMethodLogged());
            existingComplaint.setDistress(complaint.getDistress());
            existingComplaint.setInconvenience(complaint.getInconvenience());
            existingComplaint.setFinancialLoss(complaint.getFinancialLoss());
            existingComplaint.setDissatisfaction(complaint.getDissatisfaction());
            existingComplaint.setIsRegulatory(Regulatory);
            existingComplaint.setFCA_Comment(complaint.getFCA_Comment());
            existingComplaint.setAdditionalComments(complaint.getAdditionalComments());
            existingComplaint.setIsOpen(complaint.getIsOpen());
            // Save the updated complaint
            complaintRepository.submitExistingComplaint(existingComplaint);
        }
    }

    public List<CustomerComplaint> getCustomersComplaints(String customerUserName) {
        return userComplaintsRepository.getCustomersComplaints(customerUserName);
    }

    public List<CustomerComplaint> getCustomersComplaintsByReference(String customerUserName, Long findingReference ) {
        return userComplaintsRepository.getCustomersComplaintsByReference(customerUserName, findingReference);
    }

    public List<User> getAllCustomersByComplaintReference(Long complaintReference) {
        return userComplaintsRepository.getAllCustomersByComplaintReference(complaintReference);
    }

    public String postUserNameToUser_Complaints(String userName, Long complaintReference){
        return userComplaintsRepository.postUserNameToUser_Complaints(userName, complaintReference);
    }

    public void deleteUserFromComplaints(String userName, Long complaintReference) {
        userComplaintsRepository.deleteUserFromComplaints(userName, complaintReference);
    }

    public List<Complaint> getLinkedComplaints(String policyNumber){
        return complaintRepository.getLinkedComplaints(policyNumber);

    }

    public String getOriginalPolicyNumber(Long reference){return complaintRepository.getOriginalPolicyNumber(reference);}
    public void unlinkComplaint(Long reference){complaintRepository.unlinkComplaint(reference);}
    public void storeOriginalPolicyNumber(Long reference){complaintRepository.storeOriginalPolicyNumber(reference);}
}

