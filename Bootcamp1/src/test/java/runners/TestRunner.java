package runners;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
    features ="src/test/resources/features",
//    		"C:/Users/LENOVO/eclipse-workspace/Bootcamp1/src/test/resources/features"
    glue = {"stepdefinitions", "utils"},
    tags = "@Negative",
    plugin = {"pretty", "html:target/report/cucumber-reports.html"},
    monochrome = true
)
public class TestRunner {

}
