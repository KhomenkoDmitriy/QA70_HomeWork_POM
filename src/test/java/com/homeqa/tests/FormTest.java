package com.homeqa.tests;

import com.homeqa.core.TestBase;
import come.homeqa.pages.FormPage;
import come.homeqa.pages.home.HomePage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class FormTest extends TestBase {

    FormPage file;


    @BeforeEach
    public void preconditionForm(){
        new HomePage(driver).selectFileUpload();
        file = new FormPage(driver);

    }

    @Test
    public void addFileToFileUploader(){
        file.uploadFile("C:/Users/Familien Khomenko/Downloads/QAPOMTest.jpeg")
                .submitFile()
                .verifyUploader("File Uploaded!")
                ;

    }
}
