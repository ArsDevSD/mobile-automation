package runners;

import io.cucumber.testng.*;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = "stepdefinitions",
        plugin = {
                "pretty",
                "html:target/extent-reports/report.html",
                "json:target/extent-reports/report.json"
        },
        tags = "@smoke",
        monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {
}