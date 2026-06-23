package Runner;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
	    features = "src\\test\\resources\\fight1.feature",
	    glue = "stepdef",
	    plugin = {
	        "pretty",
	        "html:target/cucumber-reports/fightticket.html",
	        "json:target/cucumber.json"
	    },
	    monochrome = true
	)


public class runner extends AbstractTestNGCucumberTests{
	@Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
        
	} 

}
