package legalAndGeneral.complaintTool;

import legalAndGeneral.complaintTool.login.LoginController;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.setup.MockMvcBuilders.standaloneSetup;


public class LoginTests {

    @Test
    public void testShowLoginForm() throws Exception {
        LoginController controller = new LoginController();
        MockMvc mockMvc = standaloneSetup(controller).build();

        mockMvc.perform(get("/login"))
                .andExpect(status().isOk())
                .andExpect(view().name("/complaint/login"));
    }


}
