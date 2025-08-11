package stepDefinitions.aboutTab;
import io.cucumber.java.en.*;
import pasgFactory.homeTabs.aboutTab.MapLink;
import testComponenets.BaseClass;
import static testComponenets.BaseClass.driver;



public class MapSteps {

    MapLink map;
    BaseClass baseCl = new BaseClass();

    @Given("user clicks Map link in dropdown and clicks on Toggle Fullscreen View")
    public void user_hovers_to_about_tab() {
        map = new MapLink(driver);
        map.clickMapLink();
    }
    @When("user hovers to Satellite and click and select and unselect Label")
    public void user_select_and_unselect() throws InterruptedException {
            map.clickSatelliteIcon();
            System.out.println("satlite clickeck");
    }
    @And("user should click {string} sign and select and deselect Terrain")
    public void user_should_click_sign(String maplink) throws InterruptedException {
        if (maplink.equalsIgnoreCase("Map")){
            map.clickMapAndSelectDeselectTerrain();
        }
    }
    @And("user now {string} and {string} the map")
    public void user_now_and_the_map(String zoomIn, String zoomOut) {
        map.clickZoomInZoomOut();
    }
    @And("user clicks {string} sign")
    public void user_clicks_sign(String mapCamera) {
        if (mapCamera.equalsIgnoreCase("map camera control")){
            map.clickMapCamera();
        }
    }
    @And("user is now able to click on all four camera angle and zooms")
    public void user_is_now_able_to_click_on_all_four_camera_angle_and_zooms() {
        map.clickAllCameraArrows();
    }
    @Then("user finally double click on {string} icon to zoom in the location and press Escape to zoom it out")
    public void user_finally_double_click_on_icon_to_zoom_in_the_location_and_press_escape_to_zoom_it_out(String pegMan) {
        if (pegMan.equalsIgnoreCase("Pegman")){
            map.doubleClickPegmanIcon();
        }
    }
}
