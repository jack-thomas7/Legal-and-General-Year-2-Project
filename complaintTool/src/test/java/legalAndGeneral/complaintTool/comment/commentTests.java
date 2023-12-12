package legalAndGeneral.complaintTool.comment;

import legalAndGeneral.complaintTool.comments.Comment;
import legalAndGeneral.complaintTool.comments.CommentService;
import legalAndGeneral.complaintTool.complaints.ComplaintController;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.servlet.ModelAndView;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
// ... (imports and annotations)

public class commentTests {

    @Mock
    private CommentService commentService;

    @InjectMocks
    private ComplaintController complaintController;

    @Test
    public void testAddComment() {
        // Mocks the objects
        Comment newComment = new Comment();
        newComment.setComplaintReference(1L);
        newComment.setUsername("testUser");
        newComment.setComplaintComment("Test comment");
        newComment.setDateCommented("2023-12-12");

        // Sets up a mock Authentication object
        Authentication auth = mock(Authentication.class);
        when(auth.getName()).thenReturn("testUser");

        // Sets the mock Authentication object in SecurityContextHolder
        SecurityContextHolder.getContext().setAuthentication(auth);

        LocalDateTime dateCommented = LocalDateTime.now();
        String formattedDate = dateCommented.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));

        // Mocks the CommentService behavior for void method
        doNothing().when(commentService).submitComment(any(Comment.class));

        // Performs the test
        ModelAndView result = complaintController.addComment(1L, "Test comment", null);

        // Gets the URL from the ModelAndView
                String actualUrl = result.getViewName();

        // Verifies that submitComment was called with the correct parameters
                verify(commentService).submitComment(any(Comment.class));

        // Verifies that the URL is as expected
                assertEquals("redirect:/complaints/{reference}", actualUrl);


    }

}

