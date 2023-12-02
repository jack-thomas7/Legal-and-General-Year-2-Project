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

        System.out.println(unsortedList.size());
        System.out.println("OG LIST ^ ====================================================");
        System.out.println(preRegList.size());
        System.out.println("AFTER THE DATE SORT ====================================================");
        System.out.println(postRegList.size());

        // Put the fully sorted lists into the HashMap
        sortedComplaints.put("regList", postRegList);
        sortedComplaints.put("nonRegList", postNonRegList);

        return sortedComplaints;

    }

    // Will take a list of complaints and sort them by date.
    // This is achieved by turning them into a date object and then comparing them using the compareTo method.
    public List<Complaint> sortByDate(List<Complaint> unDateSortedList){

        System.out.println("DATE SORTER RECIEVED A LIST OF SIZE : " + unDateSortedList.size());
        List<Complaint> sortedList = new ArrayList<>();

        // Used to turn the string into a date object for comparison.
        SimpleDateFormat dateFormatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

        // Needs to be in try catch block as the parse method can throw an exception.
            try {
                // If there is any data left in the list then it will keep
                // looping through the list until it is empty or last index is reached
                // Not sure if that is actually needed, but it works so I'm not touching it.
                boolean isntEmpty = true;
                for(int j=0; j < unDateSortedList.size(); j++) {
                    if (!isntEmpty) {
                        System.out.println("BREAKING");
                        break;
                    }
                    isntEmpty = false;
                    // This loop finds the object with the oldest date and adds it to the sorted list.
                    // Then removes it from the unsorted list so it won't be found again.
                    int highestNumber = 0;
                    for (int i=0; i < unDateSortedList.size(); i++) {
                        System.out.println("Loop: " + i);
                        Date date = dateFormatter.parse(unDateSortedList.get(i).getDateLogged());
                        Date highestDate = dateFormatter.parse(unDateSortedList.get(highestNumber).getDateLogged());
                        System.out.println("The first date is : " + date);
                        System.out.println("Checking " + i + " highest number is : " + highestNumber);
                        if (unDateSortedList.get(i) != null) {
                            isntEmpty = true;
                            System.out.println("NOT NULL");
                            if (date.compareTo(highestDate) > 0) {
                                highestNumber = i;
                            }
                            else if(date.compareTo(highestDate) < 0) {
                                highestNumber = i - 1;
                            }
                        }
                    }
                    System.out.println("The highest number is : " + highestNumber);
                    sortedList.add(unDateSortedList.get(highestNumber));
                    unDateSortedList.remove(highestNumber);
                }
                // If there is a missed index it will be added
                for (int x=0; x < unDateSortedList.size(); x++){
                    if (unDateSortedList.get(x) != null){
                        sortedList.add(unDateSortedList.get(x));
                        break;
                    }
                }

            } catch (ParseException e) {
                System.out.println("Error parsing date");
            }

            System.out.println("FINISHED DATE CHECKING");
        return sortedList;
    }
}
