package legalAndGeneral.complaintTool.login;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class LoginController {

    @GetMapping("/login")
    public ModelAndView showLoginForm() {
        ModelAndView login = new ModelAndView("/complaint/login");
        return login;
    }

    @PostMapping("/login")
    public String login(String username, String password) {
        String dummyUsername = "username";
        String dummyPassword = "password";

        System.out.println("Username: " + username);
        System.out.println("Password: " + password);

        if (!username.equals(dummyUsername) || !password.equals(dummyPassword)) {
            return "redirect:/login";
        }

        return "redirect:/success";
    }

    @GetMapping("/success")
    public ModelAndView showSuccessPage() {
        ModelAndView success = new ModelAndView("/complaint/success");
        return success;
    }
}
