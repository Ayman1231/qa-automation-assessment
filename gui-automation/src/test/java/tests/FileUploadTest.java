package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FileUploadPage;
import utils.ConfigReader;

import java.io.File;

public class FileUploadTest extends BaseTest {

    @Test
    public void uploadedFileNameIsDisplayedAfterSubmit() {
        String filePath = new File(ConfigReader.get("upload.file")).getAbsolutePath();
        String fileName = new File(filePath).getName();

        FileUploadPage uploadPage = homePage.goToFileUpload()
                .selectFile(filePath)
                .submit();

        Assert.assertEquals(uploadPage.getUploadedFileName(), fileName,
                "Uploaded file name does not match what was selected");
    }
}
