package testNG.aboutTabLinks;
import org.testng.annotations.Test;
import pasgFactory.homeTabs.aboutTab.MapLink;
import testNG.testBases.TestBase;


public class MapLnk extends TestBase {

    MapLink mapLink;

    @Test
    public void testMapLink() throws InterruptedException {
        mapLink = new MapLink(driver);
        //mapLink.switchToMapIframe();
        mapLink.moveOverAboutTab();
        mapLink.clickMapLink();
        mapLink.clickSatelliteIcon();
        mapLink.clickMapAndSelectDeselectTerrain();
        mapLink.clickZoomInZoomOut();
        mapLink.clickMapCamera();
        mapLink.clickAllCameraArrows();
        mapLink.doubleClickPegmanIcon();
    }
}
