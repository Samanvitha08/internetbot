package com.automation.tests;



import com.automation.pages.DynamicPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DynamicLoadingTests extends BaseTest {

    @Test
    public void testDynamicLoading() {
        DynamicPage dynamicPage = new DynamicPage(driver);
        dynamicPage.openDynamicLoading();
        dynamicPage.clickStart();
        Assert.assertEquals(dynamicPage.getLoadedText(), "Hello World!",
                "Dynamic loaded text mismatch");
    }

    @Test
    public void testDisappearingElementReappearsOnRefresh() {
        DynamicPage dynamicPage = new DynamicPage(driver);
        dynamicPage.openDisappearingElements();

        
        int maxRetries = 5;
        boolean present = false;
        for (int i = 0; i < maxRetries; i++) {
            if (dynamicPage.isPortfolioLinkPresent()) {
                present = true;
                break;
            }
            driver.navigate().refresh();
        }
        Assert.assertTrue(present, "Portfolio element should reappear after refresh");
    }
}