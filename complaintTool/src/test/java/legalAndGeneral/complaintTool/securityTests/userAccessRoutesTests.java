package legalAndGeneral.complaintTool.securityTests;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.springframework.security.test.context.support.WithMockUser;


@SpringBootTest
@AutoConfigureMockMvc
public class userAccessRoutesTests {

    @Autowired
    private MockMvc mockMvc;

    // TEST DOESNT WORK UNTIL I FIGURE OUT HOW TO GET THE DOM AFTER JAVASCRIPT GETS ITS GRUBBY LITTLE HANDS ON IT
//    @Test
//    @WithMockUser(username = "AssessorT2", password = "password", roles = "AssessorT2")
//    public void deleteButtonShouldntExistTest() throws Exception {
//        MvcResult result =
//                mockMvc.perform(get("/complaints/1"))
//                .andDo(print())
//                .andExpect(status().isOk())
//                .andReturn();
//
//        String content = result.getResponse().getContentAsString();
//        assertFalse(content.contains("<input type=\"submit\" class=\"btn btn-primary\" value=\"Delete\">"));
//
//    }

    @Test
    public void unloggedInUserGetsRedirected() throws Exception {
        MvcResult result =
                mockMvc.perform(get("/complaints/1"))
                .andDo(print())
                .andExpect(status().is3xxRedirection())
                        .andReturn();
    }

    @Test
    @WithMockUser(username = "AssessorT2", password = "password", roles = "AssessorT2")
    public void AssessorT2CanAccessComplaintsList() throws Exception {
        MvcResult result =
                mockMvc.perform(get("/complaints"))
                        .andDo(print())
                        .andExpect(status().isOk())
                        .andReturn();
    }
}
