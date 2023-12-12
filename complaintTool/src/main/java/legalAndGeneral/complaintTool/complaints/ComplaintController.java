package legalAndGeneral.complaintTool.complaints;


import com.structurizr.annotation.UsedByPerson;
import jakarta.servlet.http.HttpSession;
import legalAndGeneral.complaintTool.users.CustomerComplaint;
import legalAndGeneral.complaintTool.users.User;
import org.springframework.security.core.parameters.P;
import org.springframework.stereotype.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.validation.Valid;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;
import java.util.Map;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@Controller
@UsedByPerson(name = "Administrator", description = "Has unrestricted access to the entire site.",technology = "http(s)")
@UsedByPerson(name = "Assessor | Tier 2", description = "Can use the form to submit a new complaint, can update and view existing complaints.",technology = "http(s)")
@UsedByPerson(name = "Assessor | Tier 1", description = "Can use the form to submit a new complaint, can view existing complaints.",technology = "http(s)")
public class ComplaintController {
    private ComplaintService complaintService;
    private ComplaintProcessor complaintProcessor;
    private dateRegSorter dateRegSorter;

    // Variable stores newly submitted complaint object to be used across methods.
    private Complaint passedComplaint;

    public ComplaintController(ComplaintService aComplaintService, ComplaintProcessor aComplaintProcessor, dateRegSorter aDateRegSorter){

        this.complaintService = aComplaintService;
        this.complaintProcessor = aComplaintProcessor;
        this.dateRegSorter = aDateRegSorter;
    }

    // The home page where the form to submit a complaint is displayed.
    @GetMapping("/home")
    public ModelAndView submitComplaint(){
        ModelAndView modelAndView = new ModelAndView("/complaint/home-page");
        Complaint emptyComplaint = new Complaint();
        modelAndView.addObject("complaint", emptyComplaint);
        return modelAndView;
    }

    // Displays table showing all complaints.
    @GetMapping("/complaints")
    public ModelAndView viewComplaint(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        ModelAndView modelAndView = new ModelAndView("/complaint/complaint-list");

        // If the user is an internal employee
        if(auth != null && auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_Admin")) ||
                auth != null && auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_AssessorT2")) ||
                auth != null && auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_AssessorT1"))){

            // Get all complaints from the database.
            List<Complaint> complaints = complaintService.getComplaints();
            // Sort the list of complaints into two by regulatory status and then by date.
            Map<String,List<Complaint>> sortedComplaints = dateRegSorter.sortBothLists(complaints);

            modelAndView.addObject("nonRegTableShow", true);
            modelAndView.addObject("regTableShow", true);
            modelAndView.addObject("regComplaints", sortedComplaints.get("regList"));
            modelAndView.addObject("nonRegComplaints", sortedComplaints.get("nonRegList"));

            return modelAndView;

            // If the user is an external user
        } else if (auth != null && auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_Customer"))){
            List<CustomerComplaint> cusComplaints = complaintService.getCustomersComplaints(auth.getName());
            System.out.println(cusComplaints + " at controller");
            System.out.println(auth.getName() + " is logged in.");
            modelAndView.addObject("customerComplaints", cusComplaints);
            modelAndView.addObject("customerTableShow", true);
        }

        // No one should reach this point so just in case redirect to 403 page.
        ModelAndView modelAndViewRedirect = new ModelAndView("redirect:/403");
        return modelAndView;
    }

    // Displays table showing all complaints that are regulatory
    @GetMapping("/complaints/regulatory")
    public ModelAndView viewRegulatoryComplaints(){
        ModelAndView modelAndView = new ModelAndView("/complaint/complaint-list");

        // Get all complaints from the database.
        List<Complaint> complaints = complaintService.getComplaints();
        // Filter the list into regulatory only then sort by date.
        List<Complaint>sortedComplaints = dateRegSorter.sortOneList(complaints, true);

        modelAndView.addObject("regTableShow", true);
        modelAndView.addObject("regComplaints", sortedComplaints);

        return modelAndView;
    }

