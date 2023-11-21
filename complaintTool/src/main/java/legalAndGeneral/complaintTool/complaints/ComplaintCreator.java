package legalAndGeneral.complaintTool.complaints;

import java.util.ArrayList;
import java.util.List;

public class ComplaintCreator {
    private List<Complaint> complaints;
    private static ComplaintCreator singleton;

    private ComplaintCreator(){
        complaints = new ArrayList<>();
        complaints.addAll( List.of(
                new Complaint(1L, "Matthew Murdock", "''", "16665-ABP-001", 2342L, "Franklin Nelson",
                        "12/04/2023 15:45:54", "17/04/2023 15:45:54", "12/05/2023 15:45:54", "12/06/2023 15:45:54",
                        "66 Brownstone, Hell's Kitchen NYC", "07456893457", "Telephone", false, true, true, false, true,
                        "You'd think accessibility for the blind would be a bare minimum these days.", "Kingpin blew my house up.", true),

                new Complaint(2L, "Heather Glenn", "Maxwell Glenn", "12745-DDF-002", 5467L, "Karen Page",
                        "22/07/2023 11:27:33","27/07/2023 11:27:33", "22/08/2023 11:27:33", "22/09/2023 11:27:33",
                        "12 High Balcony, Central Park West NYC", "07432343457", "Letter", true, false, false, false, true,
                        "The heads of my company keep trying to get me to sign away my rights. I know something suspicious is afoot!", "My fiance keeps running off.", true),

                new Complaint(3L, "Melvin Potter", "Betsy Beatty", "34523-RGL-171", 6978L, "Becky Blake",
                        "31/10/2023 20:03:47", "05/11/2023 20:03:47", "31/11/2023 20:03:47", "31/12/2023 20:03:47",
                        "Costume Shop, Hell's Kitchen NYC", "07986475936", "Webchat", true, true, false, false, true,
                        "I am being prosecuted for someone else's crimes!", "They all think I'm still bad.", true)
        ));
    }

    public static ComplaintCreator getInstance(){
        if (singleton == null){
            singleton = new ComplaintCreator();
        }
        return singleton;
    }

    public List<Complaint> getComplaints(){
        return complaints;
    }

    public Complaint getComplaint(Long id){
        return complaints.stream().filter(complaint ->
                complaint.getId().equals(id)).findFirst().orElse(null);
    }

    public void submitComplaint(Complaint complaint){
        Long maxId =
                complaints.stream().mapToLong(Complaint::getId).max().orElse(0L);
        maxId++;
        complaint.setId(maxId);
        complaints.add(complaint);

        if (complaint.getDissatisfaction() == false){
            complaint.setIsRegulatory(true);
        }
    }
}
