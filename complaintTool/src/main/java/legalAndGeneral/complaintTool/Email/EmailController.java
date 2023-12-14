package legalAndGeneral.complaintTool.Email;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

@RestController
public class EmailController {

    @Autowired private EmailService emailService;

    @GetMapping("/emailForm")
    public ModelAndView showEmailForm() {
        ModelAndView modelAndView = new ModelAndView("/complaint/emailForm");
        EmailAddress emailAddress = new EmailAddress();
        modelAndView.addObject("emailAddress",  emailAddress);
        return modelAndView;
    }

    @PostMapping("/submit-email")
    public ModelAndView sendMail(@ModelAttribute EmailAddress email) {
        ModelAndView modelAndView = new ModelAndView("redirect:/home");
        EmailDetails emailDetails = new EmailDetails();
        emailDetails.setRecipient(email.getVerificationEmail());
        emailDetails.setSubject("Complaint Received");
        emailDetails.setMsgBody("Thank you for submitting a complaint we will be back with you as soon as we can. Thank you for your patience.");

        String status = emailService.sendSimpleMail(emailDetails);
        return modelAndView;
    }


}

