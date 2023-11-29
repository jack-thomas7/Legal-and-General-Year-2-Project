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
     @Size(min = 3, max = 25, message = "Please input the complainant's name (MAX 25 characters)!") private String complainantName;
    @Size(max = 25, message = "Invalid policy holder name: Please enter no more than 25 characters!") private String policyHolder;
    // Validated to follow format (5 digits)-(3 letters)-(3 digits) e.g. 12345-ABC-123
    @Pattern(regexp = "([0-9]{5})-([A-Z]{3})-([0-9]{3})", message = "Please input the complaint's policy number (Format: 12345-ABC-123)!") private String policyNumber;
    @Size(min = 3, max = 25, message = "Please input the complaint's handler name (MAX 25 characters)!") private String handlerName;
    private String dateLogged;
    private String fiveDayDue;
    private String fourWeekDue;
    private String eightWeekDue;
    @Size(min = 3, max = 20, message = "Please input the complainant's street name (MAX 20 characters)!") private String street;
    @Size(min = 1, max = 5, message = "Please input the complainant's house number!") private String houseNumber;
    @Size(min = 3, max = 30, message = "Please input the complainant's city (MAX 30 characters)!") private String city;
    @Pattern(regexp = "^([A-Z]{2})([0-9]{2}) [0-9]([A-Z]{2})$", message = "Invalid postcode (Format: AB12 3CD)!") private String postcode;
    private String complainantAddress;
    // Validated to follow format of eleven-digit number beginning with '07'.
    @Pattern(regexp = "^(07)[0-9]{9}$", message = "Please input the complainant's telephone number (11 digits starting with '07')!") private String telephoneNumber;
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
        this(0L, "", "", "", "admin", LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")), addDays(5), addDays(28), addDays(56),"", "", "", "", "", "", "", false, false, false, false, false, "", "", true);
    }

    static public String addDays(Integer days) {
        return LocalDateTime.now().plusDays(days).format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
    }

    // Getter Methods

    public Long getComplaintReference() {
        return complaintReference;
    }

    public String getComplainantName() {
        return complainantName;
    }

    public String getPolicyHolder() {
        return policyHolder;
    }

    public String getPolicyNumber() {
        return policyNumber;
    }

    public String getHandlerName() {
        return handlerName;
    }

    public String getDateLogged() {
        return dateLogged;
    }

    public String getFiveDayDue() {
        return fiveDayDue;
    }

    public String getFourWeekDue() {
        return fourWeekDue;
    }

    public String getEightWeekDue() {
        return eightWeekDue;
    }

    public String getStreet() {
        return street;
    }

    public String getHouseNumber() {
        return houseNumber;
    }

    public String getCity() {
        return city;
    }

    public String getPostcode() {
        return postcode;
    }

    public String getComplainantAddress() {
        return complainantAddress;
    }

    public String getTelephoneNumber() {
        return telephoneNumber;
    }

    public String getMethodLogged() {
        return methodLogged;
    }

    public Boolean getDistress() {
        return distress;
    }

    public Boolean getInconvenience() {
        return inconvenience;
    }

    public Boolean getFinancialLoss() {
        return financialLoss;
    }

    public Boolean getDissatisfaction() {
        return dissatisfaction;
    }

    public Boolean getIsRegulatory() {
        return isRegulatory;
    }

    public String getFCA_Comment() {
        return FCA_Comment;
    }

    public String getComments() {
        return comments;
    }

    public Boolean getIsOpen() {
        return isOpen;
    }

}