package legalAndGeneral.complaintTool.comments;

import legalAndGeneral.complaintTool.comments.Comment;
import legalAndGeneral.complaintTool.comments.CommentRepository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CommentRepositoryImpl implements CommentRepository {
    private final JdbcTemplate jdbc;
    private final RowMapper<Comment> commentMapper;

    public CommentRepositoryImpl(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
        this.commentMapper = (rs, i) -> new Comment(
                rs.getLong("commentID"),
                rs.getLong("complaintReference"),
                rs.getString("username"),
                rs.getString("complaintComment"),
                rs.getString("dateCommented")
        );
    }

    public List<Comment> getComments(Long complaintReference) {
        String sql = "SELECT * FROM comments WHERE complaintReference = ?";
        return jdbc.query(sql, commentMapper, complaintReference);
    }

    public Comment getComment(Long commentID) {
        String sql = "SELECT * FROM comments WHERE commentID = ?";
        return jdbc.queryForObject(sql, commentMapper, commentID);
    }

    public void submitComment(Comment comment) {
        String sql = "INSERT INTO comments (complaintReference, username, complaintComment, dateCommented) VALUES (?, ?, ?, ?)";
        jdbc.update(sql, comment.getComplaintReference(), comment.getUsername(), comment.getComplaintComment(), comment.getDateCommented());
    }

    public void deleteComment(Long commentID) {
        String sql = "DELETE FROM comments WHERE commentID = ?";
        jdbc.update(sql, commentID);
    }
}

