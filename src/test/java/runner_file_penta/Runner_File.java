package runner_file_penta;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features={"C:\\Users\\Prashanth\\Documents\\workspace-spring-tools-for-eclipse-4.32.2.RELEASE\\Pentalife\\Features_Penta\\Registration.feature", 
				"C:\\Users\\Prashanth\\Documents\\workspace-spring-tools-for-eclipse-4.32.2.RELEASE\\Pentalife\\Features_Penta\\Login_Penta.feature",
				"C:\\Users\\Prashanth\\Documents\\workspace-spring-tools-for-eclipse-4.32.2.RELEASE\\Pentalife\\Features_Penta\\Search.feature"},
		
		glue= {"step_defination_penta"},
		dryRun=false,
				monochrome = true,
			    plugin = {
			        "pretty",
			        "html:reports/cucumber-html-report.html",
			        "json:reports/cucumber.json",
			        "junit:reports/cucumber.xml"
			    }
		)

public class Runner_File extends AbstractTestNGCucumberTests {

}