    // Displays table showing all complaints that are non-regulatory
    @GetMapping("/complaints/nonRegulatory")
    public ModelAndView viewNonRegulatoryComplaints(){
        ModelAndView modelAndView = new ModelAndView("/complaint/complaint-list");

        // Get all complaints from the database.
        List<Complaint> complaints = complaintService.getComplaints();
        // Filter the list into regulatory only then sort by date.
        List<Complaint>sortedComplaints = dateRegSorter.sortOneList(complaints, false);

        modelAndView.addObject("nonRegTableShow", true);
        modelAndView.addObject("nonRegComplaints", sortedComplaints);

        return modelAndView;
    }

    // Displays the details of a specific complaint based on the reference number in the URL.
    @GetMapping("/complaints/{reference}")
    public ModelAndView getComplaint(@PathVariable Long reference){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        ModelAndView modelAndView = new ModelAndView("complaint/complaint-details");
        Complaint complaint = complaintService.getComplaint(reference);

        // If the complaint doesn't exist, redirect to the complaints list.
        if (complaint == null) {
            ModelAndView modelAndViewRedirect = new ModelAndView("redirect:/complaints");
            return modelAndViewRedirect;
        }
        modelAndView.addObject("complaint", complaint);

        // This checks the user authorities and adds the relevant javascript to the page.
        if (auth != null && auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_Admin"))) {

            modelAndView.addObject("updateButton", "/js/complaintUpdateButton.js");
            System.out.println("Admin");
            return modelAndView;

        } else if(auth != null && auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_AssessorT2"))){

            modelAndView.addObject("updateButton", "/js/complaintUpdateButton.js");
            // This removes the delete button from the page.
            modelAndView.addObject("deleteButton", "/js/complaintDeleteButton.js");
            System.out.println("T2");
            return modelAndView;

        } else if(auth != null && auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_AssessorT1"))){

            // This removes the delete button from the page.
            modelAndView.addObject("deleteButton", "/js/complaintDeleteButton.js");
            System.out.println("T1");
            return modelAndView;

        } else if(auth != null && auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_Customer"))){
            // We need to SELECT * FROM user_complaints_view WHERE username = auth.getName()
            // if there is a match with this id and the complaint id then we can display the page.
            List<CustomerComplaint> cusComplaints = complaintService.getCustomersComplaintsByReference(auth.getName(), reference);

            if (cusComplaints.size() == 0){
                ModelAndView modelAndViewRedirect = new ModelAndView("redirect:/complaints");
                return modelAndViewRedirect;
            } else{
                return modelAndView;
            }
        }
        // This should theoretically never be reached as the security should prevent it.
        System.out.println("403 Redirect");
        ModelAndView modelAndViewRedirect = new ModelAndView("redirect:/403");
        return modelAndViewRedirect;
    }

    // Post to remove from the complaint object
    // Needs to be updated when the database is established
    @PostMapping("/complaints/{id}/delete")
    public ModelAndView deleteComplaint(@PathVariable("id") Long id){
        complaintService.deleteComplaint(id);

        ModelAndView modelAndView = new ModelAndView("redirect:/complaints");
        return modelAndView;
    }

    // Where form data is submitted and complaint object created. Will need updating when database is established.
    @PostMapping("/complaint")
    public ModelAndView submitComplaint(@Valid @ModelAttribute("complaint") Complaint complaint, BindingResult bindingResult, Model model){
        if (bindingResult.hasErrors()){
            ModelAndView modelAndView = new ModelAndView("complaint/home-page",model.asMap());
            return modelAndView;
        }else{
            Complaint newComplaint = new Complaint(
                    complaint.getComplaintReference(),
                    complaint.getComplainantName(),
                    complaint.getPolicyHolder(),
                    complaint.getPolicyNumber(),
                    complaint.getHandlerName(),
                    complaint.getDateLogged(),
                    complaint.getFiveDayDue(),
                    complaint.getFourWeekDue(),
                    complaint.getEightWeekDue(),
                    complaint.getDateSubmitted() ,
                    complaint.getDateResolved(),
                    complaint.getStreet(),
                    complaint.getHouseNumber(),
                    complaint.getCity(),
                    complaint.getPostcode(),
                    complaint.getComplainantAddress(),
                    complaint.getTelephoneNumber(),
                    complaint.getMethodLogged(),
                    complaint.getDistress(),
                    complaint.getInconvenience(),
                    complaint.getFinancialLoss(),
                    complaint.getDissatisfaction(),
                    complaint.getIsRegulatory(),
                    complaint.getFCA_Comment(),
                    complaint.getAdditionalComments(),
                    complaint.getIsOpen());

            complaintProcessor.processComplaint(newComplaint);

            // Stores new complaint so that its details can be displayed on the complaint-confirmation page.
            passedComplaint = newComplaint;

            // Redirects user to the success page, telling them their input worked.
            ModelAndView modelAndView = new ModelAndView("redirect:complaint/confirmation");
            return modelAndView;
        }
    }

