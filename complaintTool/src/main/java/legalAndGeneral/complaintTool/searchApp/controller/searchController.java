package legalAndGeneral.complaintTool.searchApp.controller;


import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;

import legalAndGeneral.complaintTool.complaints.Complaint;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import legalAndGeneral.complaintTool.searchApp.Person;
import legalAndGeneral.complaintTool.complaints.Complaint;
import legalAndGeneral.complaintTool.complaints.ComplaintCreatorListImpl;
import legalAndGeneral.complaintTool.searchApp.searchForm;

@Controller
public class searchController {

    private ComplaintCreatorListImpl complaintCreator = new ComplaintCreatorListImpl();
    @GetMapping("/search")
    public String showSearchForm(Model model) {
        model.addAttribute("searchForm", new searchForm());
        return "search";
    }

    @PostMapping("/search")
    public String performSearch(@ModelAttribute("searchForm") searchForm searchForm, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            // Handle validation errors
            return "search";
        }

        List<Complaint> matchingComplaints = complaintCreator.getComplaints().stream()
                .filter(complaint ->
                        (searchForm.getName() == null || complaint.getComplainantName().toLowerCase().contains(searchForm.getName().toLowerCase())) &&
                                (searchForm.getComplaintReference() == null || complaint.getComplaintReference().toString().toLowerCase().contains(searchForm.getComplaintReference().toLowerCase())) &&
                                (searchForm.getPhoneNumber() == null || complaint.getTelephoneNumber().toLowerCase().contains(searchForm.getPhoneNumber().toLowerCase())) &&
                                (searchForm.getAddress() == null || complaint.getComplainantAddress().toLowerCase().contains(searchForm.getAddress().toLowerCase())))
                .collect(Collectors.toList());

        model.addAttribute("searchResults", matchingComplaints);
        return "searchResults";
    }





    private List<Person> createSampleData() {
        List<Person> data = new ArrayList<>();
        data.add(new Person("John Doe","63", "123456789", "123 Main St", "john@example.com"));
        data.add(new Person("John Doe","92", "123456789", "125 Main St", "john@example.com"));
        data.add(new Person("Jane Smith", "107", "987654321", "456 Oak St", "jane@example.com"));
        return data;
    }
}
