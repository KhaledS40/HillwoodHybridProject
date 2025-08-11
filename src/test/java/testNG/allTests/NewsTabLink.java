package testNG.allTests;
import org.testng.annotations.Test;
import pasgFactory.homeTabs.newsTab.NewsTab;
import testNG.testBases.TestBase;


public class NewsTabLink extends TestBase {

    @Test
    public void testNewsTab(){

        NewsTab newsTab = new NewsTab(driver);
        newsTab.clickTabNews();
        newsTab.scrollDown();
        newsTab.takeScreenShot("C:\\Users\\Khaled\\OneDrive\\Desktop.png");
    }
}
