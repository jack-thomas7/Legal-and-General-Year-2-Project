package legalAndGeneral.complaintTool;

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

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class SecurityTests {

    @Autowired
    private MockMvc mvc;
    @MockBean
    private ComplaintService complaintService;

    // Do not remove this line. Even though it is not used, the test needs the complaint processor to pass.
    @MockBean
    private ComplaintProcessor complaintProcessor;

    @Test
    @WithMockUser(username = "Admin", password = "password", roles = "Admin")
    public void shouldEncodeOutput() throws Exception {

        // Given a complaint contains injected JavaScript (FCA_Comment)...
        Complaint complaint = new Complaint(1L, "Matthew Murdock", "Matthew Murdock", "16665-ABP-001", "Franklin Nelson",
                "2023-04-12 15:45", "2023-04-17", "", "", "", "", "Brownstone",
                "66", "Hell's Kitchen NYC", "DD18 BJM", "66 Brownstone, Hell's Kitchen NYC", "07456893457", "Telephone", false, true, true, false, true,
                "<script>alert(\'Hello\')</script>", "Kingpin blew my house up.", true);

        given(complaintService.getComplaint(1L)).willReturn(
                complaint
        );

        // When viewing the complaints page...
        MvcResult result = mvc
                .perform(get("/complaints/1"))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();

        // Then the sample complaint's FCA Comment should have the special characters encoded.
        assertTrue(content.contains("<td>&lt;script&gt;alert(&#39;Hello&#39;)&lt;/script&gt;</td>"));
    }
}
