package legalAndGeneral.complaintTool.complaints;

import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Class to sort the list of complaints into two, regulatory and non-regulatory
// Then sort each list by date (oldest first).
@Service
public class dateRegSorter {

    // This will be called by the ComplaintService implementation to sort the list of complaints into reg and non reg
    // and then sort each list by date and return both
    // Different from sortOneList() as it sorts two lists and returns a HashMap of lists instead of just one list.
    public Map sortBothLists(List<Complaint> unsortedList){
        // HashMap stores two lists, one for registered complaints and one for non-registered complaints.
        Map<String,List<Complaint>> sortedComplaints = new HashMap();

        // Lists used to store complaints sorted by regulatory status but before date sort (hence the pre in the name)
        List<Complaint> preRegList = new ArrayList<>();
        List<Complaint> preNonRegList = new ArrayList<>();

        // Sort into regulatory and non-regulatory lists.
        if(unsortedList != null){
            for(int j=0; j < unsortedList.size(); j++){
                if(unsortedList.get(j).getIsRegulatory()){
                    preRegList.add(unsortedList.get(j));
                } else {
                    preNonRegList.add(unsortedList.get(j));
                }
            }
        } else {
            // Return an empty map of lists in case there somehow are no complaints.
            // Obviously should never happen but just in case.
            Map<String,List<Complaint>> emptyList = new HashMap();
            List<Complaint> postRegList = new ArrayList<>();
            List<Complaint> postNonRegList = new ArrayList<>();
            sortedComplaints.put("regList", postRegList);
            sortedComplaints.put("nonRegList", postNonRegList);
            return emptyList;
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

    // This will be called by the ComplaintService implementation to filter the list of complaints into either reg or non reg
    // and then return the desired list ordered by date
    // Different from sortBothLists() as it sorts it into one list and returns a list instead of a hashmap of lists.
    public List<Complaint> sortOneList(List<Complaint> unsortedList, boolean isRegulatory){

        List<Complaint> preDateSortList = new ArrayList<>();

        // Takes only the desired regulatory status from the list of complaints.
        if(unsortedList != null){
            if (isRegulatory){
                for(int j=0; j < unsortedList.size(); j++) {
                    if (unsortedList.get(j).getIsRegulatory()) {
                        preDateSortList.add(unsortedList.get(j));
                    }
                }
            } else {
                for(int i=0; i < unsortedList.size(); i++){
                    if(!unsortedList.get(i).getIsRegulatory()){
                        preDateSortList.add(unsortedList.get(i));
                    }
                }
            }
        } else {
            // Return an empty list in case there somehow are no complaints.
            // Obviously should never happen but just in case.
            List<Complaint> emptyList = new ArrayList<>();
            return emptyList;
        }

        // List used to store complaints after being sorted by date
        // The date sorting is done by the sortByDate method.
        List<Complaint> postDateSortList = sortByDate(preDateSortList);

        return postDateSortList;
    }

    // Will take a list of complaints and sort them by date.
    // This is achieved by turning them into a date object and then comparing them using the compareTo method.
    public List<Complaint> sortByDate(List<Complaint> unDateSortedList){

        List<Complaint> sortedList = new ArrayList<>();

        // Used to turn the string into a date object for comparison.
        SimpleDateFormat dateFormatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

        // Needs to be in try catch block as the parse method can throw an exception.
            try {
                // This double for loop will go over each element in the list, find the oldest date and add it to the sorted list.
                // Then it will remove it from the unsorted list, so it won't be found again.
                // This will be repeated until the unsorted list is empty.
                for(int j=0; j < unDateSortedList.size(); j++) {
                    int highestNumber = -1;
                    Date date = null;
                    Date highestDate = null;
                    for (int i=0; i < unDateSortedList.size(); i++) {
                        // Get the date at the current index and the highest date found so far (starting 0)

                        // Skip the null values in the list
                        if(highestDate == null && unDateSortedList.get(i) != null){
                            highestNumber = i;
                            highestDate = dateFormatter.parse(unDateSortedList.get(highestNumber).getDateLogged());
                            date = dateFormatter.parse(unDateSortedList.get(i).getDateLogged());
                        } else if(unDateSortedList.get(i) != null){
                            date = dateFormatter.parse(unDateSortedList.get(i).getDateLogged());
                        }
                        
                        // Compare it to the current highest, function returns 1 if it's higher, 0 if equal and -1 if lower.
                        if (unDateSortedList.get(i) != null) {
                            // Higher
                            if (date.compareTo(highestDate) > 0) {
                                highestNumber = i;
                            }
                        }
                    }

                    // Add to the sorted list, and remove from the unsorted
                    sortedList.add(unDateSortedList.get(highestNumber));
                    unDateSortedList.set(highestNumber, null);
                }
                // Adds the final remaining (most recent) complaint to the sorted list.
                for (int x=0; x < unDateSortedList.size(); x++){
                    if (unDateSortedList.get(x) != null){
                        sortedList.add(unDateSortedList.get(x));
                        break;
                    }
                }
            // Should never run as long as all data we use is in the correct format.
            } catch (ParseException e) {
                System.out.println("Error parsing date");
            }

        return sortedList;
    }
}