    @GetMapping("/complaints/edit/{reference}")
    public ModelAndView showEditForm(@PathVariable Long reference, Model model) {
        ModelAndView modelAndView = new ModelAndView("/complaint/editComplaint");

        Complaint complaint = complaintService.getComplaint(reference);
        modelAndView.addObject("complaint", complaint);

        return modelAndView;
    }

    @PostMapping("/updateComplaint")
    public String updateComplaint(@Valid @ModelAttribute("complaint") Complaint complaint, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            // Handle validation errors
            return "complaint/editComplaint";
        } else {
            // Update the complaint
            complaintService.updateComplaint(complaint);

            // Redirect to the updated complaint details page
            return "redirect:/complaints/" + complaint.getComplaintReference();
        }
    }


    @GetMapping("/complaint/confirmation")
    public ModelAndView getComplaintConfirmation(){
        ModelAndView modelAndView = new ModelAndView("complaint/complaint-confirmation");
        modelAndView.addObject("complaint", passedComplaint); // Occupies modelAndView with the complaint that was just submitted.
        return modelAndView;
    }

    // Closes/Opens a complaint when the button on the complaint details page is clicked.
    @GetMapping("complaints/close/{reference}")
    public ModelAndView closeComplaint(@PathVariable Long reference){
        complaintService.closeComplaint(reference);

        ModelAndView modelAndView = new ModelAndView("redirect:/complaints/{reference}");
        return modelAndView;
    }

    // Mapping for the page that shows all users connected to a certain complaint.
    @GetMapping("complaints/{reference}/users")
    public ModelAndView getUsers(@PathVariable Long reference, HttpSession session){
        ModelAndView modelAndView = new ModelAndView("complaint/complaint-users-list");

        if(session.getAttribute("addUserReturnStatement") == null){
            session.setAttribute("addUserReturnStatement", "");
            session.removeAttribute("addUserReturnStatement");
        }
        List<User> complaintUsers = complaintService.getAllCustomersByComplaintReference(reference);
        modelAndView.addObject("complaintUsers", complaintUsers);
        modelAndView.addObject("returnStatement", session.getAttribute("addUserReturnStatement"));
        session.removeAttribute("addUserReturnStatement");
        System.out.println(session.getAttribute("addUserReturnStatement") + "on get mapping");

        return modelAndView;
    }

    // Post mapping for adding a user to a complaint
    @PostMapping("/complaints/{reference}/users/addUser")
    public ModelAndView addUserToComplaint(@PathVariable Long reference, @ModelAttribute("newUser") String newUser, HttpSession session){

        session.setAttribute("addUserReturnStatement", complaintService.postUserNameToUser_Complaints(newUser, reference));

        System.out.println(session.getAttribute("addUserReturnStatement") + "on post mapping");
        ModelAndView modelAndView = new ModelAndView("redirect:/complaints/{reference}/users");
        return modelAndView;
    }

    // Post mapping for deleting a user from a complaint
    @PostMapping("/complaints/{reference}/users/delete/{userName}")
    public ModelAndView deleteUserFromComplaint(@PathVariable Long reference, @PathVariable String userName){

        complaintService.deleteUserFromComplaints(userName);

        ModelAndView modelAndView = new ModelAndView("redirect:/complaints/{reference}/users");
        return modelAndView;
    }
}