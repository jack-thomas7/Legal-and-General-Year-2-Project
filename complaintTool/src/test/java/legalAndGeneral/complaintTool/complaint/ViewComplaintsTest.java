package legalAndGeneral.complaintTool.complaint;

import legalAndGeneral.complaintTool.complaints.Complaint;
import legalAndGeneral.complaintTool.complaints.ComplaintProcessor;
import legalAndGeneral.complaintTool.complaints.ComplaintService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class ViewComplaintsTest {
    @Autowired
    private MockMvc mvc;
    @MockBean
    private ComplaintService complaintService;

    // Do not remove this line. Even though it is not used, the test needs the complaint processor to pass.
    @MockBean
    private ComplaintProcessor complaintProcessor;

    @Test
    @WithMockUser(username = "Admin", password = "password", roles = "Admin")
    public void shouldGetOneComplaintWithSampleData() throws Exception{
        // Sample complaint.
        Complaint complaint = new Complaint(1L, "Matthew Murdock", "Matthew Murdock", "16665-ABP-001", "Franklin Nelson",
                "12/04/2023 15:45:54", "17/04/2023 15:45:54", "12/05/2023 15:45:54", "12/06/2023 15:45:54", "", "", "Brownstone",
                "66", "Hell's Kitchen NYC", "DD18 BJM", "66 Brownstone, Hell's Kitchen NYC", "07456893457", "Telephone", false, true, true, false, true,
                "You'd think accessibility for the blind would be a bare minimum these days.", "Kingpin blew my house up.", true);

        // Given the complaint list consists of the above sample complaint...
        given(complaintService.getComplaints()).willReturn(
                List.of(complaint)
        );

        // When viewing the complaints page...
        MvcResult result = mvc
                .perform(get("/complaints"))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();

        // Then the sample complainant's name should appear in the table with a link to the complaint with the ID 1.
        assertTrue(content.contains("<td><a href=\"/complaints/1\">Matthew Murdock</a></td>"));
    }

}
