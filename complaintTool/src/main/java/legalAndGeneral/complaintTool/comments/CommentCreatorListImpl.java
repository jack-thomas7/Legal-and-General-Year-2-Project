package legalAndGeneral.complaintTool.comments;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentCreatorListImpl implements CommentService {
    @Autowired
    private CommentRepository commentRepository;

    public CommentCreatorListImpl(CommentRepository commentRepository) {
        this.commentRepository = commentRepository;
    }

    public CommentCreatorListImpl() {
        // If needed, you can initialize a list of comments for testing purposes.
        // Example:
        // comments = new ArrayList<>(List.of(
        //        new Comment(1L, 1L, "username", "Comment text", "01/01/2023 12:00:00")
        // ));
    }

    @Override
    public List<Comment> getComments(Long complaintReference) {
        return commentRepository.getComments(complaintReference);
    }

    @Override
    public Comment getComment(Long complaintReference) {
        return commentRepository.getComment(complaintReference);
    }

    @Override
    public void submitComment(Comment comment) {
        commentRepository.submitComment(comment);
    }

    @Override
    public void deleteComment(Long commentID) {
        commentRepository.deleteComment(commentID);
    }
}
