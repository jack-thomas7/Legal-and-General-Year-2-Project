package legalAndGeneral.complaintTool.userTests;

import legalAndGeneral.complaintTool.complaints.ComplaintService;
import legalAndGeneral.complaintTool.users.UserComplaintsRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.assertj.core.api.BDDAssumptions.given;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class userViewTests {

    @Autowired
    private MockMvc mvc;
    @Autowired
    private ComplaintService complaintService;;

    @Test
    @WithMockUser(username = "Admin", password = "password", roles = "Admin")
    public void addNewUserToComplainantTest() throws Exception{

        // Given we post a user to a complaint...
        complaintService.postUserNameToUser_Complaints("MurdockM", 6L);

        // When viewing the complaints users page...
        MvcResult result = mvc
                .perform(get("/complaints/6/users"))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();

        // Then the new added complainant should be visible
        assertTrue(content.contains("MurdockM"));

    }

    @Test
    @WithMockUser(username = "Admin", password = "password", roles = "Admin")
    public void removeUserFromComplainantTest() throws Exception{

        // Given we remove a user from a complaint...
        complaintService.deleteUserFromComplaints("MurdockM", 1L);

        // When viewing the complaints linked users page...
        MvcResult result = mvc
                .perform(get("/complaints/1/users"))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();

        // Then the new removed complainant should not be present
        assertFalse(content.contains("MurdockM"));

    }

    @Test
    @WithMockUser(username = "MurdockM", password = "password", roles = "Customer")
    public void doesUsersComplaintsShowUpTest() throws Exception{

        // Given we add a user to a complaint...
        complaintService.postUserNameToUser_Complaints("MurdockM", 2L);

        // When viewing their complaints home page...
        MvcResult result = mvc
                .perform(get("/complaints"))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();

        // Then the users complaints should be present
        assertTrue(content.contains("<td>2</td>"));

    }

    @Test
    @WithMockUser(username = "MurdockM", password = "password", roles = "Customer")
    public void canSeeOnlyTheirComplaintDetails() throws Exception{

        // Given we add a user to a complaint...
        complaintService.postUserNameToUser_Complaints("MurdockM", 2L);

        // When viewing the complaints details page that they are added to
        MvcResult result = mvc
                .perform(get("/complaints/2"))
                .andDo(print())
                // We expect a 200 response
                .andExpect(status().isOk())
                .andReturn();

        // When viewing the complaints details page that they are not added to
        MvcResult result2 = mvc
                .perform(get("/complaints/3"))
                .andDo(print())
                // We expect a 300 redirection
                .andExpect(status().is3xxRedirection())
                .andReturn();
    }

    @Test
    @WithMockUser(username = "MurdockM", password = "password", roles = "Customer")
    public void canSeeOnlyTheirComplainUsers() throws Exception{

        // Given we add a user to a complaint...
        complaintService.postUserNameToUser_Complaints("MurdockM", 2L);

        // When viewing the complaints linked users page that they are added to
        MvcResult result = mvc
                .perform(get("/complaints/2/users"))
                .andDo(print())
                // We expect a 200 response
                .andExpect(status().isOk())
                .andReturn();

        // When viewing the complaints linked users page that they are not added to
        MvcResult result2 = mvc
                .perform(get("/complaints/3/users"))
                .andDo(print())
                // We expect a 300 redirection
                .andExpect(status().is3xxRedirection())
                .andReturn();
    }

    @Test
    @WithMockUser(username = "MurdockM", password = "password", roles = "Customer")
    public void customerCantAddOrRemoveAUserFromAComplaint() throws Exception{

        // Given we add a user to a complaint...
        complaintService.postUserNameToUser_Complaints("MurdockM", 2L);

        // When viewing the complaints linked users page...
        MvcResult result = mvc
                .perform(get("/complaints/2/users"))
                .andDo(print())
                .andExpect(status().isOk())
                .andReturn();

        String content = result.getResponse().getContentAsString();

        // Then the user should not be able to add or remove a user from a complaint
        assertFalse(content.contains("Add User"));
        assertFalse(content.contains("Unlink User"));

    }
}
