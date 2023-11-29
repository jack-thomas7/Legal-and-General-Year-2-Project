package legalAndGeneral.complaintTool.c4;

import com.structurizr.Workspace;
import com.structurizr.model.Model;
import com.structurizr.model.Person;
import com.structurizr.model.SoftwareSystem;
import org.junit.jupiter.api.Test;

public class GenerateModel {

    private final static int WORKSPACE_ID = 88313;
    private final static String API_KEY = "c32224bc-e87e-4ea3-af88-0efc4977aa4e";
    private final static String API_SECRET = "49e4ae0c-5f9a-4cf9-a248-91c91ed1ffb5";
    @Test
    public void generateModel() throws Exception {
        //set up workspace and model
        // these are the core objects of our
        Workspace workspace = new Workspace("Legal & General Complaint Repository", "Team 9's complaint repository developed for Legal & General - 2023.");

        Model model = workspace.getModel();

        // create the basic model (the stuff we can't get from the code)
        SoftwareSystem complaintRepository = model.addSoftwareSystem("Complaint Repository","Online system where employees of Legal & General log complaints.");
        Person admin = model.addPerson("Administrator", "The highest level of authority on the site.");
        Person assessorT1 = model.addPerson("Assessor | Tier 1", "Employee who can submit new complaints and view and update complaint information.");
        Person assessorT2 = model.addPerson("Assessor | Tier 2", "Employee who can submit new complaints and view complaint details.");

        admin.uses(complaintRepository, "Uses");
        assessorT1.uses(complaintRepository, "Uses");
        assessorT2.uses(complaintRepository, "Uses");
    }

}
