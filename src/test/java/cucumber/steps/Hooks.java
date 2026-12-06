package cucumber.steps;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.BeforeStep;
import io.cucumber.java.Scenario;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class Hooks extends BaseStepdefs {
  @Before
  public void beforeScenario(Scenario scenario ) {
    LOGGER.info("====================== Before Scenario: {} ======================", scenario.getName());
  }

  @After
  public void afterScenario(Scenario scenario) {
    webUI.closeBrowser();
    LOGGER.info("=====================After Scenario: {} ==========================", scenario.getName());
  }

  @BeforeAll
  public static void beforeAllScenario() {
    LOGGER.info("---------------------Before all scenarios--------------------------------");
  }

  @AfterAll
  public static void afterAllScenario() {
    LOGGER.info("---------------------After all scenarios--------------------------------");
  }

  @BeforeStep
  public void beforeStep() {
    LOGGER.info("----------------------Before step-------------------------------");
  }

  @AfterStep
  public void afterStep() {
    LOGGER.info("----------------------After step-------------------------------");
  }

}
