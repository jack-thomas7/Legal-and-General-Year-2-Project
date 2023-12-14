package legalAndGeneral.complaintTool.login;

import com.structurizr.annotation.UsedByPerson;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@UsedByPerson(name = "Administrator")
@UsedByPerson(name = "Assessor | Tier 2")
@UsedByPerson(name = "Assessor | Tier 1")
@UsedByPerson(name = "Customer")
public class LoginController {

    @GetMapping("/login")
    public ModelAndView showLoginForm() {
        return new ModelAndView("/complaint/login");
    }

// Test code to make sure it logs in to the website
//    @PostMapping("/login")
//    public String login(String username, String password) {
//        String notFinalUsername = "username"; //for the time being this is the username amd password
//        String notFinalPassword = "password";
//
//        if (!username.equals(notFinalUsername) || !password.equals(notFinalPassword)) { //checks to see credentials match
//            return "redirect:/login"; //if they do not then they are redirected back to log in page
//        }
//
//        return "redirect:/home"; //otherwise they are taken to the home page
//    }


}
