package legalAndGeneral.complaintTool.complaints;


import com.structurizr.annotation.UsedByPerson;
import legalAndGeneral.complaintTool.comments.Comment;
import legalAndGeneral.complaintTool.comments.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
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

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.time.format.DateTimeFormatter;


import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@Controller
@UsedByPerson(name = "Administrator", description = "Has unrestricted access to the entire site.",technology = "http(s)")
@UsedByPerson(name = "Assessor | Tier 2", description = "Can use the form to submit a new complaint, can update and view existing complaints.",technology = "http(s)")
@UsedByPerson(name = "Assessor | Tier 1", description = "Can use the form to submit a new complaint, can only view existing complaints.",technology = "http(s)")
@UsedByPerson(name = "Customer", description = "Can only view details related to their complaint.",technology = "http(s)")

public class ComplaintController {

    private ComplaintService complaintService;
    private ComplaintProcessor complaintProcessor;
    private dateRegSorter dateRegSorter;
    private CommentService commentService;  // Inject the CommentService

    // Variable stores a newly submitted complaint object to be used across methods.
    private Complaint passedComplaint;

    // Stores the error message to be outputted under different conditions.
    String errorAlert = "";

    public ComplaintController(ComplaintService aComplaintService, ComplaintProcessor aComplaintProcessor, dateRegSorter aDateRegSorter){

    @Autowired  // Inject the CommentService through the constructor
    public ComplaintController(ComplaintService aComplaintService, CommentService aCommentService,
                               ComplaintProcessor aComplaintProcessor, dateRegSorter aDateRegSorter) {
        this.complaintService = aComplaintService;
        this.commentService = aCommentService;  // Initialize the CommentService field
        this.complaintProcessor = aComplaintProcessor;
        this.dateRegSorter = aDateRegSorter;
    }

    // The home page where the form to submit a complaint is displayed.
    @GetMapping("/home")
    public ModelAndView submitComplaint(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        // Just for a cleaner log in for the customer, redirect them to the complaints page since they will want that as a landing.
        if(auth != null && auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_Customer"))){
            ModelAndView modelAndView = new ModelAndView("redirect:/complaints");
            return modelAndView;
        }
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
            modelAndView.addObject("customerComplaints", cusComplaints);
            modelAndView.addObject("customerTableShow", true);

            // Done in the controller because it's a small bit of code, and it's not worth making a service for it.
            // Just gets which boolean is true (only one can be true) and adds it to a list.
            // Realistically this should just be a distressType ID thing but I'm not going to change it now and the code works.
            List<String> distressTypes = new ArrayList<>();
            for(int i=0; i<cusComplaints.size(); i++){
                if(cusComplaints.get(i).getDistress()){
                    distressTypes.add("Distress");
                } else if(cusComplaints.get(i).getInconvenience()){
                    distressTypes.add("Inconvenience");
                } else if(cusComplaints.get(i).getFinancialLoss()){
                    distressTypes.add("Financial Loss");
                } else if(cusComplaints.get(i).getDissatisfaction()){
                    distressTypes.add("Dissatisfaction");
                }
            }
            modelAndView.addObject("distressType", distressTypes);

            return modelAndView;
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
    public ModelAndView getComplaint(@PathVariable Long reference, Model model){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        ModelAndView modelAndView = new ModelAndView("complaint/complaint-details");

        // Use to store the input for linking complaints.
        model.addAttribute("referenceInput", 0L);

        // Used to alert the user that their input was invalid.
        model.addAttribute("errorAlert", errorAlert);
        errorAlert = "";

        Complaint complaint = complaintService.getComplaint(reference);

        // Adds list of complaints with the same policy number as this complaint to the model and view.
        List<Complaint> linkedComplaints = complaintService.getLinkedComplaints(complaint.getPolicyNumber());
        linkedComplaints.remove(complaint); // Removes the currently displayed complaint from the list so that it doesn't appear in its own linked table.
        modelAndView.addObject("linkedComplaints", linkedComplaints);

        // If the complaint doesn't exist, redirect to the complaints list.
        if (complaint == null) {
            ModelAndView modelAndViewRedirect = new ModelAndView("redirect:/complaints");
            return modelAndViewRedirect;
        }

        modelAndView.addObject("complaint", complaint);

        // If the role is of customer and they dont have access then redirect to the complaints list.
        if(auth != null && auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_Customer"))){

            List<CustomerComplaint> cusComplaints = complaintService.getCustomersComplaintsByReference(auth.getName(), reference);
            // If the customer doesn't have access (0 returned items) to the complaint then redirect to the complaints list.
            if (cusComplaints.size() == 0){
                ModelAndView modelAndViewRedirect = new ModelAndView("redirect:/complaints");
                return modelAndViewRedirect;
            } else{
                return modelAndView;
            }
        }
        // This will be reached for any other authorised users
        return modelAndView;
    }
        // Fetch comments for the given complaint reference
        List<Comment> comments = commentService.getComments(reference); // Use commentService here
        modelAndView.addObject("comments", comments);

        // This checks the user authorities and adds the relevant javascript to the page.
        if (auth != null && auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_Admin"))) {
            modelAndView.addObject("updateButton", "/js/complaintUpdateButton.js");
            System.out.println("Admin");
            return modelAndView;

        } else if(auth != null && auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_AssessorT2"))) {
            modelAndView.addObject("updateButton", "/js/complaintUpdateButton.js");
            // This removes the delete button from the page.
            modelAndView.addObject("deleteButton", "/js/complaintDeleteButton.js");
            System.out.println("T2");
            return modelAndView;

    // Links complaints by setting them to have the same policy number.
    @PostMapping("/complaints/{reference}")
    public ModelAndView linkComplaints(@PathVariable Long reference, Long referenceInput){
        try{
            if (referenceInput == reference) {
                errorAlert = "You cannot link a complaint to itself!";
            }else if (complaintService.getLinkedComplaints(complaintService.getComplaint(reference).getPolicyNumber())
                    .contains(complaintService.getComplaint(referenceInput)))
            {
                // Runs if linked complaint list already contains the complaint with the inputted reference.
                errorAlert = "These complaints are already linked!";
            }else{
                complaintService.getComplaint(referenceInput); // Will catch error if the reference does not exist.
                complaintService.linkComplaints(referenceInput, complaintService.getComplaint(reference).getPolicyNumber());
            }

            // Redirects user back to the same complaint details page.
            ModelAndView modelAndView = new ModelAndView("redirect:/complaints/" + reference);
        } else if(auth != null && auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_AssessorT1"))) {
            // This removes the delete button from the page.
            modelAndView.addObject("deleteButton", "/js/complaintDeleteButton.js");
            System.out.println("T1");
            return modelAndView;
        }
        // This should theoretically never be reached as the security should prevent it.
        System.out.println("403 Redirect");
        ModelAndView modelAndViewRedirect = new ModelAndView("redirect:/403");
        return modelAndViewRedirect;
        }catch (Exception e){
            if (referenceInput == null){
                errorAlert = "Please input a reference number!";
            }else {
                errorAlert = "Reference number " + referenceInput + " does not exist!";
            }
            // Redirects user back to the details page they were on as link was unsuccessful.
            ModelAndView modelAndView = new ModelAndView("redirect:/complaints/{reference}");
            return modelAndView;
        }
    }

    // Unlinks a complaint by setting its policy number back to what it was before being linked.
    @GetMapping("/complaint/unlink/{reference}")
    public ModelAndView unlinkComplaint(@PathVariable Long reference){
        complaintService.unlinkComplaint(reference);

        // Redirects user to the  complaint details page of the unlinked complaint.
        ModelAndView modelAndView = new ModelAndView("redirect:/complaints/" + reference);
        return modelAndView;
    }

    // Post to remove from the complaint object
    // Needs to be updated when the database is established
    @PostMapping("/complaints/{id}/delete")
    public ModelAndView deleteComplaint(@PathVariable("id") Long id){
        complaintService.deleteComplaint(id);

        ModelAndView modelAndView = new ModelAndView("redirect:/complaints");
        return modelAndView;
    }

    // Where form data is submitted and complaint object created. Will need updating when the database is established.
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

            // Redirects the user to the success page, telling them their input worked.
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
        complaintService.updateComplaint(complaint);
        // Redirect to the updated complaint details page
        return "redirect:/complaints/" + complaint.getComplaintReference();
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
    @PostMapping("/complaint/add")
    public ModelAndView addComplaint(@Valid @ModelAttribute("complaint") Complaint complaint,
                                     BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            ModelAndView modelAndView = new ModelAndView("complaint/home-page", model.asMap());
            // Handle validation errors as needed
            return modelAndView;
        } else {
            // Assuming you have a method in ComplaintService to add a new complaint to the database
            complaintService.submitComplaint(complaint);

            // Fetch the updated list of complaints from the database
            List<Complaint> updatedComplaints = complaintService.getComplaints();
            Map<String, List<Complaint>> sortedComplaints = dateRegSorter.sortBothLists(updatedComplaints);

            // Prepare the model for the updated complaint list
            ModelAndView modelAndView = new ModelAndView("/complaint/complaint-list");
            modelAndView.addObject("nonRegTableShow", true);
            modelAndView.addObject("regTableShow", true);
            modelAndView.addObject("regComplaints", sortedComplaints.get("regList"));
            modelAndView.addObject("nonRegComplaints", sortedComplaints.get("nonRegList"));

            return modelAndView;
        }
    }
    // Updated method to create a Comment object and call the CommentService
    @PostMapping("/comment/add/{reference}")
    public ModelAndView addComment(@PathVariable Long reference,
                                   @RequestParam String commentText,
                                   Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        String username;
        if (auth != null) {
            username = auth.getName();
        } else {
            // Set a default user if auth is null
            username = "Default User";
        }
        LocalDateTime dateCommented = LocalDateTime.now();
        String formattedDate = dateCommented.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        Comment newComment = new Comment();
        newComment.setComplaintReference(reference);
        newComment.setUsername(username);
        newComment.setComplaintComment(commentText);
        newComment.setDateCommented(formattedDate);

        System.out.println(newComment);

        // Call the CommentService to submit the comment
        commentService.submitComment(newComment);

        // Redirect to the complaint details page after adding the comment
        ModelAndView modelAndView = new ModelAndView("redirect:/complaints/{reference}");
        return modelAndView;
    }


    // Mapping for the page that shows all users connected to a certain complaint.
    @GetMapping("complaints/{reference}/users")
    public ModelAndView getUsers(@PathVariable Long reference, HttpSession session){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        ModelAndView modelAndView = new ModelAndView("complaint/complaint-users-list");

        // If the role is of customer then check if the user is connected to the complaint.
        if(auth != null && auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_Customer"))){

            List<CustomerComplaint> cusComplaints = complaintService.getCustomersComplaintsByReference(auth.getName(), reference);
            // If the size = 0 then the user must not be connected to the complaint so redirect to the complaints list.
            if (cusComplaints.size() == 0){
                ModelAndView modelAndViewRedirect = new ModelAndView("redirect:/complaints");
                return modelAndViewRedirect;
            }
        }
        // The session attribute is just the return for if adding a user to a complaint was successful or not.
        if(session.getAttribute("addUserReturnStatement") == null){
            session.setAttribute("addUserReturnStatement", "");
            session.removeAttribute("addUserReturnStatement");
        }
        // Gets all users connected to a complaint
        List<User> complaintUsers = complaintService.getAllCustomersByComplaintReference(reference);

        // Used to get the role of the user and make it look a bit nicer than ROLE_Admin etc.
        List<String> userType = new ArrayList<>();
        for(int i=0; i<complaintUsers.size(); i++){
            String authority = complaintUsers.get(i).getAuthority();
            if(authority.equals("ROLE_Admin")){
                userType.add("Administrator");
            } else if(authority.equals("ROLE_AssessorT2") || authority.equals("ROLE_AssessorT1")){
                userType.add("Employee");
            }else if(authority.equals("ROLE_Customer")){
                userType.add("Customer");
            }
        }
        modelAndView.addObject("complaintUsers", complaintUsers);
        modelAndView.addObject("userType", userType);
        // If a user is added and we are sent back here then the return statement will be displayed (success, user already is connected, user does not exist)
        modelAndView.addObject("returnStatement", session.getAttribute("addUserReturnStatement"));
        // Needed for back button functionality
        modelAndView.addObject("referenceNumber", reference);
        session.removeAttribute("addUserReturnStatement");

        return modelAndView;
    }

    // Post mapping for adding a user to a complaint
    @PostMapping("/complaints/{reference}/users/addUser")
    public ModelAndView addUserToComplaint(@PathVariable Long reference, @ModelAttribute("newUser") String newUser, HttpSession session){

        // This both runs the DB stuff but also has the string error / success statement added as a session object to be displayed on the page.
        session.setAttribute("addUserReturnStatement", complaintService.postUserNameToUser_Complaints(newUser, reference));

        ModelAndView modelAndView = new ModelAndView("redirect:/complaints/{reference}/users");
        return modelAndView;
    }

    // Post mapping for deleting a user from a complaint
    @PostMapping("/complaints/{reference}/users/delete/{userName}")
    public ModelAndView deleteUserFromComplaint(@PathVariable Long reference, @PathVariable String userName){

        complaintService.deleteUserFromComplaints(userName, reference);

        ModelAndView modelAndView = new ModelAndView("redirect:/complaints/{reference}/users");
        return modelAndView;
    }
}