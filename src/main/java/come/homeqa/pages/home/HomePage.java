package come.homeqa.pages.home;

import come.homeqa.core.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {
    public HomePage(WebDriver driver) {
        super(driver);
    }

    @FindBy(css = "a[href='/javascript_alerts']")
    WebElement javaAlerts;

    public HomePage selectJavaScriptAlerts() {
        click(javaAlerts);
        return new HomePage(driver);
    }

    @FindBy(css = "a[href='/nested_frames']")
    WebElement nestedFrames;

    public HomePage selectNestedFrames() {
        click(nestedFrames);
        return new HomePage(driver);
    }

    @FindBy(css = "a[href='/upload']")
    WebElement fileUpload;

    public HomePage selectFileUpload() {
        click(fileUpload);
        return new HomePage(driver);
    }
}
