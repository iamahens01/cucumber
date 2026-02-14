package cucumberOptions;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features= {"src//test//java//features"},
glue= {"stepDefinations","hooks"},tags="@hook1")


public class TestRunner extends AbstractTestNGCucumberTests {

}
