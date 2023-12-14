package legalAndGeneral.complaintTool.users;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CustomerComplaint {

    // Object to map each complaint belonging to a customer
    // For when a customer logs in and wants to see their complaints on /complaints
    private String userName;
    private long complaintReference;
    private String complainantName;
    private Boolean distress;
    private Boolean inconvenience;
    private Boolean financialLoss;
    private Boolean dissatisfaction;
    private Boolean isOpen;
    private String dateLogged;

}
