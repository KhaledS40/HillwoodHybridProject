package testNG.allTests;
import org.testng.annotations.Test;
import pasgFactory.homeTabs.faqsTab.FAQsTab;
import testNG.testBases.TestBase;


public class FAQTabLink extends TestBase {

    FAQsTab faQs;

    @Test
    public void testFAQsTab() throws InterruptedException {
        faQs = new FAQsTab(driver);
        faQs.clickFAQsTab();
        faQs.toggleAllFaqDropdowns();
    }
}
