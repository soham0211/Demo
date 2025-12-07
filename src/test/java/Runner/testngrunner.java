package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
	    features = "src/test/java/Feature",
	    glue = "Stepdefination",
	    monochrome = true,
	    tags = "@smoke or @sanity",
	    dryRun =true,
	    plugin= {"pretty","html:target/cucumber.html"}
	)
public class testngrunner extends AbstractTestNGCucumberTests {

}
