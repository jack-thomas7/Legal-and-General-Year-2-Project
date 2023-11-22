package legalAndGeneral.complaintTool.complaints;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@RestController
public class ComplaintController {
    // The home page where the form to submit a complaint is displayed.
    @GetMapping("/home")
    public ModelAndView submitComplaint(){
        ModelAndView modelAndView = new ModelAndView("/complaint/home-page");
        modelAndView.addObject("complaint", new Complaint());
        return modelAndView;
    }

    @GetMapping("/complaints")
    public ModelAndView viewComplaint(){
        ModelAndView modelAndView = new ModelAndView("/complaint/complaint-list");

        ComplaintCreator complaintCreator = ComplaintCreator.getInstance();
        List<Complaint> complaints = complaintCreator.getComplaints();
        modelAndView.addObject("complaints", complaints);

        return modelAndView;
    }

    @PostMapping("/complaint")
    public ModelAndView submitComplaint(Complaint complaint){
        System.out.println(complaint);

        ComplaintCreator complaintCreator = ComplaintCreator.getInstance();
        complaintCreator.submitComplaint(complaint);

        ModelAndView modelAndView = new ModelAndView("redirect:complaints");
        return modelAndView;
    }

    @GetMapping("/complaints/{id}")
    public ModelAndView getComplaint(@PathVariable Long id){
        ModelAndView modelAndView = new ModelAndView("/complaint/complaint-details");
        ComplaintCreator complaintCreator = ComplaintCreator.getInstance();
        Complaint complaint = complaintCreator.getComplaint(id);
        modelAndView.addObject("complaint", complaint);
        return modelAndView;
    }
}