package legalAndGeneral.complaintTool.complaints;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Data
@AllArgsConstructor
public class Complaint {
    private Long complaintReference;
    @NotEmpty(message = "Please input the complainant's name!") private String complainantName;
    private String policyHolder;
    // Validated to follow format (5 digits)-(3 letters)-(3 digits) e.g. 12345-ABC-123
    @Pattern(regexp = "([0-9]{5})-([A-Z]{3})-([0-9]{3})", message = "Please input the complaint's policy number (Format: 12345-ABC-123)!") private String policyNumber;
    @NotEmpty(message = "Please input the complaint's handler name!") private String handlerName;
    private String dateLogged;
    private String fiveDayDue;
    private String fourWeekDue;
    private String eightWeekDue;
    @NotEmpty(message = "Please input the complainant's address!") private String complainantAddress;
    // Validated to follow format of eleven-digit number beginning with '07'.
    @Pattern(regexp = "^(07)[0-9]{9}$", message = "Please input the complainant's telephone number (starting with '07')!") private String telephoneNumber;
    private String methodLogged;
    private Boolean distress;
    private Boolean inconvenience;
    private Boolean financialLoss;
    private Boolean dissatisfaction;
    private Boolean isRegulatory;
    @Size(min = 10, max = 250, message = "Invalid FCA Comment: Please enter at  least 10 characters & no more than 250 characters!") private String FCA_Comment;
    @Size(max = 250, message = "Please enter no more than 250 characters!") private String comments;
    private Boolean isOpen;

    public Complaint(){
        this(0L, "", "", "", "admin", LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")), addDays(5), addDays(28), addDays(56),"", "", "", false, false, false, false, false, "", "", true);
    }

    static public String addDays(Integer days) {
        return LocalDateTime.now().plusDays(days).format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
    }
}