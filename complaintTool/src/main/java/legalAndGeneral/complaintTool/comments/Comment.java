package legalAndGeneral.complaintTool.comments;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Data
@AllArgsConstructor
public class Comment {
    private Long commentID;

    private Long complaintReference;

    @NotEmpty
    private String username;

    @Size(min = 10, max = 500, message = "Invalid comment: Please enter at least 3 characters & no more than 500 characters!")
    private String complaintComment;

    private String dateCommented;

    public Comment() {
        this(0L, 0L, "", "", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
    }
}

