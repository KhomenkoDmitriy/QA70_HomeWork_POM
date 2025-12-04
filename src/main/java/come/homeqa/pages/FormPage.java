package come.homeqa.pages;

import come.homeqa.core.BasePage;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class FormPage extends BasePage {
    public FormPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(css = "#file-upload")
    WebElement addFile;

    public FormPage uploadFile(String filePath) {
        addFile.sendKeys(filePath);

        return this;
    }

    @FindBy(css = "#file-submit")
    WebElement fileSubmit;

    public FormPage submitFile() {
        click(fileSubmit);
        return this;
    }

    @FindBy(css = "div[class='example'] h3")
    WebElement uploadedFiles;

    public FormPage verifyUploader(String successTitle) {
        Assertions.assertTrue(shouldHaveText(uploadedFiles,successTitle,5));

        return this;
    }
}
