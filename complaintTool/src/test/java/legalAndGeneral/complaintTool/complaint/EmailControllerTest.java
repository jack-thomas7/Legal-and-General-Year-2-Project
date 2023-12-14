package legalAndGeneral.complaintTool.complaint;

import legalAndGeneral.complaintTool.Email.EmailAddress;
import legalAndGeneral.complaintTool.Email.EmailController;
import legalAndGeneral.complaintTool.Email.EmailDetails;
import legalAndGeneral.complaintTool.Email.EmailService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.Mockito.when;

public class EmailControllerTest {

    @Mock
    private EmailService emailService;

    @InjectMocks
    private EmailController emailController;

    private MockMvc mockMvc;

    @Test
    public void testShowEmailForm() throws Exception {
        mockMvc = MockMvcBuilders.standaloneSetup(emailController).build();

        mockMvc.perform(MockMvcRequestBuilders.get("/emailForm"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.view().name("/complaint/emailForm"))
                .andExpect(MockMvcResultMatchers.model().attributeExists("emailAddress"));
    }

    @Test
    public void testSendMail() throws Exception {
        mockMvc = MockMvcBuilders.standaloneSetup(emailController).build();

        EmailAddress emailAddress = new EmailAddress();
        emailAddress.setVerificationEmail("test@example.com");

        when(emailService.sendSimpleMail(Mockito.any(EmailDetails.class))).thenReturn("SUCCESS");

        mockMvc.perform(MockMvcRequestBuilders.post("/submit-email")
                        .flashAttr("email", emailAddress))
                .andExpect(MockMvcResultMatchers.status().is3xxRedirection())
                .andExpect(MockMvcResultMatchers.view().name("redirect:/home"));

    }
}
