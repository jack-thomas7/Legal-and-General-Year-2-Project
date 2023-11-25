package legalAndGeneral.complaintTool.complaint;

import legalAndGeneral.complaintTool.complaints.Complaint;
import legalAndGeneral.complaintTool.complaints.ComplaintCreatorListImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

import static legalAndGeneral.complaintTool.complaints.Complaint.addDays;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class GenerateComplaintTest {

    @Test
    public void shouldIncreaseReferenceNumberByOne() throws Exception{

        // Given the highest reference number is 3 (view sample data)...
        ComplaintCreatorListImpl complaintCreator = new ComplaintCreatorListImpl();

        // When we submit a new complaint...
        Complaint newComplaint = new Complaint(0L, "Melvin Potter", "Betsy Beatty", "34523-RGL-171", "Becky Blake",
                "31/10/2023 20:03:47", "05/11/2023 20:03:47", "31/11/2023 20:03:47", "31/12/2023 20:03:47",
                "Costume Shop, Hell's Kitchen NYC", "07986475936", "Webchat", true, true, false, false, true,
                "I am being prosecuted for someone else's crimes!", "They all think I'm still bad.", true);
        complaintCreator.submitComplaint(newComplaint);

        // Then the reference number of the new complaint should be 4.
        assertTrue(complaintCreator.getComplaint(4L ) == newComplaint);
    }

    @Test
    public void shouldSetRegulatoryCorrectly() throws Exception{

        ComplaintCreatorListImpl complaintCreator = new ComplaintCreatorListImpl();

        // Given a new complaint has a regulatory FCA reason set as true (distress)...
        Complaint newComplaint = new Complaint(0L, "Melvin Potter", "Betsy Beatty", "34523-RGL-171", "Becky Blake",
                "31/10/2023 20:03:47", "05/11/2023 20:03:47", "31/11/2023 20:03:47", "31/12/2023 20:03:47",
                "Costume Shop, Hell's Kitchen NYC", "07986475936", "Webchat", true, false, false, false, false,
                "I am being prosecuted for someone else's crimes!", "They all think I'm still bad.", true);

        // When we submit the new complaint...
        complaintCreator.submitComplaint(newComplaint);

        // Then isRegulatory should be changed from false to true.
        assertTrue(newComplaint.getIsRegulatory() == true);
    }

    @Test
    public void shouldSetNonRegulatoryCorrectly() throws Exception{

        ComplaintCreatorListImpl complaintCreator = new ComplaintCreatorListImpl();

        // Given a new complaint has a non-regulatory FCA reason set as true (dissatisfaction)...
        Complaint newComplaint = new Complaint(0L, "Melvin Potter", "Betsy Beatty", "34523-RGL-171", "Becky Blake",
                "31/10/2023 20:03:47", "05/11/2023 20:03:47", "31/11/2023 20:03:47", "31/12/2023 20:03:47",
                "Costume Shop, Hell's Kitchen NYC", "07986475936", "Webchat", false, false, false, true, false,
                "I am being prosecuted for someone else's crimes!", "They all think I'm still bad.", true);

        // When we submit the new complaint...
        complaintCreator.submitComplaint(newComplaint);

        // Then isRegulatory should remain false.
        assertTrue(newComplaint.getIsRegulatory() == false);
    }

    @Test
    public void shouldSetPolicyHolder() throws Exception{

        ComplaintCreatorListImpl complaintCreator = new ComplaintCreatorListImpl();

        // Given a policy holder is not inputted...
        Complaint newComplaint = new Complaint(0L, "Melvin Potter", "", "34523-RGL-171", "Becky Blake",
                "31/10/2023 20:03:47", "05/11/2023 20:03:47", "31/11/2023 20:03:47", "31/12/2023 20:03:47",
                "Costume Shop, Hell's Kitchen NYC", "07986475936", "Webchat", false, false, false, true, false,
                "I am being prosecuted for someone else's crimes!", "They all think I'm still bad.", true);

        // When we submit the new complaint...
        complaintCreator.submitComplaint(newComplaint);

        // Then the policy holder should automatically be set to the complainant's name.
        assertTrue(newComplaint.getPolicyHolder() == newComplaint.getComplainantName());
    }

    @Test
    public void shouldShowNotApplicable() throws Exception{

        ComplaintCreatorListImpl complaintCreator = new ComplaintCreatorListImpl();

        // Given a comment is not inputted...
        Complaint newComplaint = new Complaint(0L, "Melvin Potter", "Betsy Beatty", "34523-RGL-171", "Becky Blake",
                "31/10/2023 20:03:47", "05/11/2023 20:03:47", "31/11/2023 20:03:47", "31/12/2023 20:03:47",
                "Costume Shop, Hell's Kitchen NYC", "07986475936", "Webchat", false, false, false, true, false,
                "I am being prosecuted for someone else's crimes!", "", true);

        // When we submit the new complaint...
        complaintCreator.submitComplaint(newComplaint);

        // Then comment should be set to "N/A".
        assertTrue(newComplaint.getComments() == "N/A");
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
}
