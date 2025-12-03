package com.homeqa.tests;

import com.homeqa.core.TestBase;
import come.homeqa.pages.alertsFrameWindows.AlertsPage;
import come.homeqa.pages.alertsFrameWindows.NestedFramesPage;
import come.homeqa.pages.home.HomePage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class AlertsTests extends TestBase {

    AlertsPage alerts;

    @BeforeEach
    public void preconditionAlert(){
        new HomePage(driver).selectJavaScriptAlerts();
        alerts = new AlertsPage(driver);

    }

    @Test
    public void jsAlertTest(){
        alerts.verifyAlert();
    }

    @Test
    @DisplayName("Verify to -> 'Cancel' is displayed")
    public void jsConfirmTest(){
        alerts.clickOnJsConfirmButon()
                .selectResult("Cancel")
                .verifyResult("Cancel");

    }

    @Test
    @DisplayName("Verify to ->  'Text is displayed'")
    public void jsPrompt(){
        alerts.clickOnPromptButton()
                .sendMessageToAlert("Hello World!")
                .verifyMessage("Hello World!");
    }


}
