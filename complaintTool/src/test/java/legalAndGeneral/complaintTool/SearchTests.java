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
    @WithMockUser(username = "Admin", roles = "Admin")
    public void ShouldPerformSearchOnName() throws Exception {
        // Create a sample search form
        searchForm searchForm = new searchForm();
        searchForm.setName("Matthew Murdock");

        // Create a sample list of complaints
        List<Complaint> complaints = Arrays.asList(
                new Complaint(1L, "Matthew Murdock", "Matthew Murdock", "16665-ABP-001", "Franklin Nelson", "12/04/2023 15:45:54", "17/04/2023 15:45:54", "12/05/2023 15:45:54", "12/06/2023 15:45:54", "16/04/2023 15:45:54", "29/07/2023 15:45:54", "Brownstone", "66", "Hell's Kitchen NYC", "DD18 BJM", "66 Brownstone, Hell's Kitchen NYC", "07456893457", "Telephone", false, true, false, false, true, "You'd think accessibility for the blind would be a bare minimum these days.", "Kingpin blew my house up.", true));


                new Complaint(2L, "Heather Glenn", "Maxwell Glenn", "12745-DDF-002", "Karen Page", "22/07/2023 11:27:33", "27/07/2023 11:27:33", "22/08/2023 11:27:33", "22/09/2023 11:27:33", "02/07/2023 11:27:33", "", "High Balcony", "12", "Central Park West NYC", "GI60 FGN", "12 High Balcony, Central Park West NYC", "07432343457", "Letter", false, true, false, false, true, "The heads of my company keep trying to get me to sign away my rights. I know something suspicious is afoot!", "My fiance keeps running off.", true);


        // Mock the behavior of the complaintService
        when(complaintService.getComplaints()).thenReturn(complaints);

        // Perform the search POST request with CSRF token
        MvcResult result = Mvc.perform(post("/search")
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                        .param("name", searchForm.getName())
                        .with(SecurityMockMvcRequestPostProcessors.csrf())) // Include CSRF token
                .andExpect(status().isOk()).andReturn();

        String content = result.getResponse().getContentAsString();

        // Complainant Reference
        assertTrue(content.contains("1"));
        // Complainant Name
        assertTrue(content.contains("Matthew Murdock"));
        // Policy Number
        assertTrue(content.contains("16665-ABP-001"));

    }

    @Test
    @WithMockUser(username = "Admin", roles = "Admin")
    public void ShouldPerformSearchOnReference() throws Exception {
        // Create a sample search form
        searchForm searchForm = new searchForm();
        searchForm.setReference(1L);

        // Create a sample list of complaints
        List<Complaint> complaints = Arrays.asList(
                new Complaint(1L, "Matthew Murdock", "Matthew Murdock", "16665-ABP-001", "Franklin Nelson", "12/04/2023 15:45:54", "17/04/2023 15:45:54", "12/05/2023 15:45:54", "12/06/2023 15:45:54", "16/04/2023 15:45:54", "29/07/2023 15:45:54", "Brownstone", "66", "Hell's Kitchen NYC", "DD18 BJM", "66 Brownstone, Hell's Kitchen NYC", "07456893457", "Telephone", false, true, false, false, true, "You'd think accessibility for the blind would be a bare minimum these days.", "Kingpin blew my house up.", true));
                new Complaint(2L, "Heather Glenn", "Maxwell Glenn", "12745-DDF-002", "Karen Page", "22/07/2023 11:27:33", "27/07/2023 11:27:33", "22/08/2023 11:27:33", "22/09/2023 11:27:33", "02/07/2023 11:27:33", "", "High Balcony", "12", "Central Park West NYC", "GI60 FGN", "12 High Balcony, Central Park West NYC", "07432343457", "Letter", false, true, false, false, true, "The heads of my company keep trying to get me to sign away my rights. I know something suspicious is afoot!", "My fiance keeps running off.", true);

        // Mock the behavior of the complaintService
        when(complaintService.getComplaints()).thenReturn(complaints);

        // Perform the search POST request with CSRF token
        MvcResult result = Mvc.perform(post("/search")
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                        .param("name", searchForm.getName())
                        .with(SecurityMockMvcRequestPostProcessors.csrf())) // Include CSRF token
                .andExpect(status().isOk()).andReturn();

        String content = result.getResponse().getContentAsString();

        // Complainant Reference
        assertTrue(content.contains("1"));
        // Complainant Name
        assertTrue(content.contains("Matthew Murdock"));
        // Policy Number
        assertTrue(content.contains("16665-ABP-001"));

    }

    @Test
    @WithMockUser(username = "Admin", roles = "Admin")
    public void ShouldPerformSearchOnPolicyNumber() throws Exception {
        // Create a sample search form
        searchForm searchForm = new searchForm();
        searchForm.setPolicyNumber("16665-ABP-001");

        // Create a sample list of complaints
        List<Complaint> complaints = Arrays.asList(
                new Complaint(1L, "Matthew Murdock", "Matthew Murdock", "16665-ABP-001", "Franklin Nelson", "12/04/2023 15:45:54", "17/04/2023 15:45:54", "12/05/2023 15:45:54", "12/06/2023 15:45:54", "16/04/2023 15:45:54", "29/07/2023 15:45:54", "Brownstone", "66", "Hell's Kitchen NYC", "DD18 BJM", "66 Brownstone, Hell's Kitchen NYC", "07456893457", "Telephone", false, true, false, false, true, "You'd think accessibility for the blind would be a bare minimum these days.", "Kingpin blew my house up.", true));
                new Complaint(2L, "Heather Glenn", "Maxwell Glenn", "12745-DDF-002", "Karen Page", "22/07/2023 11:27:33", "27/07/2023 11:27:33", "22/08/2023 11:27:33", "22/09/2023 11:27:33", "02/07/2023 11:27:33", "", "High Balcony", "12", "Central Park West NYC", "GI60 FGN", "12 High Balcony, Central Park West NYC", "07432343457", "Letter", false, true, false, false, true, "The heads of my company keep trying to get me to sign away my rights. I know something suspicious is afoot!", "My fiance keeps running off.", true);

        // Mock the behavior of the complaintService
        when(complaintService.getComplaints()).thenReturn(complaints);

        // Perform the search POST request with CSRF token
        MvcResult result = Mvc.perform(post("/search")
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                        .param("name", searchForm.getName())
                        .with(SecurityMockMvcRequestPostProcessors.csrf())) // Include CSRF token
                .andExpect(status().isOk()).andReturn();

        String content = result.getResponse().getContentAsString();

        // Complainant Reference
        assertTrue(content.contains("1"));
        // Complainant Name
        assertTrue(content.contains("Matthew Murdock"));
        // Policy Number
        assertTrue(content.contains("16665-ABP-001"));

    }

    @Test
    @WithMockUser(username = "Admin", roles = "Admin")
    public void ShouldPerformSearchOnPostcode() throws Exception {
        // Create a sample search form
        searchForm searchForm = new searchForm();
        searchForm.setPostcode("DD18 BJM");

        // Create a sample list of complaints
        List<Complaint> complaints = Arrays.asList(
                new Complaint(1L, "Matthew Murdock", "Matthew Murdock", "16665-ABP-001", "Franklin Nelson", "12/04/2023 15:45:54", "17/04/2023 15:45:54", "12/05/2023 15:45:54", "12/06/2023 15:45:54", "16/04/2023 15:45:54", "29/07/2023 15:45:54", "Brownstone", "66", "Hell's Kitchen NYC", "DD18 BJM", "66 Brownstone, Hell's Kitchen NYC", "07456893457", "Telephone", false, true, false, false, true, "You'd think accessibility for the blind would be a bare minimum these days.", "Kingpin blew my house up.", true));
        new Complaint(2L, "Heather Glenn", "Maxwell Glenn", "12745-DDF-002", "Karen Page", "22/07/2023 11:27:33", "27/07/2023 11:27:33", "22/08/2023 11:27:33", "22/09/2023 11:27:33", "02/07/2023 11:27:33", "", "High Balcony", "12", "Central Park West NYC", "GI60 FGN", "12 High Balcony, Central Park West NYC", "07432343457", "Letter", false, true, false, false, true, "The heads of my company keep trying to get me to sign away my rights. I know something suspicious is afoot!", "My fiance keeps running off.", true);

        // Mock the behavior of the complaintService
        when(complaintService.getComplaints()).thenReturn(complaints);

        // Perform the search POST request with CSRF token
        MvcResult result = Mvc.perform(post("/search")
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                        .param("name", searchForm.getName())
                        .with(SecurityMockMvcRequestPostProcessors.csrf())) // Include CSRF token
                .andExpect(status().isOk()).andReturn();

        String content = result.getResponse().getContentAsString();

        // Complainant Reference
        assertTrue(content.contains("1"));
        // Complainant Name
        assertTrue(content.contains("Matthew Murdock"));
        // Policy Number
        assertTrue(content.contains("16665-ABP-001"));

    }
}



