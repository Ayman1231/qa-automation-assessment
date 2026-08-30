package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DynamicLoadingTest extends BaseTest {

    @Test
    public void helloWorldIsDisplayedAfterLoadingCompletes() {
        String result = homePage.goToDynamicLoading()
                .clickExample2()
                .clickStart()
                .getFinishText();

        Assert.assertEquals(result, "Hello World!");
    }
}
