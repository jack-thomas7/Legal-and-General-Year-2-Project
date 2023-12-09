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

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class SeperateTableTests {

    @Autowired
    private MockMvc mvc;

    @MockBean
    private ComplaintService complaintService;

    @MockBean
    private ComplaintProcessor complaintProcessor;

    public List<Complaint> generateTestComplaintList(){
        List<Complaint> complaints = new ArrayList<>();
        complaints.addAll(List.of(
                new Complaint(1L, "Matthew Murdock", "Matthew Murdock", "16665-ABP-001", "Franklin Nelson", "12/04/2023 15:45:54",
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
                        "31/10/2023 20:03:47", "05/11/2023 20:03:47", "31/11/2023 20:03:47", "31/12/2023 20:03:47",  "22/10/2023 20:03:47", "","Costume Shop",
                        "150", "Hell's Kitchen NYC", "GL89 7EZ", "150 Costume Shop, Hell's Kitchen NYC", "07986475936", "Webchat", true, true, false, false, true,
                        "I am being prosecuted for someone else's crimes!", "They all think I'm still bad.", true),

                new Complaint(4L, "Matthew MurC**k", "Matthew Murdock", "16665-ABP-001", "Franklin Nelson",
                        "12/04/2023 15:45:54", "17/04/2023 15:45:54", "12/05/2023 15:45:54", "12/06/2023 15:45:54", "16/04/2023 15:45:54", "29/07/2023 15:45:54", "Brownstone",
                        "66", "Hell's Kitchen NYC", "DD18 BJM", "66 Brownstone, Hell's Kitchen NYC", "07456893457", "Telephone", false, true, true, false, false,
                        "You'd think accessibility for the blind would be a bare minimum these days.", "Kingpin blew my house up.", true),

                new Complaint(5L, "Weather Wlenn", "Maxwell Glenn", "12745-DDF-002", "Karen Page",
                        "22/07/2023 11:27:33","27/07/2023 11:27:33", "22/08/2023 11:27:33", "22/09/2023 11:27:33", "02/07/2023 11:27:33", "", "High Balcony",
                        "12", "Central Park West NYC", "GI60 FGN", "12 High Balcony, Central Park West NYC", "07432343457", "Letter", true, false, false, false, false,
                        "The heads of my company keep trying to get me to sign away my rights. I know something suspicious is afoot!", "My fiance keeps running off.", true),

                new Complaint(6L, "Smelvin Potter", "Betsy Beatty", "34523-RGL-171", "Becky Blake",
                        "31/10/2023 20:03:47", "05/11/2023 20:03:47", "31/11/2023 20:03:47", "31/12/2023 20:03:47",  "22/10/2023 20:03:47", "", "Costume Shop",
                        "150", "Hell's Kitchen NYC", "GL89 7EZ", "150 Costume Shop, Hell's Kitchen NYC", "07986475936", "Webchat", true, true, false, false, false,
                        "I am being prosecuted for someone else's crimes!", "They all think I'm still bad.", true)

        ));
        return complaints;
    }
    @Test
    @WithMockUser(username = "Admin", password = "password", roles = "Admin")
    public void shouldHaveTwoTables() throws Exception {

        List<Complaint> testComplaints = generateTestComplaintList();

        // Given that the complaint service will return a list of complaints
        given(complaintService.getComplaints()).willReturn(
                testComplaints
        );

        // When the user navigates to the complaints page
        MvcResult result = mvc
                .perform(get("/complaints"))
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();

        // Then test to see if there are 2x tables both reg and non reg
        assertTrue(content.contains("<h1><a href=\"/complaints/regulatory\">Regulatory Complaints</a></h1>"));
        assertTrue(content.contains("<h1><a href=\"/complaints/nonRegulatory\">Non-Regulatory Complaints</a></h1>"));
    }

    @Test
    @WithMockUser(username = "Admin", password = "password", roles = "Admin")
    public void shouldOnlyHaveRegTable() throws Exception {

        List<Complaint> testComplaints = generateTestComplaintList();

        // Given that the complaint service will return a list of complaints
        given(complaintService.getComplaints()).willReturn(
                testComplaints
        );

        // When the user navigates to the regulatory complaints page
        MvcResult result = mvc
                .perform(get("/complaints/regulatory"))
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();

        // Then test to see if there is only 1x table (reg)
        assertTrue(content.contains("<h1>Regulatory Complaints</h1>"));
        assertFalse(content.contains("<h1>Non-Regulatory Complaints</h1>"));
    }

    @Test
    @WithMockUser(username = "Admin", password = "password", roles = "Admin")
    public void shouldOnlyHaveNonRegTable() throws Exception {

        List<Complaint> testComplaints = generateTestComplaintList();

        // Given that the complaint service will return a list of complaints
        given(complaintService.getComplaints()).willReturn(
                testComplaints
        );

        // When the user navigates to the non-regulatory complaints page
        MvcResult result = mvc
                .perform(get("/complaints/nonRegulatory"))
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();

        // Then test to see if there is only 1x table (non-reg)
        assertFalse(content.contains("<h1>Regulatory Complaints</h1>"));
        assertTrue(content.contains("<h1>Non-Regulatory Complaints</h1>"));
    }
}
