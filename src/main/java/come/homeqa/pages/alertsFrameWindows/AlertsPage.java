package come.homeqa.pages.alertsFrameWindows;

import come.homeqa.core.BasePage;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AlertsPage extends BasePage {
    public AlertsPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(css =  "button[onclick='jsAlert()']")
    WebElement jsAlert;

    public AlertsPage verifyAlert() {
        click(jsAlert);
        return this;
    }
    @FindBy(css = "button[onclick='jsConfirm()']")
    WebElement jsConfirm;

    public AlertsPage clickOnJsConfirmButon() {
        click(jsConfirm);
        return this;
    }

    public AlertsPage selectResult(String result) {
        if (result != null && result.equals("Ok")){
            driver.switchTo().alert().accept();

        } else if (result != null && result.equals("Cancel")) {
            driver.switchTo().alert().dismiss();
        }
        return this;
    }
    @FindBy(css = "#result")
    WebElement confirmResult;

    public AlertsPage verifyResult(String text) {
        Assertions.assertTrue(isContains(text,confirmResult));
        return this;
    }

    @FindBy(css = "button[onclick='jsPrompt()']")
    WebElement jsPrompt;

    public AlertsPage clickOnPromptButton() {
        click(jsPrompt);
        return this;
    }

    public AlertsPage sendMessageToAlert(String text) {
        if (text != null){
            driver.switchTo().alert().sendKeys(text);
            driver.switchTo().alert().accept();
        }
        return this;
    }
    @FindBy(css = "#result")
    WebElement promptResult;

    public AlertsPage verifyMessage(String text) {
        Assertions.assertTrue(isContains(text, promptResult));

        return this;
    }
}
