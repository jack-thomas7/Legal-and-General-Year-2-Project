package legalAndGeneral.complaintTool.complaints;

import legalAndGeneral.complaintTool.users.CustomerComplaint;
import legalAndGeneral.complaintTool.users.User;
import legalAndGeneral.complaintTool.users.UserComplaints;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Repository
public class ComplaintRepositoryImpl implements ComplaintRepository{
    private JdbcTemplate jdbc;
    private RowMapper<Complaint> complaintMapper;

    public ComplaintRepositoryImpl(JdbcTemplate jdbc){
        this.jdbc = jdbc;
        setComplaintMapper();
    }

    private void setComplaintMapper(){
        complaintMapper = (rs, i) -> new Complaint(
                rs.getLong("complaintReference"),
                rs.getString("complainantName"),
                rs.getString("policyHolder"),
                rs.getString("policyNumber"),
                rs.getString("handlerName"),
                rs.getString("dateLogged"),
                rs.getString("fiveDayDue"),
                rs.getString("fourWeekDue"),
                rs.getString("eightWeekDue"),
                rs.getString("dateSubmitted"),
                rs.getString("dateResolved"),
                rs.getString("street"),
                rs.getString("houseNumber"),
                rs.getString("city"),
                rs.getString("postcode"),
                rs.getString("complainantAddress"),
                rs.getString("telephoneNumber"),
                rs.getString("methodLogged"),
                rs.getBoolean("distress"),
                rs.getBoolean("inconvenience"),
                rs.getBoolean("financialLoss"),
                rs.getBoolean("dissatisfaction"),
                rs.getBoolean("isRegulatory"),
                rs.getString("FCA_Comment"),
                rs.getString("additionalComments"),
                rs.getBoolean("isOpen")
        );
    }

    public List<Complaint> getComplaints(){
        String sql ="select * from complaints";
        return jdbc.query(sql, complaintMapper);
    }

    public Complaint getComplaint(Long reference){
        String sql ="select * from complaints where complaintReference = ?";
        return jdbc.queryForObject(sql, complaintMapper, reference);
    }

    public Integer getHighestReference(){
        String sql = "select MAX(complaintReference) FROM complaints";
        return jdbc.queryForObject(sql, Integer.class);
    }

    public void submitComplaint(Complaint complaint){
        String complaintInsertSQL = "insert into complaints " +
                                    "(complainantName, policyHolder, policyNumber, handlerName, " +
                                    "dateLogged, fiveDayDue, fourWeekDue, eightWeekDue, dateSubmitted, " +
                                    "dateResolved, street, houseNumber, city, postcode, " +
                                    "complainantAddress, telephoneNumber, methodLogged, distress, " +
                                    "inconvenience, financialLoss, dissatisfaction, isRegulatory, " +
                                    "FCA_Comment, additionalComments, isOpen) " +
                                    " values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        jdbc.update(
                complaintInsertSQL,
                complaint.getComplainantName(),
                complaint.getPolicyHolder(),
                complaint.getPolicyNumber(),
                complaint.getHandlerName(),
                complaint.getDateLogged(),
                complaint.getFiveDayDue(),
                complaint.getFourWeekDue(),
                complaint.getEightWeekDue(),
                complaint.getDateSubmitted(),
                complaint.getDateResolved(),
                complaint.getStreet(),
                complaint.getHouseNumber(),
                complaint.getCity(),
                complaint.getPostcode(),
                complaint.getComplainantAddress(),
                complaint.getTelephoneNumber(),
                complaint.getMethodLogged(),
                complaint.getDistress(),
                complaint.getInconvenience(),
                complaint.getFinancialLoss(),
                complaint.getDissatisfaction(),
                complaint.getIsRegulatory(),
                complaint.getFCA_Comment(),
                complaint.getAdditionalComments(),
                complaint.getIsOpen()
        );

