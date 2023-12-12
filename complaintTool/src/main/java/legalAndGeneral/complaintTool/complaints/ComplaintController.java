package legalAndGeneral.complaintTool.complaints;


import com.structurizr.annotation.UsedByPerson;
import legalAndGeneral.complaintTool.comments.Comment;
import legalAndGeneral.complaintTool.comments.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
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
import java.util.List;
import java.util.Map;
import java.time.format.DateTimeFormatter;


import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@Controller
@UsedByPerson(name = "Administrator", description = "Has unrestricted access to the entire site.", technology = "http(s)")
@UsedByPerson(name = "Assessor | Tier 2", description = "Can use the form to submit a new complaint, can update and view existing complaints.", technology = "http(s)")
@UsedByPerson(name = "Assessor | Tier 1", description = "Can use the form to submit a new complaint, can view existing complaints.", technology = "http(s)")
public class ComplaintController {

    private ComplaintService complaintService;
    private ComplaintProcessor complaintProcessor;
    private dateRegSorter dateRegSorter;
    private CommentService commentService;  // Inject the CommentService

    // Variable stores a newly submitted complaint object to be used across methods.
    private Complaint passedComplaint;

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
        ModelAndView modelAndView = new ModelAndView("/complaint/home-page");
        Complaint emptyComplaint = new Complaint();
        modelAndView.addObject("complaint", emptyComplaint);
        return modelAndView;
    }

    // Displays table showing all complaints.
    @GetMapping("/complaints")
    public ModelAndView viewComplaint(){
        ModelAndView modelAndView = new ModelAndView("/complaint/complaint-list");

        // Get all complaints from the database.
        List<Complaint> complaints = complaintService.getComplaints();
        // Sort the list of complaints into two by regulatory status and then by date.
        Map<String,List<Complaint>> sortedComplaints = dateRegSorter.sortBothLists(complaints);

        modelAndView.addObject("nonRegTableShow", true);
        modelAndView.addObject("regTableShow", true);
        modelAndView.addObject("regComplaints", sortedComplaints.get("regList"));
        modelAndView.addObject("nonRegComplaints", sortedComplaints.get("nonRegList"));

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
    public ModelAndView getComplaint(@PathVariable Long reference) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        ModelAndView modelAndView = new ModelAndView("complaint/complaint-details");
        Complaint complaint = complaintService.getComplaint(reference);

        // If the complaint doesn't exist, redirect to the complaints list.
        if (complaint == null) {
            ModelAndView modelAndViewRedirect = new ModelAndView("redirect:/complaints");
            return modelAndViewRedirect;
        }
        modelAndView.addObject("complaint", complaint);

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

}

