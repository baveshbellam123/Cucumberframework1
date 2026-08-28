package TestRunner;




@CucumberOptions(

        features =
                "src/test/resources/Features",

        glue = {
                "com.Stepdefinitions",
                "com.Hooks"
        },

        plugin = {

                "pretty",

                "html:target/cucumber-report.html",

                "json:target/cucumber.json"
        },

        monochrome = true,

        publish = false

)

public class TestRunner extends AbstractCucumberTestngtests{
	
	
}



