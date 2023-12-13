package legalAndGeneral.complaintTool.complaint;

import legalAndGeneral.complaintTool.complaints.Complaint;
import legalAndGeneral.complaintTool.complaints.ComplaintCreatorListImpl;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;



@SpringBootTest
@AutoConfigureMockMvc
class EditComplaintTest {

    @Autowired
    private MockMvc mvc;

    @Test
    @WithMockUser(username = "Admin",password = "password", roles = "Admin")
    public void shouldShowEditForm() throws Exception {
        Complaint testComplaint = new Complaint(1L, "Matthew Murdock", "Matthew Murdock", "16665-ABP-001", "Franklin Nelson",
                "12/04/2023 15:45:54", "17/04/2023 15:45:54", "12/05/2023 15:45:54", "12/06/2023 15:45:54", "", "", "Brownstone",
                "66", "Hell's Kitchen NYC", "DD18 BJM", "66 Brownstone, Hell's Kitchen NYC", "07456893457", "Telephone",
                false, false, false, true, false,
                "You'd think accessibility for the blind would be a bare minimum these days.", "Kingpin blew my house up.", true);

        // Perform a GET request to the edit endpoint with the complaint reference
        MvcResult result = mvc
                .perform(get("/complaint/edit/" + testComplaint.getComplaintReference()))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();


        // Complaint Reference
        assertTrue(content.contains("<label for=\"complaintReference\">Complaint Reference:</label>"));
        assertTrue(content.contains("<input type=\"text\" class=\"form-control\" id=\"complaintReference\" th:field=\"*{complaintReference}\" readonly>"));

        // Complainant Name
        assertTrue(content.contains("<label for=\"complainantName\">Complainant Name:</label>"));
        assertTrue(content.contains("<input type=\"text\" class=\"form-control\" id=\"complainantName\" th:field=\"*{complainantName}\" required>"));

        // Policy Holder
        assertTrue(content.contains("<label for=\"policyHolder\">Policy Holder:</label>"));
        assertTrue(content.contains("<input type=\"text\" class=\"form-control\" id=\"policyHolder\" th:field=\"*{policyHolder}\">"));

        // Policy Number
        assertTrue(content.contains("<label for=\"policyNumber\">Policy Number:</label>"));
        assertTrue(content.contains("<input type=\"text\" class=\"form-control\" id=\"policyNumber\" th:field=\"*{policyNumber}\" required>"));

        // Handler Name
        assertTrue(content.contains("<label for=\"handlerName\">Handler Name:</label>"));
        assertTrue(content.contains("<input type=\"text\" class=\"form-control\" id=\"handlerName\" th:field=\"*{handlerName}\" required>"));

        // Date Logged
        assertTrue(content.contains("<label for=\"dateLogged\">Date Logged:</label>"));
        assertTrue(content.contains("<input type=\"text\" class=\"form-control\" id=\"dateLogged\" th:field=\"*{dateLogged}\" required>"));

        // Five-Day Due
        assertTrue(content.contains("<label for=\"fiveDayDue\">5-Day Acknowledgment Due Date:</label>"));
        assertTrue(content.contains("<input type=\"text\" class=\"form-control\" id=\"fiveDayDue\" th:field=\"*{fiveDayDue}\" required>"));

        // Four-Week Due
        assertTrue(content.contains("<label for=\"fourWeekDue\">4-Week Acknowledgment Due Date:</label>"));
        assertTrue(content.contains("<input type=\"text\" class=\"form-control\" id=\"fourWeekDue\" th:field=\"*{fourWeekDue}\" required>"));

        // Eight-Week Due
        assertTrue(content.contains("<label for=\"eightWeekDue\">8-Week Acknowledgment Due Date:</label>"));
        assertTrue(content.contains("<input type=\"text\" class=\"form-control\" id=\"eightWeekDue\" th:field=\"*{eightWeekDue}\" required>"));

        // Date Submitted
        assertTrue(content.contains("<label for=\"dateSubmitted\">Date Submitted:</label>"));
        assertTrue(content.contains("<input type=\"text\" class=\"form-control\" id=\"dateSubmitted\" th:field=\"*{dateSubmitted}\" required>"));

        // Date Resolved
        assertTrue(content.contains("<label for=\"DateResolved\">Date Resolved:</label>"));
        assertTrue(content.contains("<input type=\"text\" class=\"form-control\" id=\"dateResolved\" th:field=\"*{dateResolved}\" required>"));

        // Postcode
        assertTrue(content.contains("<label for=\"postcode\">Postcode:</label>"));
        assertTrue(content.contains("<input type=\"text\" class=\"form-control\" id=\"postcode\" th:field=\"*{postcode}\" required>"));

        // Complainant Address
        assertTrue(content.contains("<label for=\"complainantAddress\">Complainant Address:</label>"));
        assertTrue(content.contains("<input type=\"text\" class=\"form-control\" id=\"complainantAddress\" th:field=\"*{complainantAddress}\" required>"));

        // Telephone Number
        assertTrue(content.contains("<label for=\"telephoneNumber\">Telephone Number:</label>"));
        assertTrue(content.contains("<input type=\"text\" class=\"form-control\" id=\"telephoneNumber\" th:field=\"*{telephoneNumber}\" required>"));

        // FCA Reason - Distress
        assertTrue(content.contains("<label for=\"distress\">Distress:</label>"));
        assertTrue(content.contains("<input id=\"distress\" class=\"FCA_Reasons\" onchange=\"FCA_Boxes(this)\" name=\"distress\" th:field=\"*{distress}\" type=\"checkbox\" value=\"Distress\">"));

        // FCA Reason - Inconvenience
        assertTrue(content.contains("<label for=\"inconvenience\">Inconvenience:</label>"));
        assertTrue(content.contains("<input id=\"inconvenience\" class=\"FCA_Reasons\" onchange=\"FCA_Boxes(this)\" name=\"inconvenience\" th:field=\"*{inconvenience}\" type=\"checkbox\" value=\"Inconvenience\">"));

        // FCA Reason - Financial Loss
        assertTrue(content.contains("<label for=\"financialLoss\">Financial Loss:</label>"));
        assertTrue(content.contains("<input id=\"financialLoss\" class=\"FCA_Reasons\" onchange=\"FCA_Boxes(this)\" name=\"financialLoss\" th:field=\"*{financialLoss}\" type=\"checkbox\" value=\"Financial Loss\">"));

        // FCA Reason - Dissatisfaction
        assertTrue(content.contains("<label for=\"dissatisfaction\">Dissatisfaction:</label>"));
        assertTrue(content.contains("<input id=\"dissatisfaction\" class=\"FCA_Reasons\" onchange=\"FCA_Boxes(this)\" name=\"dissatisfaction\" th:field=\"*{dissatisfaction}\" type=\"checkbox\" value=\"Dissatisfaction\">"));

        // FCA Comment
        assertTrue(content.contains("<label for=\"FCA_Comment\">FCA Comment:</label>"));
        assertTrue(content.contains("<textarea class=\"form-control\" id=\"FCA_Comment\" th:field=\"*{FCA_Comment}\" rows=\"4\"></textarea>"));

        // Additional Comments
        assertTrue(content.contains("<label for=\"additionalComments\">Additional Comments:</label>"));
        assertTrue(content.contains("<textarea class=\"form-control\" id=\"additionalComments\" th:field=\"*{additionalComments}\" rows=\"4\"></textarea>"));

        // isOpen
        assertTrue(content.contains("<label for=\"isOpen\">Open:</label>"));
        assertTrue(content.contains("<input type=\"checkbox\" id=\"isOpen\" th:field=\"*{isOpen}\">"));

    }

    @Test
    void updateComplaint() {
    }
}