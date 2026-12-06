package pages.DemoQA;

import common.keywords.WebUI;
import io.qameta.allure.Step;
import java.util.List;
import model.DemoQA.Employee;
import model.DemoQA.Employee_Builder;
import org.openqa.selenium.WebElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class WebTable_Page extends BasePage_DemoQA {

  private static final Logger LOGGER = LoggerFactory.getLogger(WebTable_Page.class);

  public WebTable_Page(WebUI webUI) {
    super(webUI);
    setRepo("WebTable_Page");
  }

  @Step
  public void openWebTablePage(String browser, String URL) {
    webUI.openBrowser(browser);
    webUI.maximizeWindow();
    webUI.navigateTo(URL);
  }

  @Step
  public void addNewEmployee(Employee employee) {
    webUI.click(fileHelper.findTestObject("BTN_ADD", getRepo()));
    webUI.takeScreenshotWithHighlight(fileHelper.findTestObject("BTN_ADD", getRepo()));
    webUI.inputText(fileHelper.findTestObject("LBL_FIRST_NAME", getRepo()), employee.getFirstName());
    webUI.inputText(fileHelper.findTestObject("LBL_LAST_NAME", getRepo()), employee.getLastName());
    webUI.inputText(fileHelper.findTestObject("LBL_EMAIL", getRepo()), employee.getEmail());
    webUI.inputText(fileHelper.findTestObject("LBL_AGE", getRepo()), employee.getAge());
    webUI.inputText(fileHelper.findTestObject("LBL_SALARY", getRepo()), employee.getSalary());
    webUI.inputText(fileHelper.findTestObject("LBL_DEPARTMENT", getRepo()), employee.getDepartment());
    webUI.takeScreenshot();
    webUI.takeScreenshotWithHighlight(fileHelper.findTestObject("BTN_SUBMIT", getRepo()));
    webUI.click(fileHelper.findTestObject("BTN_SUBMIT", getRepo()));
    webUI.delayInSeconds(3);
  }

  @Step
  public void addNewEmployee(Employee_Builder employee) {
    webUI.click(fileHelper.findTestObject("BTN_ADD", getRepo()));
    webUI.takeScreenshotWithHighlight(fileHelper.findTestObject("BTN_ADD", getRepo()));
    webUI.inputText(fileHelper.findTestObject("LBL_FIRST_NAME", getRepo()), employee.getFirstName());
    webUI.inputText(fileHelper.findTestObject("LBL_LAST_NAME", getRepo()), employee.getLastName());
    webUI.inputText(fileHelper.findTestObject("LBL_EMAIL", getRepo()), employee.getEmail());
    webUI.inputText(fileHelper.findTestObject("LBL_AGE", getRepo()), employee.getAge());
    webUI.inputText(fileHelper.findTestObject("LBL_SALARY", getRepo()), employee.getSalary());
    webUI.inputText(fileHelper.findTestObject("LBL_DEPARTMENT", getRepo()), employee.getDepartment());
    webUI.takeScreenshot();
    webUI.takeScreenshotWithHighlight(fileHelper.findTestObject("BTN_SUBMIT", getRepo()));
    webUI.click(fileHelper.findTestObject("BTN_SUBMIT", getRepo()));
    webUI.delayInSeconds(3);
  }

  @Step
  public boolean shouldNewEmployeeRowAppearOnTheTable(Employee newEmployee) {
    List<WebElement> employees = webUI.findWebElements(fileHelper.findTestObject("EMPLOYEE_ROWS", getRepo()));
    for (WebElement employee : employees) {
      if (employee.getText().contains(newEmployee.getFirstName()) && employee.getText().contains(newEmployee.getLastName()) && employee.getText().contains(newEmployee.getEmail())
          && employee.getText().contains(newEmployee.getAge()) && employee.getText().contains(newEmployee.getSalary()) && employee.getText().contains(newEmployee.getDepartment())) {
        webUI.takeScreenshotWithHighlight(employee);
        return true;
      }
    }
    LOGGER.error("Can't find any new employee matching the information.");
    webUI.takeScreenshot();
    return false;
  }

  @Step
  public boolean shouldNewEmployeeRowAppearOnTheTable(Employee_Builder newEmployee) {
    List<WebElement> employees = webUI.findWebElements(fileHelper.findTestObject("EMPLOYEE_ROWS", getRepo()));
    for (WebElement employee : employees) {
      if (employee.getText().contains(newEmployee.getFirstName()) && employee.getText().contains(newEmployee.getLastName()) && employee.getText().contains(newEmployee.getEmail())
          && employee.getText().contains(newEmployee.getAge()) && employee.getText().contains(newEmployee.getSalary()) && employee.getText().contains(newEmployee.getDepartment())) {
        webUI.takeScreenshotWithHighlight(employee);
        return true;
      }
    }
    LOGGER.error("Can't find any new employee matching the information.");
    webUI.takeScreenshot();
    return false;
  }
}
