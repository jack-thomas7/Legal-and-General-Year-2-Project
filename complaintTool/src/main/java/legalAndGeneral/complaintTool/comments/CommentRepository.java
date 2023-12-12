package legalAndGeneral.complaintTool.comments;

import legalAndGeneral.complaintTool.comments.Comment;

import java.util.List;

public interface CommentRepository {
    List<Comment> getComments(Long complaintReference);
    Comment getComment(Long commentID);
    void submitComment(Comment comment);
    void deleteComment(Long commentID);
}

