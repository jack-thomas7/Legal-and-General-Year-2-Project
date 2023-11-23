package legalAndGeneral.complaintTool.complaints;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Data
@AllArgsConstructor
public class Complaint {
    private Long id;
    @NotEmpty(message = "Please input the complainant's name!") private String complainantName;
    private String policyHolder;
    private String policyNumber;
    private Long complaintReference;
    private String handlerName;
    private String dateLogged;
    private String fiveDayDue;
    private String fourWeekDue;
    private String eightWeekDue;
    private String complainantAddress;
    private String telephoneNumber;
    private String methodLogged;
    private Boolean distress;
    private Boolean inconvenience;
    private Boolean financialLoss;
    private Boolean dissatisfaction;
    private Boolean isRegulatory;
    private String FCA_Comment;
    private String comments;
    private Boolean isOpen;

    public Complaint(){
        this(0L, "", "", "",0000L, "admin", LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")), " ", " ", " ","", "", "", false, false, false, false, false, "", "", true);
    }
}