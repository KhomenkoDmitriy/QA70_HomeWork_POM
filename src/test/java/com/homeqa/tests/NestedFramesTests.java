package com.homeqa.tests;

import com.homeqa.core.TestBase;
import come.homeqa.pages.alertsFrameWindows.NestedFramesPage;
import come.homeqa.pages.home.HomePage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class NestedFramesTests extends TestBase {

    NestedFramesPage frames;

    @BeforeEach
    public void preconditionFrames(){
        new HomePage(driver).selectNestedFrames();
        frames = new NestedFramesPage(driver);

    }

    @Test
    public void switchToLeftFrameTest(){
        frames.leftNestedFrame();
    }

    @Test
    public void switchToRightFrameTest(){
        frames.rightNestedFrame();
    }

    @Test
    public void switchToMiddleFrameTest(){
        frames.middleNestedFrame();
    }

    @Test
    public void switchToBottomFrameTest(){
        frames.bottomNestedFrame();
    }






}
