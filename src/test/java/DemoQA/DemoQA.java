package DemoQA;

import static org.testng.Assert.assertTrue;

import model.DemoQA.Employee_Builder;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DemoQA extends BaseTest_DemoQA{

  public DemoQA() {
    super();
  }

  @BeforeTest
  public void beforeTest() {
    webTable_Page.openWebTablePage("Chrome", WEB_TABLE_DEMO_URL);
  }

  @AfterTest
  public void afterTest() {
    webUI.closeBrowser();
  }

  @Test
  public void addNewEmployee()
  {
    String firstName = faker.name().firstName();
    String lastName = faker.name().lastName();
    String email = faker.internet().emailAddress();
    int age = faker.number().numberBetween(22, 60);
    int salary = faker.number().numberBetween(10000, 60000);
    String department = faker.commerce().department();
    /*Employee newEmployee = new Employee(firstName, lastName, Integer.toString(age), email, Integer.toString(salary), department);
    webTable_Page.addNewEmployee(newEmployee);
    assertTrue(webTable_Page.shouldNewEmployeeRowAppearOnTheTable(newEmployee)));*/

    Employee_Builder newEmployee = new Employee_Builder.Builder()
        .setFirstName(firstName)
        .setLastName(lastName)
        .setAge(Integer.toString(age))
        .setEmail(email)
        .setSalary(Integer.toString(salary))
        .setDepartment(department)
        .build();

    webTable_Page.addNewEmployee(newEmployee);
    assertTrue(webTable_Page.shouldNewEmployeeRowAppearOnTheTable(newEmployee));
  }
}
