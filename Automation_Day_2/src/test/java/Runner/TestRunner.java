package Runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue =   {"Stepdefinitions", "hooks"},
        plugin = {"pretty", "html:target/cucumber-html-report"},
        tags = "@smoke",
        monochrome = true
)
public class TestRunner {
}