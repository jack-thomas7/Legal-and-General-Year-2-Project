package legalAndGeneral.complaintTool;

import legalAndGeneral.complaintTool.searchApp.controller.searchController;
import legalAndGeneral.complaintTool.complaints.ComplaintService;
import legalAndGeneral.complaintTool.complaints.Complaint;
import legalAndGeneral.complaintTool.searchApp.searchForm;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.junit.jupiter.api.Assertions.assertTrue;


@WebMvcTest(searchController.class)
public class SearchTests {

    @Autowired
    private MockMvc Mvc;

    @MockBean
    private ComplaintService complaintService;

    @Test
    @WithMockUser(username = "Admin",password = "password", roles = "Admin")
    public void ShouldPerformSearchOnName() throws Exception {
        // Create a sample search form
        searchForm searchForm = new searchForm();
        searchForm.setName("John Doe");

        // Create a sample list of complaints
        List<Complaint> complaints = Arrays.asList(
                new Complaint(1L, "Matthew Murdock", "Matthew Murdock", "16665-ABP-001", "Franklin Nelson", "12/04/2023 15:45:54", "17/04/2023 15:45:54", "12/05/2023 15:45:54", "12/06/2023 15:45:54", "16/04/2023 15:45:54", "29/07/2023 15:45:54", "Brownstone", "66", "Hell's Kitchen NYC", "DD18 BJM", "66 Brownstone, Hell's Kitchen NYC", "07456893457", "Telephone", false, true, false, false, true, "You'd think accessibility for the blind would be a bare minimum these days.", "Kingpin blew my house up.", true));
                new Complaint(2L, "Jane Doe", "Policy Holder 2", "54321-XYZ-987", "Handler 2", "01/02/2023", "05/02/2023", "29/02/2023", "26/03/2023", "15/03/2023", "15/04/2023", "Street 2", "2", "City 2", "EF45 6GH", "Address 2", "07123456788", "Method 2", false, true, false, true, false, "FCA Comment 2", "Additional Comment 2", false);

        // Mock the behavior of the complaintService
        when(complaintService.getComplaints()).thenReturn(complaints);

        // Perform the search POST request with CSRF token
        MvcResult result = Mvc.perform(post("/search")
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                        .param("name", searchForm.getName())
                        .with(SecurityMockMvcRequestPostProcessors.csrf())) // Include CSRF token
                .andExpect(status().isOk()).andReturn();

        String content = result.getResponse().getContentAsString();


        // Complaint Reference
        assertTrue(content.contains("value="));

        // Complainant Name
        assertTrue(content.contains("value=\"Matthew Murdock\""));
        // Policy Number
        assertTrue(content.contains("value=\"16665-ABP-001\""));

    }
}



