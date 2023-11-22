package legalAndGeneral.complaintTool.complaints;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@RestController
public class ComplaintController {
    private ComplaintService complaintService;

    public ComplaintController(ComplaintService aComplaintService){
        this.complaintService = aComplaintService;
    }

    // The home page where the form to submit a complaint is displayed.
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

    // Where form data is submitted and complaint object created. Will need updating when database is established.
    @PostMapping("/complaint")
    public ModelAndView submitComplaint(Complaint complaint){
        System.out.println(complaint);

        complaintService.submitComplaint(complaint);

        ModelAndView modelAndView = new ModelAndView("redirect:complaints"); // Redirects user to the list of complaints.
        return modelAndView;
    }

    // Displays the details of a specific complaint based on the ID in the URL.
    @GetMapping("/complaints/{id}")
    public ModelAndView getComplaint(@PathVariable Long id){
        ModelAndView modelAndView = new ModelAndView("/complaint/complaint-details");
        Complaint complaint = complaintService.getComplaint(id);
        modelAndView.addObject("complaint", complaint);
        return modelAndView;
    }
}