        storeOriginalPolicyNumber(complaint.getComplaintReference()); // Inserts the policy number into the database so that it can be unlinked.
    }

    public void deleteComplaint(Long reference) {
        String deleteUserComplaintsSQL = "delete from user_complaints where complaintReference = ?";
        String sql1 = "delete from comments where complaintReference = ?"; // Must be deleted from comments table first due to foreign key issue.
        String sql2 = "delete from originalPolicyNumbers where complaintReference = ?";
        String sql3 = "delete from user_complaints where complaintReference = ?";
        String sql4 = "delete from complaints where complaintReference = ?";
        jdbc.update(sql1, reference);
        jdbc.update(sql2, reference);
        jdbc.update(sql3, reference);
        jdbc.update(sql4, reference);
    }

    public void submitExistingComplaint(Complaint existingComplaint){
        String complaintUpdateSQL = "UPDATE complaints " +
        "SET " +
                "complainantName = ?, " +
                "policyHolder = ?, " +
                "policyNumber = ?, " +
                "handlerName = ?, " +
                "dateLogged = ?, " +
                "fiveDayDue = ?, " +
                "fourWeekDue = ?, " +
                "eightWeekDue = ?, " +
                "dateSubmitted = ?, " +
                "dateResolved = ?, " +
                "postcode = ?, " +
                "complainantAddress = ?, " +
                "telephoneNumber = ?, " +
                "methodLogged = ?, " +
                "distress = ?, " +
                "inconvenience = ?, " +
                "financialLoss = ?, " +
                "dissatisfaction = ?, " +
                "isRegulatory = ?, " +
                "FCA_Comment = ?," +
                "additionalComments = ?," +
                "isOpen = ? " +
                "WHERE complaintReference = ?";
        jdbc.update(
                complaintUpdateSQL,
                existingComplaint.getComplainantName(),
                existingComplaint.getPolicyHolder(),
                existingComplaint.getPolicyNumber(),
                existingComplaint.getHandlerName(),
                existingComplaint.getDateLogged(),
                existingComplaint.getFiveDayDue(),
                existingComplaint.getFourWeekDue(),
                existingComplaint.getEightWeekDue(),
                existingComplaint.getDateSubmitted(),
                existingComplaint.getDateResolved(),
                existingComplaint.getPostcode(),
                existingComplaint.getComplainantAddress(),
                existingComplaint.getTelephoneNumber(),
                existingComplaint.getMethodLogged(),
                existingComplaint.getDistress(),
                existingComplaint.getInconvenience(),
                existingComplaint.getFinancialLoss(),
                existingComplaint.getDissatisfaction(),
                existingComplaint.getIsRegulatory(),
                existingComplaint.getFCA_Comment(),
                existingComplaint.getAdditionalComments(),
                existingComplaint.getIsOpen(),
                existingComplaint.getComplaintReference()
        );
    }

    // Closes complaint if it is open and vice versa.
    public void closeComplaint(Long reference){
        String currentDate = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")); // Captures current date.
        String sqlClose = "UPDATE complaints SET isOpen = false WHERE complaintReference = ?"; // Sets isOpen false.
        String sqlResolve = "UPDATE complaints SET dateResolved = ? WHERE complaintReference = ?"; // Sets dateResolved to the current date.
        String sqlOpen = "UPDATE complaints SET isOpen = true WHERE complaintReference = ?"; // Sets isOpen true.
        String sqlUnresolved = "UPDATE complaints SET dateResolved = 'Unresolved.' WHERE complaintReference = ?"; // Marks dateResolved as unresolved.
        if(getComplaint(reference).getIsOpen()){
            jdbc.update(sqlClose, reference);
            jdbc.update(sqlResolve, currentDate, reference);
        }else{
            jdbc.update(sqlOpen, reference);
            jdbc.update(sqlUnresolved, reference);
        }
    }

    public void updateComplaint(Complaint complaint) {
        // Find the existing complaint
        Complaint existingComplaint = getComplaint(complaint.getComplaintReference());
        if (existingComplaint != null) {
            existingComplaint.setComplaintReference(complaint.getComplaintReference());
            existingComplaint.setComplainantName(complaint.getComplainantName());
            existingComplaint.setPolicyHolder(complaint.getPolicyHolder());
            existingComplaint.setPolicyNumber(complaint.getPolicyNumber());
            existingComplaint.setHandlerName(complaint.getHandlerName());
            existingComplaint.setDateLogged(complaint.getDateLogged());
            existingComplaint.setFiveDayDue(complaint.getFiveDayDue());
            existingComplaint.setFourWeekDue(complaint.getFourWeekDue());
            existingComplaint.setEightWeekDue(complaint.getEightWeekDue());
            existingComplaint.setPostcode(complaint.getPostcode());
            existingComplaint.setComplainantAddress(complaint.getComplainantAddress());
            existingComplaint.setTelephoneNumber(complaint.getTelephoneNumber());
            existingComplaint.setMethodLogged(complaint.getMethodLogged());
            existingComplaint.setDistress(complaint.getDistress());
            existingComplaint.setInconvenience(complaint.getInconvenience());
            existingComplaint.setFinancialLoss(complaint.getFinancialLoss());
            existingComplaint.setDissatisfaction(complaint.getDissatisfaction());
            existingComplaint.setIsRegulatory(complaint.getIsRegulatory());
            // Save the updated complaint
            submitExistingComplaint(existingComplaint);
        }
    }

    // Saves the old policy number so the complaint can be unlinked (deletes any previous entries first to avoid duplicates.
    public void storeOriginalPolicyNumber(Long reference){
        String removePreviousPolicyNumber = "DELETE FROM originalPolicyNumbers WHERE complaintReference = ?";
        String storeOldPolicyNumber = "INSERT INTO originalPolicyNumbers (complaintReference, originalPolicyNumber) values (?,?)";

        String originalPolicyNumber = getComplaint(reference).getPolicyNumber();
        System.out.println("Stored original policy number for Reference #" + reference + ": " + originalPolicyNumber);

        jdbc.update(removePreviousPolicyNumber, reference);
        jdbc.update(storeOldPolicyNumber, reference, originalPolicyNumber);
    }

    public void linkComplaints(Long reference, String policyNumber){
        String sql = "UPDATE complaints SET policyNumber = ? WHERE complaintReference = ?";
        storeOriginalPolicyNumber(reference);
        jdbc.update(sql, policyNumber, reference);
    }

    public List<Complaint> getLinkedComplaints(String policyNumber){
        String sql ="select * from complaints where policyNumber = ?";
        return jdbc.query(sql, complaintMapper, policyNumber);
    }

    public String getOriginalPolicyNumber(Long reference){
        String sql =  "SELECT originalPolicyNumber FROM originalPolicyNumbers WHERE complaintReference = ?";
        return jdbc.queryForObject(sql, String.class, reference);
    }

    public void unlinkComplaint(Long reference){
        String originalPolicyNumber = getOriginalPolicyNumber(reference);
        String sql = "UPDATE complaints SET  policyNumber = ? WHERE complaintReference = ?";
        jdbc.update(sql, originalPolicyNumber, reference);
    }
}
