package runner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

	@CucumberOptions(
	    features = "src/test/resources/Feature/ExcelTestData.feature",
	    glue = {"stepDefinitions","hooks"},
	    plugin = {"pretty"}
	)
	public class TestRunner extends AbstractTestNGCucumberTests {
		
		
	}
	
	
	

