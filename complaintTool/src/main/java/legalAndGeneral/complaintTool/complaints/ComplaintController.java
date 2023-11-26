package legalAndGeneral.complaintTool.complaints;

import org.springframework.boot.Banner;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;


@RestController
public class ComplaintController {

    private ComplaintService complaintService;

    public ComplaintController(ComplaintService acomplaintService) {
        this.complaintService = acomplaintService;
    }


    // Temp code just pastes the basic complaint details to a table (up till END comment)
//    @GetMapping("/complaints")
//    public ModelAndView getComplaints() {
//
//        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
//
//        if (auth != null && auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_Admin"))) {
//            ModelAndView modelAndView = new ModelAndView("tempAdminComplaintsTest/ComplaintsAdmin");
//            List<Complaint> complaints = complaintService.getComplaints();
//            modelAndView.addObject("complaints", complaints);
//            System.out.println("Admin");
//            return modelAndView;
//        } else if(auth != null && auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_AssessorT2"))){
//            //ModelAndView modelAndView = new ModelAndView("tempAdminComplaintsTest/complaintsT2");
//            ModelAndView modelAndView = new ModelAndView("tempAdminComplaintsTest/complaintList");
//            List<Complaint> complaints = complaintService.getComplaints();
//            modelAndView.addObject("complaints", complaints);
//            modelAndView.addObject("tempTest", "hello YOU SICK MOTHERFUCKER");
//            System.out.println("T2");
//            return modelAndView;
//        } else if(auth != null && auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_AssessorT1"))){
//            ModelAndView modelAndView = new ModelAndView("tempAdminComplaintsTest/complaintList");
//            List<Complaint> complaints = complaintService.getComplaints();
//            modelAndView.addObject("complaints", complaints);
//            System.out.println("T1");
//            return modelAndView;
//        }
//        System.out.println("403 Redirect");
//        ModelAndView modelAndView = new ModelAndView("redirect:/403");
//        return modelAndView;
//    }
    //==================================================================================================
    //The home page where the form to submit a complaint is displayed.
    @GetMapping("/home")
    public ModelAndView submitComplaint(){
        ModelAndView modelAndView = new ModelAndView("/complaint/home-page");
        modelAndView.addObject("complaint", new Complaint());
        return modelAndView;
    }

    // Displays table showing all complaints.
    @GetMapping("/complaints")
    public ModelAndView viewComplaint(){
        ModelAndView modelAndView = new ModelAndView("/complaint/complaint-list");

        List<Complaint> complaints = complaintService.getComplaints();
        modelAndView.addObject("complaints", complaints);

        return modelAndView;
    }
//
//    // Where form data is submitted and complaint object created. Will need updating when database is established.
//    @PostMapping("/complaint")
//    public ModelAndView submitComplaint(Complaint complaint){
//        System.out.println(complaint);
//
//        complaintService.submitComplaint(complaint);
//
//        ModelAndView modelAndView = new ModelAndView("redirect:complaints"); // Redirects user to the list of complaints.
//        return modelAndView;
//    }
//
    // Displays the details of a specific complaint based on the ID in the URL.
    @GetMapping("/complaints/{id}")
    public ModelAndView getComplaint(@PathVariable Long id){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        ModelAndView modelAndView = new ModelAndView("complaint/complaint-details");
        Complaint complaint = complaintService.getComplaint(id);
        if (complaint == null) {
            ModelAndView modelAndViewRedirect = new ModelAndView("redirect:/complaints");
            return modelAndViewRedirect;
        }
        modelAndView.addObject("complaint", complaint);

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

        }
        // This should theoretically never be reached as the security should prevent it.
        System.out.println("403 Redirect");
        ModelAndView modelAndViewRedirect = new ModelAndView("redirect:/403");
        return modelAndViewRedirect;
    }

    @PostMapping("/complaints/{id}/delete")
    public ModelAndView deleteComplaint(@PathVariable("id") Long id){
        complaintService.deleteComplaint(id);

        ModelAndView modelAndView = new ModelAndView("redirect:/complaints");
        return modelAndView;
    }

    // All of these Mappings below are temporary - anyone with merge conflicts involving these between the ==== lines should delete them.
    //==================================================================================================
    @PostMapping("/complaints/{id}/update")
    public ModelAndView updateComplaintPost(@PathVariable("id") Long id, Complaint acomplaint){

        complaintService.updateComplaint(id-1, acomplaint);
        System.out.println(acomplaint);

        ModelAndView modelAndView = new ModelAndView("redirect:/complaintAdmin");
        return modelAndView;
    }

    // Non-functional anymore - needs to be updated to map the complaint to the form
    @GetMapping("/complaints/{id}/update")
    public ModelAndView updateComplaint(@PathVariable("id") Long id){
        ModelAndView modelAndView = new ModelAndView("complaint/home");
        Complaint complaint = complaintService.getComplaint(id);
        modelAndView.addObject("complaint", complaint);
        return modelAndView;
    }
    // =================================================================================================
}
