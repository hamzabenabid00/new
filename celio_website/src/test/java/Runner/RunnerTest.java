

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = { "src/test/resources/features/ajoutpanier.feature" },   // ← runs every .feature file in the folder
    glue = "StepDef",
    plugin = {
        "pretty",
        "html:target/cucumber-report.html",
    }
)
public class RunnerTest {
}