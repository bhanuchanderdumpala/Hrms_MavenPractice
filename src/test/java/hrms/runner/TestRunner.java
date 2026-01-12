package hrms.runner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;





@CucumberOptions(
    features = "src/test/resources/login.feature",
    glue = "hrms.stepdefinitions",
    tags = "@TC001Login",
    //tags = "TC002Logout",
    plugin = {"pretty","html:target/cucumber.html"},
    monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {
	
}