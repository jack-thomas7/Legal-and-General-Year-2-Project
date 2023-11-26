package legalAndGeneral.complaintTool.searchApp.controller;


import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import legalAndGeneral.complaintTool.searchApp.Person;
import legalAndGeneral.complaintTool.searchApp.searchForm;

@Controller
public class searchController {

    private List<Person> personList = createSampleData();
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

        List<Person> matchingPersons = personList.stream()
                .filter(person ->
                        (searchForm.getName() == null || person.getName().toLowerCase().contains(searchForm.getName().toLowerCase())) &&
                                (searchForm.getComplaintNum() == null || person.getComplaintNum().toLowerCase().contains(searchForm.getComplaintNum().toLowerCase())) &&
                                (searchForm.getPhoneNumber() == null || person.getPhoneNumber().toLowerCase().contains(searchForm.getPhoneNumber().toLowerCase())) &&
                                (searchForm.getAddress() == null || person.getAddress().toLowerCase().contains(searchForm.getAddress().toLowerCase())) &&
                                (searchForm.getEmail() == null || person.getEmail().toLowerCase().contains(searchForm.getEmail().toLowerCase())))
                .collect(Collectors.toList());

        model.addAttribute("searchResults", matchingPersons);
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
