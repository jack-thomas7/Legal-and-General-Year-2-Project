package legalAndGeneral.complaintTool.searchApp.controller;


import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;

import com.structurizr.annotation.UsedByPerson;
import legalAndGeneral.complaintTool.complaints.Complaint;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import legalAndGeneral.complaintTool.complaints.ComplaintService;
import legalAndGeneral.complaintTool.complaints.Complaint;
import legalAndGeneral.complaintTool.complaints.ComplaintCreatorListImpl;
import legalAndGeneral.complaintTool.searchApp.searchForm;

@Controller
@UsedByPerson(name = "Administrator")
@UsedByPerson(name = "Assessor | Tier 2")
@UsedByPerson(name = "Assessor | Tier 1")
public class searchController {

    private final ComplaintService complaintService;

    public searchController(ComplaintService complaintService) {
        this.complaintService = complaintService;
    }
    @GetMapping("/search")
    public String showSearchForm(Model model) {
        model.addAttribute("searchForm", new searchForm());
        return "search";
    }

    @PostMapping("/search")
    public String performSearch(@ModelAttribute("searchForm") searchForm searchForm, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            return "search";
        }

        List<Complaint> matchingComplaints = complaintService.getComplaints().stream()
                .filter(complaint ->
                        (searchForm.getName() == null || complaint.getComplainantName().toLowerCase().contains(searchForm.getName().toLowerCase())) &&
                        (searchForm.getReference() == null || complaint.getComplaintReference().equals(searchForm.getReference())) &&
                        (searchForm.getPolicyNumber() == null || complaint.getPolicyNumber().toLowerCase().contains(searchForm.getPolicyNumber().toLowerCase())) &&
                        (searchForm.getPostcode() == null || complaint.getPostcode().toLowerCase().contains(searchForm.getPostcode().toLowerCase())))
                .collect(Collectors.toList());

        model.addAttribute("searchResults", matchingComplaints);
        return "searchResults";
    }


}
