package legalAndGeneral.complaintTool.complaints;


import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@RestController
public class ComplaintController {
    private ComplaintService complaintService;
    private ComplaintProcessor complaintProcessor;

    // Variable stores complaint object to be used across methods.
    private Complaint passedComplaint;

    public ComplaintController(ComplaintService aComplaintService, ComplaintProcessor aComplaintProcessor){

        this.complaintService = aComplaintService;
        this.complaintProcessor = aComplaintProcessor;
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
            complaintProcessor.processComplaint(newComplaint);

            // Stores new complaint so that its details can be displayed on the complaint-confirmation page.
            passedComplaint = newComplaint;

            // Redirects user to the success page, telling them their input worked.
            ModelAndView modelAndView = new ModelAndView("redirect:complaint/confirmation");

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

    @GetMapping("/complaint/confirmation")
    public ModelAndView getComplaintConfirmation(){
        ModelAndView modelAndView = new ModelAndView("complaint/complaint-confirmation");
        modelAndView.addObject("complaint", passedComplaint); // Occupies modelAndView with the complaint that was just submitted.
        return modelAndView;
    }
}