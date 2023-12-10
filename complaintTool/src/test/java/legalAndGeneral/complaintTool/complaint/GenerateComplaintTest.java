package legalAndGeneral.complaintTool.complaint;

import legalAndGeneral.complaintTool.complaints.*;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@AutoConfigureMockMvc
public class GenerateComplaintTest {

    @Test
    public void shouldSetRegulatoryCorrectly() throws Exception{

        ComplaintCreatorListImpl complaintCreator = new ComplaintCreatorListImpl();

        // Given a new complaint has a regulatory FCA reason set as true (distress)...
        Complaint newComplaint = new Complaint(1L, "Matthew Murdock", "Matthew Murdock", "16665-ABP-001", "Franklin Nelson",
                "12/04/2023 15:45:54", "17/04/2023 15:45:54", "12/05/2023 15:45:54", "12/06/2023 15:45:54", "", "", "Brownstone",
                "66", "Hell's Kitchen NYC", "DD18 BJM", "66 Brownstone, Hell's Kitchen NYC", "07456893457", "Telephone",
                true, false, false, false, false,
                "You'd think accessibility for the blind would be a bare minimum these days.", "Kingpin blew my house up.", true);

        // When we check the FCA reason input...
        complaintCreator.setRegulatory(newComplaint);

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

        // When we check the FCA reason input...
        complaintCreator.setRegulatory(newComplaint);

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

        // When we check the policy holder input...
        complaintCreator.setEmptyPolicyHolder(newComplaint);

        // Then the policy holder should automatically be set to the complainant"s name.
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

        // When we check the comment input...
        complaintCreator.setEmptyAdditionalComments(newComplaint);

        // Then comment should be set to "N/A".
        assertEquals(newComplaint.getAdditionalComments(), "N/A");
    }

    @Test
    public void shouldCalculateDates() throws Exception{

        ComplaintCreatorListImpl complaintCreator = new ComplaintCreatorListImpl();

        // Given a new complaint was logged on 2023/04/12...
        Complaint newComplaint = new Complaint(1L, "Matthew Murdock", "Matthew Murdock", "16665-ABP-001", "Franklin Nelson",
                "2023-04-12","", "", "", "2023/04/16 10:34", "Unresolved.", "Brownstone", "66",
                "Hell\'s Kitchen NYC", "DD18 BJM", "66 Brownstone, Hell\'s Kitchen NYC", "07456893457", "Telephone",
                false, true, false, false, true,
                "You\'d think accessibility for the blind would be a bare minimum these days.",
                "Kingpin blew my house up.", false);

        // When the complaint's due dates are calculated...
        complaintCreator.calculateDates(newComplaint);

        assertEquals("2023-04-17", newComplaint.getFiveDayDue()); // Then the 5-Day Due Date should be 5 days later...
        assertEquals("2023-05-10", newComplaint.getFourWeekDue()); // And the 4-Week Due Date should be 4 weeks later...
        assertEquals("2023-06-07", newComplaint.getEightWeekDue()); // And the 8-Week Due Date should be 8 weeks later.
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

        // When the street, house number and city inputs are combined to create the complainantAddress...
        complaintCreator.addressCreator(newComplaint);

        // Then the complainant address should be stored as "21 Red Road, London".
        assertEquals(newComplaint.getComplainantAddress(), "21 Red Road, London");
    }
}
