package legalAndGeneral.complaintTool.complaint;

import legalAndGeneral.complaintTool.complaints.Complaint;
import legalAndGeneral.complaintTool.complaints.ComplaintProcessor;
import legalAndGeneral.complaintTool.complaints.ComplaintService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.setup.SharedHttpSessionConfigurer.sharedHttpSession;

@SpringBootTest
@AutoConfigureMockMvc
public class RepositoryTests {

    @Autowired
    ComplaintService complaintService;
    @Autowired
    private ComplaintProcessor complaintProcessor;

    @Autowired
    private MockMvc mvc;

    @Autowired
    private WebApplicationContext webApplicationContext;

    @BeforeEach
    public void setUp() {
        this.mvc = MockMvcBuilders
                .webAppContextSetup(this.webApplicationContext)
                .apply(sharedHttpSession())
                .build();
    }

    @Test
    @WithMockUser(username = "admin", roles = "Admin")
    public void shouldGetThreeComplaintsFromDatabase() throws Exception{
        // Given there are three complaints in the database...
        MvcResult result = mvc
                .perform(get("/complaints"))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        // When viewing the complaints page...
        String content = result.getResponse().getContentAsString();

        // Then all complainants' names should each appear with a link to their details page.
        assertTrue(content.contains("<td><a href=\"/complaints/1\">Matthew Murdock</a></td>"));
        assertTrue(content.contains("<td><a href=\"/complaints/2\">Heather Glenn</a></td>"));
        assertTrue(content.contains("<td><a href=\"/complaints/3\">Melvin Potter</a></td>"));
    }

    @Test
    @WithMockUser(username = "admin", roles = "Admin")
    public void shouldDeleteComplaintFromDatabase() throws Exception {
        // Given there are three complaints in the database...
        MvcResult given = mvc
                .perform(get("/complaints"))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        // When we delete the complaint with reference number 3...
        MvcResult when = mvc
                .perform(post("/complaints/3/delete"))
                .andReturn();

        // Then the third complain entry should no longer be present.
        MvcResult then = mvc
                .perform(get("/complaints"))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();
        String content = then.getResponse().getContentAsString();

        assertFalse(content.contains("<td><a href=\"/complaints/3\">Melvin Potter</a></td>"));
    }

    @Test
    @WithMockUser(username = "admin", roles = "Admin")
    public void shouldSubmitNewComplaintToDatabase() throws Exception {
        // Given a new complaint is submitted...
        complaintProcessor.processComplaint(new Complaint(4L, "Milla Donovan", "Matthew Murdock", "16665-ABP-001", "Jessica Jones",
                "2023-04-12", "17/04/2023 15:45:54", "12/05/2023 15:45:54", "12/06/2023 15:45:54", "", "", "Brownstone",
                "66", "Hell's Kitchen NYC", "DD18 BJM", "66 Brownstone, Hell's Kitchen NYC", "07456893457", "Telephone",
                true, false, false, false, true,
                "My boyfriend's girlfriends keep getting murdered.", "", true));

        // When there were 6 complaints in the database...
        List<Complaint> complaints = complaintService.getComplaints();

        // Then there should now be 7 complaints in the database...
        assertTrue(complaints.size() == 7);

        // And the new complainant's name should be displayed with a link to their details page.
        MvcResult result = mvc
                .perform(get("/complaints"))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();
        String content = result.getResponse().getContentAsString();
        assertTrue(content.contains("<td><a href=\"/complaints/7\">Milla Donovan</a></td>"));
    }

    @Test
    @WithMockUser(username = "admin", roles = "Admin")
    public void shouldViewComplaintBasedOnReference() throws Exception {
        // Given the url contains the reference number 1...
        MvcResult result = mvc
            .perform(get("/complaints/1"))
            .andDo(print())
            .andExpect(status().isOk())
            .andReturn();

        // When viewing the first complaint's details...
        String content = result.getResponse().getContentAsString();

        // Then the information for the first complaint should be displayed.
        assertTrue(content.contains("<td>Matthew Murdock</td>"));
        assertTrue(content.contains("<td>DD18 BJM</td>"));
        assertTrue(content.contains("<td>Kingpin blew my house up.</td>"));
    }

    @Test
    @WithMockUser(username = "admin", roles = "Admin")
    public void shouldCloseComplaint() throws Exception {
        // Given the complaint with the reference 2 is Open...
        MvcResult given = mvc
                .perform(get("/complaints/2"))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();
        String content1 = given.getResponse().getContentAsString();
        assertTrue(content1.contains("<th>Open?</th><td>true</td>"));
        assertTrue(content1.contains("<th>Date Resolved</th><td>Unresolved.</td>"));

        // When we close the complaint with reference number 2...
        MvcResult when = mvc
                .perform(get("/complaints/close/2"))
                .andReturn();

        // Then the complaint details page should display "Open?" as "false".
        // And "Date Resolved" should be the current date.
        String currentDate = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        MvcResult then = mvc
                .perform(get("/complaints/2"))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();
        String content2 = then.getResponse().getContentAsString();
        assertTrue(content2.contains("<th>Open?</th><td>false</td>"));
        assertTrue(content2.contains("<th>Date Resolved</th><td>" + currentDate + "</td>"));
    }

    @Test
    @WithMockUser(username = "admin", roles = "Admin")
    public void shouldReOpenComplaint() throws Exception {
        // Given the complaint with the reference 1 is Closed...
        MvcResult given = mvc
                .perform(get("/complaints/1"))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();
        String content1 = given.getResponse().getContentAsString();
        assertTrue(content1.contains("<th>Open?</th><td>false</td>"));

        // When we reopen the complaint with reference number 1...
        MvcResult when = mvc
                .perform(get("/complaints/close/1"))
                .andReturn();

        // Then the complaint details page should display "Open?" as "true".
        // And "Date Resolved" should be "Unresolved."
        MvcResult then = mvc
                .perform(get("/complaints/1"))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();
        String content2 = then.getResponse().getContentAsString();
        assertTrue(content2.contains("<th>Open?</th><td>true</td>"));
        assertTrue(content2.contains("<th>Date Resolved</th><td>Unresolved.</td>"));
    }

    @Test
    @WithMockUser(username = "admin", roles = "Admin")
    public void shouldLinkComplaint() throws Exception {
        // Given the complaint with the reference 1 has the policy number 16665-ABP-001...
        MvcResult given = mvc
                .perform(get("/complaints/1"))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();
        String content1 = given.getResponse().getContentAsString();
        assertTrue(content1.contains("<th>Policy Number</th><td>16665-ABP-001</td>"));
        // And the complaint with the reference 2 has the policy number 12745-DDF-002...
        MvcResult and = mvc
                .perform(get("/complaints/2"))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();
        String content2 = and.getResponse().getContentAsString();
        assertTrue(content2.contains("<th>Policy Number</th><td>12745-DDF-002</td>"));

        // When we link the first complaint with the second...
        complaintService.linkComplaints(2L, "16665-ABP-001");

        // Then the second complaint's policy number should be 16665-ABP-001.
        MvcResult then = mvc
                .perform(get("/complaints/2"))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();
        String content3 = then.getResponse().getContentAsString();
        assertTrue(content3.contains("<th>Policy Number</th><td>16665-ABP-001</td>"));
    }
}
