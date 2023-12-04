package legalAndGeneral.complaintTool.complaint;

import legalAndGeneral.complaintTool.complaints.Complaint;
import legalAndGeneral.complaintTool.complaints.ComplaintCreatorListImpl;
import legalAndGeneral.complaintTool.complaints.ComplaintRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static legalAndGeneral.complaintTool.complaints.Complaint.addDays;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class GenerateComplaintTest {

    @Test
    public void shouldIncreaseReferenceNumberByOne() throws Exception{

        // Given the highest reference number is 3 (view sample data)...
        ComplaintCreatorListImpl complaintCreator = new ComplaintCreatorListImpl();

        // When we submit a new complaint...
        Complaint newComplaint = new Complaint(0L, "Matthew Murdock", "Matthew Murdock", "16665-ABP-001", "Franklin Nelson",
                "12/04/2023 15:45:54", "17/04/2023 15:45:54", "12/05/2023 15:45:54", "12/06/2023 15:45:54", "", "", "Brownstone",
                "66", "Hell's Kitchen NYC", "DD18 BJM", "66 Brownstone, Hell's Kitchen NYC", "07456893457", "Telephone",
                false, true, true, false, true,
                "You'd think accessibility for the blind would be a bare minimum these days.", "Kingpin blew my house up.", true);
        complaintCreator.submitComplaint(newComplaint);

        // Then the reference number of the new complaint should be 4.
        assertEquals(complaintCreator.getComplaint(4L ), newComplaint);
    }

    @Test
    public void shouldSetRegulatoryCorrectly() throws Exception{

        ComplaintCreatorListImpl complaintCreator = new ComplaintCreatorListImpl();

        // Given a new complaint has a regulatory FCA reason set as true (distress)...
        Complaint newComplaint = new Complaint(1L, "Matthew Murdock", "Matthew Murdock", "16665-ABP-001", "Franklin Nelson",
                "12/04/2023 15:45:54", "17/04/2023 15:45:54", "12/05/2023 15:45:54", "12/06/2023 15:45:54", "", "", "Brownstone",
                "66", "Hell's Kitchen NYC", "DD18 BJM", "66 Brownstone, Hell's Kitchen NYC", "07456893457", "Telephone",
                true, false, false, false, false,
                "You'd think accessibility for the blind would be a bare minimum these days.", "Kingpin blew my house up.", true);

        // When we submit the new complaint...
        complaintCreator.submitComplaint(newComplaint);

        // Then isRegulatory should be changed from false to true.
        assertEquals(newComplaint.getIsRegulatory(), true);
    }

    @Test
    public void shouldSetNonRegulatoryCorrectly() throws Exception{

        ComplaintCreatorListImpl complaintCreator = new ComplaintCreatorListImpl();

        // Given a new complaint has a non-regulatory FCA reason set as true (dissatisfaction)...
        Complaint newComplaint = new Complaint(0L, "Matthew Murdock", "Matthew Murdock", "16665-ABP-001", "Franklin Nelson",
                "12/04/2023 15:45:54", "17/04/2023 15:45:54", "12/05/2023 15:45:54", "12/06/2023 15:45:54", "", "", "Brownstone",
                "66", "Hell's Kitchen NYC", "DD18 BJM", "66 Brownstone, Hell's Kitchen NYC", "07456893457", "Telephone",
                false, false, false, true, false,
                "You'd think accessibility for the blind would be a bare minimum these days.", "Kingpin blew my house up.", true);

        // When we submit the new complaint...
        complaintCreator.submitComplaint(newComplaint);

        // Then isRegulatory should remain false.
        assertEquals(newComplaint.getIsRegulatory(), false);
    }

    @Test
    public void shouldSetPolicyHolder() throws Exception{

        ComplaintCreatorListImpl complaintCreator = new ComplaintCreatorListImpl();

        // Given a policy holder is not inputted...
        Complaint newComplaint = new Complaint(0L, "Matthew Murdock", "", "16665-ABP-001", "Franklin Nelson",
                "12/04/2023 15:45:54", "17/04/2023 15:45:54", "12/05/2023 15:45:54", "12/06/2023 15:45:54", "", "", "Brownstone",
                "66", "Hell's Kitchen NYC", "DD18 BJM", "66 Brownstone, Hell's Kitchen NYC", "07456893457", "Telephone",
                false, true, true, false, true,
                "You'd think accessibility for the blind would be a bare minimum these days.", "Kingpin blew my house up.", true);

        // When we submit the new complaint...
        complaintCreator.submitComplaint(newComplaint);

        // Then the policy holder should automatically be set to the complainant's name.
        assertEquals(newComplaint.getPolicyHolder(), newComplaint.getComplainantName());
    }

    @Test
    public void shouldShowNotApplicable() throws Exception{

        ComplaintCreatorListImpl complaintCreator = new ComplaintCreatorListImpl();

        // Given a comment is not inputted...
        Complaint newComplaint = new Complaint(0L, "Matthew Murdock", "Mathew Murdock", "16665-ABP-001", "Franklin Nelson",
                "12/04/2023 15:45:54", "17/04/2023 15:45:54", "12/05/2023 15:45:54", "12/06/2023 15:45:54", "", "", "Brownstone",
                "66", "Hell's Kitchen NYC", "DD18 BJM", "66 Brownstone, Hell's Kitchen NYC", "07456893457", "Telephone",
                false, true, false, false, true,
                "You'd think accessibility for the blind would be a bare minimum these days.", "", true);

        // When we submit the new complaint...
        complaintCreator.submitComplaint(newComplaint);

        // Then comment should be set to "N/A".
        assertEquals(newComplaint.getAdditionalComments(), "N/A");
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 7, 14, 31, 66, 100})
    public void shouldAddCorrectNumberOfDays(Integer days) throws Exception{

        // Given the current date time is captured...
        String dateNow = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));

        // When we use the addDays method to capture the date x days from now...
        String newDate = addDays(days);

        // Then the new date should equal the date x days from now...
        assertEquals(newDate, LocalDateTime.now().plusDays(days).format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));
    }

    @Test
    public void shouldCreateAddressCorrectly() throws Exception{

        ComplaintCreatorListImpl complaintCreator = new ComplaintCreatorListImpl();

        // Given a complaint has a street name "Red Road"...
        // And a house number of "21"...
        // And a city "London"...
        Complaint newComplaint = new Complaint(4L, "Matthew Murdock", "Mathew Murdock", "16665-ABP-001", "Franklin Nelson",
                "12/04/2023 15:45:54", "17/04/2023 15:45:54", "12/05/2023 15:45:54", "12/06/2023 15:45:54", "", "", "Red Road",
                "21", "London", "DD18 BJM", "", "07456893457", "Telephone",
                false, true, false, false, true,
                "You'd think accessibility for the blind would be a bare minimum these days.", "", true);

        // When the complaint is submitted...
        complaintCreator.submitComplaint(newComplaint);

        // Then the complainant address should be stored as "21 Red Road, London".
        assertEquals(newComplaint.getComplainantAddress(), "21 Red Road, London");
    }
}
