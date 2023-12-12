package legalAndGeneral.complaintTool.complaints;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CustomerComplaint {

    private String userName;
    private long complaintReference;
    private String complainantName;
    private boolean distress;
    private Boolean inconvenience;
    private Boolean financialLoss;
    private Boolean dissatisfaction;
    private Boolean isOpen;
    private String dateLogged;

}
