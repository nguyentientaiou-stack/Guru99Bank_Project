package pages.DemoQA;

import common.keywords.WebUI;
import java.io.File;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utils.FileHelper;

public class BasePage_DemoQA {

  private final static String OBJECTS_REPO_FOLDER = System.getProperty("user.dir") + File.separator + "src" + File.separator + "test" + File.separator + "resources" + File.separator + "objects_repository" + File.separator + "DemoQA";
  private static final Logger LOGGER = LoggerFactory.getLogger(BasePage_DemoQA.class);

  FileHelper fileHelper = new FileHelper();

  public WebUI webUI;
  public BasePage_DemoQA(WebUI webUI) {
    this.webUI = webUI;
  }

  private String repo;
  public void setRepo(String repoFile)
  {
    this.repo = OBJECTS_REPO_FOLDER + File.separator + repoFile + ".json";
  }

  public String getRepo()
  {
    return repo;
  }

}
