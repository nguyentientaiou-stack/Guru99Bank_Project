package DemoQA;

import common.keywords.WebUI;
import java.io.File;
import net.datafaker.Faker;
import org.testng.asserts.SoftAssert;
import pages.DemoQA.WebTable_Page;
import utils.FileHelper;

public class BaseTest_DemoQA {
  //
  private final static String TEST_DATA_FOLDER = System.getProperty("user.dir") + File.separator + "src" + File.separator + "test" + File.separator + "resources" + File.separator + "test_data";

  String data;
  public void setData(String dataFile) {
    this.data = TEST_DATA_FOLDER + File.separator + dataFile + ".json";
  }
  public String getData() {
    return data;
  }

  //
  WebUI webUI = new WebUI();
  Faker faker = new Faker();
  WebTable_Page webTable_Page = new WebTable_Page(webUI);
  FileHelper fileHelper = new FileHelper();
  SoftAssert softAssert = new SoftAssert();

  //Web tables demoQA URL
  public final String WEB_TABLE_DEMO_URL = "https://demoqa.com/webtables";

}
