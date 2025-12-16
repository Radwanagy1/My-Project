package Runner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/main/resources/features",
        glue = {"StepDef"},
        plugin = {"io.qameta.allure.cucumber6jvm.AllureCucumber6Jvm"},
        monochrome = true,
        tags = "@BBonus1"
)
public class TestNGrunner extends AbstractTestNGCucumberTests {
}