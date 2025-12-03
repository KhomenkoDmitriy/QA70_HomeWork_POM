package come.homeqa.pages.alertsFrameWindows;

import come.homeqa.core.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class NestedFramesPage extends BasePage {
    public NestedFramesPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(name = "frame-top")
    WebElement frameTop;
    @FindBy(name = "frame-left")
    WebElement frameLeft;

    public NestedFramesPage leftNestedFrame() {
        driver.switchTo().frame(frameTop);
        driver.switchTo().frame(frameLeft);

        return this;
    }

    @FindBy(name = "frame-middle")
    WebElement frameMiddle;


    public NestedFramesPage middleNestedFrame() {
        driver.switchTo().frame(frameTop);
        driver.switchTo().frame(frameMiddle);
        return this;
    }

    @FindBy(name = "frame-right")
    WebElement frameRight;


    public NestedFramesPage rightNestedFrame() {
        driver.switchTo().frame(frameTop);
        driver.switchTo().frame(frameRight);
        return this;
    }

    @FindBy(name = "frame-bottom")
    WebElement frameBottom;

    public NestedFramesPage bottomNestedFrame() {
        driver.switchTo().defaultContent();
        driver.switchTo().frame(frameBottom);
        return this;
    }





}
