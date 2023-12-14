package legalAndGeneral.complaintTool.complaint;

import legalAndGeneral.complaintTool.complaints.Complaint;
import legalAndGeneral.complaintTool.complaints.ComplaintCreatorListImpl;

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

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;



@SpringBootTest
@AutoConfigureMockMvc
class EditComplaintTest {

    @Autowired
    private MockMvc mvc;
    @MockBean
    private ComplaintService complaintService;

    @MockBean
    private ComplaintProcessor complaintProcessor;
    @Test
    @WithMockUser(username = "Admin",password = "password", roles = "Admin")
    public void shouldShowEditForm() throws Exception {
        Complaint testComplaint = new Complaint(1L, "Matthew Murdock", "Matthew Murdock", "16665-ABP-001", "Franklin Nelson",
                "2023-04-12 15:45", "", "", "", "", "", "Brownstone",
                "66", "Hell's Kitchen NYC", "DD18 BJM", "66 Brownstone, Hell's Kitchen NYC", "07456893457", "Telephone",
                false, false, false, true, false,
                "You'd think accessibility for the blind would be a bare minimum these days.", "Kingpin blew my house up.", true);

        // Given the complaint list consists of the above sample complaint...
        given(complaintService.getComplaint(1L)).willReturn(testComplaint);

        // Performs a GET request to the edit endpoint with the complaint reference
        MvcResult result = mvc
                .perform(get("/complaint/edit/" + testComplaint.getComplaintReference()))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();


        // Complaint Reference
        assertTrue(content.contains("value=\"1\""));

        // Complainant Name
        assertTrue(content.contains("value=\"Matthew Murdock\""));
        // Policy Number
        assertTrue(content.contains("value=\"16665-ABP-001\""));

    }
//
//    @Test
//    void updateComplaint() {
//    }
}