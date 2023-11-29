package legalAndGeneral.complaintTool.complaints;


import jakarta.validation.Valid;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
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
        Complaint emptyComplaint = new Complaint();
        modelAndView.addObject("complaint", emptyComplaint);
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
    public ModelAndView submitComplaint(@Valid @ModelAttribute("complaint") Complaint complaint, BindingResult bindingResult, Model model){
        if (bindingResult.hasErrors()){
            ModelAndView modelAndView = new ModelAndView("complaint/home-page",model.asMap());
            return modelAndView;
        }else{
            Complaint newComplaint = new Complaint(complaint.getComplaintReference(), complaint.getComplainantName(),
                    complaint.getPolicyHolder(), complaint.getPolicyNumber(), complaint.getHandlerName(), complaint.getDateLogged(),
                    complaint.getFiveDayDue(), complaint.getFourWeekDue(), complaint.getEightWeekDue(), complaint.getStreet(),
                    complaint.getHouseNumber(), complaint.getCity(), complaint.getPostcode(), complaint.getComplainantAddress(),
                    complaint.getTelephoneNumber(), complaint.getMethodLogged(), complaint.getDistress(), complaint.getInconvenience(),
                    complaint.getFinancialLoss(), complaint.getDissatisfaction(), complaint.getIsRegulatory(), complaint.getFCA_Comment(),
                    complaint.getComments(), complaint.getIsOpen());
            complaintService.submitComplaint(newComplaint);
            ModelAndView modelAndView = new ModelAndView("redirect:complaints"); // Redirects user to the list of complaints.
            return modelAndView;
        }
    }

    // Displays the details of a specific complaint based on the reference number in the URL.
    @GetMapping("/complaints/{reference}")
    public ModelAndView getComplaint(@PathVariable Long reference){
        ModelAndView modelAndView = new ModelAndView("/complaint/complaint-details");
        Complaint complaint = complaintService.getComplaint(reference);
        modelAndView.addObject("complaint", complaint);
        return modelAndView;
    }

    @GetMapping("/complaints/edit/{reference}")
    public ModelAndView showEditForm(@PathVariable Long reference, Model model) {
        ModelAndView modelAndView = new ModelAndView("/complaint/editComplaint");

        Complaint complaint = complaintService.getComplaint(reference);
        modelAndView.addObject("complaint", complaint);

        return modelAndView;
    }

}