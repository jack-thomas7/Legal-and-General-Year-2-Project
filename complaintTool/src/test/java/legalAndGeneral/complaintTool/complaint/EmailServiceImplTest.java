package legalAndGeneral.complaintTool.complaint;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import legalAndGeneral.complaintTool.Email.EmailDetails;
import legalAndGeneral.complaintTool.Email.EmailServiceImpl;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.test.context.TestPropertySource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@SpringBootTest
@TestPropertySource(properties = {"spring.mail.username=test@example.com"})
public class EmailServiceImplTest {

    @Mock
    private JavaMailSender javaMailSender;

    @InjectMocks
    private EmailServiceImpl emailService;

    @Test
    public void testSendSimpleMail_Success() {
        EmailDetails details = new EmailDetails();
        details.setRecipient("recipient@example.com");
        details.setSubject("Test Subject");
        details.setMsgBody("Test Message");

        JavaMailSender mockedMailSender = Mockito.mock(JavaMailSender.class);
        Mockito.doNothing().when(mockedMailSender).send(any(SimpleMailMessage.class));


        String result = emailService.sendSimpleMail(details);

        assertEquals("Mail Sent Successfully...", result);
        verify(javaMailSender).send(any(SimpleMailMessage.class));
    }

    @Test
    public void testSendSimpleMail_Failure() {
        EmailDetails details = new EmailDetails();
        details.setRecipient("recipient@example.com");
        details.setSubject("Test Subject");
        details.setMsgBody("Test Message");

        Mockito.doThrow(new RuntimeException("Simulated error")).when(javaMailSender).send(any(SimpleMailMessage.class));

        String result = emailService.sendSimpleMail(details);

        assertEquals("Error while Sending Mail", result);
        verify(javaMailSender).send(any(SimpleMailMessage.class));
    }
}


