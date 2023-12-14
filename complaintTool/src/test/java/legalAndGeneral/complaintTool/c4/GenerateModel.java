package legalAndGeneral.complaintTool.c4;

import com.structurizr.Workspace;
import com.structurizr.analysis.ComponentFinder;
import com.structurizr.analysis.ReferencedTypesSupportingTypesStrategy;
import com.structurizr.analysis.SpringComponentFinderStrategy;
import com.structurizr.analysis.StructurizrAnnotationsComponentFinderStrategy;
import com.structurizr.api.StructurizrClient;
import com.structurizr.model.*;
import com.structurizr.view.*;
import org.junit.jupiter.api.Test;

public class GenerateModel {

    private final static int WORKSPACE_ID = 88313;
    private final static String API_KEY = "c32224bc-e87e-4ea3-af88-0efc4977aa4e";
    private final static String API_SECRET = "49e4ae0c-5f9a-4cf9-a248-91c91ed1ffb5";

    // Test generates the Structurizr diagram when ran.
    @Test
    public void generateModel() throws Exception {
        //set up workspace and model
        // these are the core objects of our
        Workspace workspace = new Workspace("Legal & General Complaint Repository", "Team 9's complaint repository developed for Legal & General - 2023.");

        Model model = workspace.getModel();

        // create the basic model (the stuff we can't get from the code)
        SoftwareSystem complaintRepository = model.addSoftwareSystem("Complaint Repository","Online system where employees of Legal & General log complaints.");
        Person admin = model.addPerson("Administrator", "The highest level of authority on the site. Can submit, view, update and delete complaints.");
        Person assessorT1 = model.addPerson("Assessor | Tier 2", "Employee who can submit new complaints and view and update complaint information.");
        Person assessorT2 = model.addPerson("Assessor | Tier 1", "Employee who can submit new complaints and view complaint details.");
        Person customer = model.addPerson("Customer", "A non-employee who can only view information related to their complaints.");
        admin.uses(complaintRepository, "Uses");
        assessorT1.uses(complaintRepository, "Uses");
        assessorT2.uses(complaintRepository, "Uses");
        customer.uses(complaintRepository, "Uses");

        Container webApplication = complaintRepository.addContainer("Spring Boot Application", "The Web Application.", "Embedded Web Container. Tomcat 7.0");
        Container relationalDatabase = complaintRepository.addContainer(
                "Relational Database", "Stores complaint details and user information.", "MySQL");
        admin.uses(webApplication, "Uses", "HTTP");
        assessorT1.uses(webApplication, "Uses", "HTTP");
        assessorT2.uses(webApplication, "Uses", "HTTP");
        customer.uses(webApplication, "Uses", "HTTP");
        webApplication.uses(relationalDatabase, "Reads from and writes to","JDBC, port 3306");

        // and now automatically find all Spring @Controller, @Component, @Service and @Repository components
        ComponentFinder componentFinder = new ComponentFinder(
                webApplication,"legalAndGeneral.complaintTool",
                new SpringComponentFinderStrategy(
                        new ReferencedTypesSupportingTypesStrategy()
                ));
        componentFinder.findComponents();

        // Scans for @UsedByPerson
        ComponentFinder componentFinderByAnnotation = new ComponentFinder(
            webApplication,"legalAndGeneral.complaintTool",
            new StructurizrAnnotationsComponentFinderStrategy()
        );
        componentFinderByAnnotation.findComponents();

        // Connects @Repository annotations to database
        webApplication.getComponents().stream()
                .filter(c ->
                        c.getTechnology().equals(SpringComponentFinderStrategy.SPRING_REPOSITORY))
                .forEach(c -> c.uses(relationalDatabase, "Reads from and writes to", "JDBC")
                );

        // Creates views
        ViewSet viewSet = workspace.getViews();
        SystemContextView contextView =viewSet.createSystemContextView(complaintRepository, "context", "The System Context diagram for the Complaint Repository system.");
        contextView.addAllSoftwareSystems();
        contextView.addAllPeople();
        contextView.enableAutomaticLayout();
        ContainerView containerView = viewSet.createContainerView(complaintRepository,"containers", "The Containers diagram for the Complaint Repository system.");
        containerView.addAllPeople();
        containerView.addAllSoftwareSystems();
        containerView.addAllContainers();
        containerView.enableAutomaticLayout();
        ComponentView componentView =viewSet.createComponentView(webApplication, "components", "The Components diagram for the Complaint Repository application.");
        componentView.addAllComponents();
        componentView.addAllPeople();
        componentView.add(relationalDatabase);
        componentView.enableAutomaticLayout();

        // Adds tags
        complaintRepository.addTags("Legal & General Complaint Repository 2023");
        webApplication.getComponents().stream().filter(c ->c.getTechnology().equals(SpringComponentFinderStrategy.SPRING_MVC_CONTROLLER)).forEach(c -> c.addTags("Spring MVC Controller"));
        webApplication.getComponents().stream().filter(c ->c.getTechnology().equals(SpringComponentFinderStrategy.SPRING_MVC_CONTROLLER)).forEach(c -> c.addTags("Spring REST Controller"));
        webApplication.getComponents().stream().filter(c ->c.getTechnology().equals(SpringComponentFinderStrategy.SPRING_SERVICE)).forEach(c -> c.addTags("Spring Service"));
        webApplication.getComponents().stream().filter(c ->c.getTechnology().equals(SpringComponentFinderStrategy.SPRING_REPOSITORY)).forEach(c -> c.addTags("Spring Repository"));
        relationalDatabase.addTags("Database");

        // Styles the diagram
        Styles styles = viewSet.getConfiguration().getStyles();
        styles.addElementStyle("Legal & General 2023").background("#6CB33E").color("#ffffff");
        styles.addElementStyle(Tags.PERSON).background("#519823").color("#ffffff").shape(Shape.Person);
        styles.addElementStyle(Tags.CONTAINER).background("#91D366").color("#ffffff");
        styles.addElementStyle("Database").shape(Shape.Cylinder);styles.addElementStyle("Spring REST Controller").background("#D4FFC0").color("#000000");
        styles.addElementStyle("Spring MVC Controller").background("#D4F3C0").color("#000000");
        styles.addElementStyle("Spring Service").background("#6CB33E").color("#000000");
        styles.addElementStyle("Spring Repository").background("#95D46C").color("#000000");

        // Sends the information to Structurizr
        StructurizrClient structurizrClient = new StructurizrClient(API_KEY,API_SECRET);
        structurizrClient.putWorkspace(WORKSPACE_ID, workspace);
    }

}
