package legalAndGeneral.complaintTool.Email;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmailController {

    @Autowired private EmailService emailService;

    @GetMapping("/email")
    public String testMail() {
        EmailDetails emailDetails = new EmailDetails();
        emailDetails.setRecipient("");
        emailDetails.setMsgBody("");
        emailDetails.setSubject("");
        emailService.sendSimpleMail(emailDetails);

        return "Done something";
    }

    @PostMapping("/sendMail")
    public String
    sendMail(@RequestBody EmailDetails details)
    {
        String status
                = emailService.sendSimpleMail(details);

        return status;
    }

    @PostMapping("/sendMailWithAttachment")
    public String sendMailWithAttachment(
            @RequestBody EmailDetails details)
    {
        String status
                = emailService.sendMailWithAttachment(details);

        return status;
    }
}
