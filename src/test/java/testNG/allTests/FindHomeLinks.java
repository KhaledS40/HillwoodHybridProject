package testNG.allTests;

import org.testng.annotations.Test;
import pasgFactory.homePageLinks.FindAllLinks;
import testNG.testBases.TestBase;

public class FindHomeLinks extends TestBase {

    FindAllLinks allLinks;

    @Test
    public void findAllHomePageLinks(){
        allLinks = new FindAllLinks(driver);
        allLinks.getValidLinks();
        allLinks.checkBrokenLinks();
    }
}
