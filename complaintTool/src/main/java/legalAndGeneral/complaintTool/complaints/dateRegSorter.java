package legalAndGeneral.complaintTool.complaints;

import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Service
public class dateRegSorter {

    public Map sortLists(List<Complaint> unsortedList){
        // HashMap stores two lists, one for registered complaints and one for non-registered complaints.
        Map<String,List<Complaint>> sortedComplaints = new HashMap();

        // Lists used to store complaints sorted by regulatory status but before date sort
        List<Complaint> preRegList = new ArrayList<>();
        List<Complaint> preNonRegList = new ArrayList<>();

        // Sort into regulatory and non-regulatory lists.
        if(unsortedList != null){
            for(Complaint complaint : unsortedList){
                if(complaint.getIsRegulatory()){
                    preRegList.add(complaint);
                } else {
                    preNonRegList.add(complaint);
                }
            }
        }

        // Lists used to store complaints sorted by date and regulatory status
        // The date sorting is done by the sortByDate method.
        List<Complaint> postRegList = sortByDate(preRegList);
        List<Complaint> postNonRegList = sortByDate(preNonRegList);

        // Put the fully sorted lists into the HashMap
        sortedComplaints.put("regList", postRegList);
        sortedComplaints.put("nonRegList", postNonRegList);

        return sortedComplaints;

    }

    // Will take a list of complaints and sort them by date.
    // This is achieved by turning them into a date object and then comparing them using the compareTo method.
    public List<Complaint> sortByDate(List<Complaint> unsortedList){

        List<Complaint> sortedList = new ArrayList<>();

        // Used to turn the string into a date object for comparison.
        SimpleDateFormat dateFormatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

            try {
                boolean isntEmpty = true;
                for(int j=1; j < unsortedList.size(); j++) {
                    if (isntEmpty = false) {
                        break;
                    }
                    isntEmpty = false;
                    int highestNumber = 0;
                    for (int i=2; i < (unsortedList.size() - 1); i++) {
                        Date date1 = dateFormatter.parse(unsortedList.get(i).getDateLogged());
                        Date date2 = dateFormatter.parse(unsortedList.get(i - 1).getDateLogged());
                        if (unsortedList.get(i) != null) {
                            isntEmpty = true;
                            if (date1.compareTo(date2) > 0) {
                                highestNumber = i;
                            } else {
                                highestNumber = i - 1;
                            }
                        }
                    }
                    sortedList.add(unsortedList.get(highestNumber));
                    unsortedList.remove(highestNumber);
                }

            } catch (ParseException e) {
                System.out.println("Error parsing date");
            }
        return sortedList;
    }
}
