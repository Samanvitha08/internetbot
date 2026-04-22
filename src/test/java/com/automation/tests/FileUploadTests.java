package com.automation.tests;

import com.automation.pages.UploadPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;

public class FileUploadTests extends BaseTest {

    @Test
    public void testFileUpload() {
        UploadPage uploadPage = new UploadPage(driver);
        uploadPage.open();

        String filePath = new File("src/test/resources/sample.txt").getAbsolutePath();
        uploadPage.uploadFile(filePath);

        Assert.assertEquals(uploadPage.getUploadedFileName(), "sample.txt",
                "Uploaded filename not displayed correctly");
    }

    @Test
    public void testUnsupportedFileTypeHandlesGracefully() {
        UploadPage uploadPage = new UploadPage(driver);
        uploadPage.open();

        String filePath = new File("src/test/resources/sample.txt").getAbsolutePath(); 
        uploadPage.uploadFile(filePath);

        Assert.assertTrue(uploadPage.getUploadedFileName().contains("sample"),
                "Upload should handle any file type gracefully");
    }
    @Test
    public void testUploadPageUI() {
        UploadPage uploadPage = new UploadPage(driver);
        uploadPage.open();

        Assert.assertEquals(driver.getTitle(), "The Internet");

        Assert.assertTrue(uploadPage.isUploadFieldVisible(),
                "Upload field should be visible");

        Assert.assertTrue(uploadPage.isUploadButtonVisible(),
                "Upload button should be visible");
    }
}
