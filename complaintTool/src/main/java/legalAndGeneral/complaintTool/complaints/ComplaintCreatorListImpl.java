package legalAndGeneral.complaintTool.complaints;

import static javax.swing.JOptionPane.showMessageDialog;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ComplaintCreatorListImpl implements ComplaintService, ComplaintProcessor{
    private List<Complaint> complaints;

    // Sample data used to create complaint objects that allow us to test the functionality of the site before the database is set up.
    public ComplaintCreatorListImpl(){
        complaints = new ArrayList<>();
        complaints.addAll( List.of(
                new Complaint(1L, "Matthew Murdock", "Matthew Murdock", "16665-ABP-001", "Franklin Nelson",
                        "12/04/2023 15:45:54", "17/04/2023 15:45:54", "12/05/2023 15:45:54", "12/06/2023 15:45:54", "Brownstone",
                        "66", "Hell's Kitchen NYC", "DD18 BJM", "66 Brownstone, Hell's Kitchen NYC", "07456893457", "Telephone", false, true, true, false, true,
                        "You'd think accessibility for the blind would be a bare minimum these days.", "Kingpin blew my house up.", true),

                new Complaint(2L, "Heather Glenn", "Maxwell Glenn", "12745-DDF-002", "Karen Page",
                        "22/07/2023 11:27:33","27/07/2023 11:27:33", "22/08/2023 11:27:33", "22/09/2023 11:27:33", "High Balcony",
                        "12", "Central Park West NYC", "GI60 FGN", "12 High Balcony, Central Park West NYC", "07432343457", "Letter", true, false, false, false, true,
                        "The heads of my company keep trying to get me to sign away my rights. I know something suspicious is afoot!", "My fiance keeps running off.", true),

                new Complaint(3L, "Melvin Potter", "Betsy Beatty", "34523-RGL-171", "Becky Blake",
                        "31/10/2023 20:03:47", "05/11/2023 20:03:47", "31/11/2023 20:03:47", "31/12/2023 20:03:47", "Costume Shop",
                        "150", "Hell's Kitchen NYC", "GL89 7EZ", "150 Costume Shop, Hell's Kitchen NYC", "07986475936", "Webchat", true, true, false, false, true,
                        "I am being prosecuted for someone else's crimes!", "They all think I'm still bad.", true),

                new Complaint(4L, "Matthew MurC**k", "Matthew Murdock", "16665-ABP-001", "Franklin Nelson",
                        "12/04/2023 15:45:54", "17/04/2023 15:45:54", "12/05/2023 15:45:54", "12/06/2023 15:45:54", "Brownstone",
                        "66", "Hell's Kitchen NYC", "DD18 BJM", "66 Brownstone, Hell's Kitchen NYC", "07456893457", "Telephone", false, true, true, false, false,
                        "You'd think accessibility for the blind would be a bare minimum these days.", "Kingpin blew my house up.", true),

                new Complaint(5L, "Weather Wlenn", "Maxwell Glenn", "12745-DDF-002", "Karen Page",
                        "22/07/2023 11:27:33","27/07/2023 11:27:33", "22/08/2023 11:27:33", "22/09/2023 11:27:33", "High Balcony",
                        "12", "Central Park West NYC", "GI60 FGN", "12 High Balcony, Central Park West NYC", "07432343457", "Letter", true, false, false, false, false,
                        "The heads of my company keep trying to get me to sign away my rights. I know something suspicious is afoot!", "My fiance keeps running off.", true),

                new Complaint(6L, "Smelvin Potter", "Betsy Beatty", "34523-RGL-171", "Becky Blake",
                        "31/10/2023 20:03:47", "05/11/2023 20:03:47", "31/11/2023 20:03:47", "31/12/2023 20:03:47", "Costume Shop",
                        "150", "Hell's Kitchen NYC", "GL89 7EZ", "150 Costume Shop, Hell's Kitchen NYC", "07986475936", "Webchat", true, true, false, false, false,
                        "I am being prosecuted for someone else's crimes!", "They all think I'm still bad.", true)

        ));
    }

    public List<Complaint> getComplaints(){
        return complaints;
    }

    // Gets a complaint based on its reference number.
    public Complaint getComplaint(Long reference){
        return complaints.stream().filter(complaint ->
                complaint.getComplaintReference().equals(reference)).findFirst().orElse(null);
    }

    // Code gives new complaints the highest reference number as well as setting other variable values that the user does not give in the form.
    public void submitComplaint(Complaint complaint){
        Long maxReference =
                complaints.stream().mapToLong(Complaint::getComplaintReference).max().orElse(00000L);
        maxReference++;
        complaint.setComplaintReference(maxReference);
        complaints.add(complaint);

        // Marks a complaint as regulatory if non-regulatory box is left un-ticked.
        if (complaint.getDissatisfaction() == false){
            complaint.setIsRegulatory(true);
        }

        // Sets policy holder name to the same as complainant name if it is left blank.
        if (complaint.getPolicyHolder() == ""){
            complaint.setPolicyHolder(complaint.getComplainantName());
        }

        // Sets additional comment variable to "N/A" if none was given.
        if (complaint.getComments() == ""){
            complaint.setComments("N/A");
        }

        // Combines the inputted street, house number and city into one address field.
        complaint.setComplainantAddress(complaint.getHouseNumber() + " " + complaint.getStreet() + ", " + complaint.getCity());
    }

    @Override
    public Complaint processComplaint(Complaint complaint) {
        // Will need to update code to save complaint to database.
        submitComplaint(complaint);
        return complaint;
    }

    public void deleteComplaint(Long reference){
        complaints.removeIf(complaint -> complaint.getComplaintReference().equals(reference));
    }

}
