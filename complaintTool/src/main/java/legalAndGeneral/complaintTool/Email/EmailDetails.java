package legalAndGeneral.complaintTool.Email;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor


public class EmailDetails {

    public EmailDetails() {}

    private String recipient;
    private String msgBody;
    private String subject;
}
