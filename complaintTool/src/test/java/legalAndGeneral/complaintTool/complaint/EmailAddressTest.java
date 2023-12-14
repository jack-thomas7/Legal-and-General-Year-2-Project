package legalAndGeneral.complaintTool.complaint;

import legalAndGeneral.complaintTool.Email.EmailAddress;
import legalAndGeneral.complaintTool.login.LoginController;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;

import static org.hibernate.validator.internal.util.Contracts.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.setup.MockMvcBuilders.standaloneSetup;


public class EmailAddressTest {

    @Test
    public void testSetAndGetVerificationEmail() {
        EmailAddress emailAddress = new EmailAddress();
        String expectedEmail = "test@example.com";

        emailAddress.setVerificationEmail(expectedEmail);
        assertEquals(expectedEmail, emailAddress.getVerificationEmail());
    }

    @Test
    public void testEquality() {
        EmailAddress emailAddress1 = new EmailAddress();
        EmailAddress emailAddress2 = new EmailAddress();

        // Two newly created instances should be equal
        assertEquals(emailAddress1, emailAddress2);

        // Change the verification email of one instance
        emailAddress1.setVerificationEmail("test1@example.com");

        // Instances with different verification emails should not be equal
        assertNotEquals(emailAddress1, emailAddress2);
    }

    @Test
    public void testHashCode() {
        EmailAddress emailAddress1 = new EmailAddress();
        EmailAddress emailAddress2 = new EmailAddress();

        // The hash code of equal instances should be the same
        assertEquals(emailAddress1.hashCode(), emailAddress2.hashCode());

        // Change the verification email of one instance
        emailAddress1.setVerificationEmail("test1@example.com");

        // The hash code of different instances should not be the same
        assertNotEquals(emailAddress1.hashCode(), emailAddress2.hashCode());
    }
}
