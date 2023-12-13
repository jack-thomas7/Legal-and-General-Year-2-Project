package legalAndGeneral.complaintTool.login;

import legalAndGeneral.complaintTool.Security.LoginAuthentication;
import legalAndGeneral.complaintTool.Security.LoginAuthentication;
import org.h2.engine.Mode;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.ui.Model;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;



@Controller
public class LoginController {

    @Autowired
    private LoginAuthentication loginAuth;
    LoginController(LoginAuthentication loginAuth){this.loginAuth = loginAuth;}


    @GetMapping("/login")
    public ModelAndView showLoginForm() {
        ModelAndView login = new ModelAndView("/complaint/login"); //Opens up this page
        return login;
    }

    @GetMapping("/correctLogin")
   public ModelAndView resetLoginAttempts(){
        LoginAuthentication.resetAttempts();
        return new ModelAndView( "redirect:/home");
    }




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
