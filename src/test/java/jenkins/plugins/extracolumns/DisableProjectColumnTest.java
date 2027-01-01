package jenkins.plugins.extracolumns;

import static org.junit.Assert.assertEquals;

import hudson.model.FreeStyleProject;
import hudson.model.ListView;
import java.util.List;
import org.htmlunit.html.HtmlButton;
import org.junit.Rule;
import org.junit.Test;
import org.jvnet.hudson.test.JenkinsRule;

public class DisableProjectColumnTest {

    @Rule
    public JenkinsRule j = new JenkinsRule();

    @Test
    public void buttonExposesCurrentProjectState() throws Exception {
        FreeStyleProject project = j.createFreeStyleProject();
        ListView view = new ListView("projects");
        j.jenkins.addView(view);
        view.setColumns(List.of(new DisableProjectColumn()));
        view.add(project);

        try (var client = j.createWebClient().withJavaScriptEnabled(false)) {
            HtmlButton button = client.goTo(view.getUrl()).querySelector("button.ec-toggle-project");
            assertEquals("enabled", button.getAttribute("data-project-state"));

            project.makeDisabled(true);
            button = client.goTo(view.getUrl()).querySelector("button.ec-toggle-project");
            assertEquals("disabled", button.getAttribute("data-project-state"));
        }
    }
}
