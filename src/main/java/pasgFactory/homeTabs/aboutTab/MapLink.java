package pasgFactory.homeTabs.aboutTab;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class MapLink {

    public WebDriver driver;
    Actions actions ;
    public MapLink(WebDriver driver){
        this.driver= driver;
        PageFactory.initElements(driver, this);
        actions = new Actions(driver);
    }


    @FindBy(id = "comp-ii8ja49gmoreContainer1")
    WebElement mapLink;

    @FindBy(tagName = "iframe")
    WebElement frameID;

    @FindBy(css = "#map_canvas > div > div:nth-child(3) > div:nth-child(8) > button")
    WebElement toggleFullscreenView;

    @FindBy(xpath = "//*[@id='map_canvas']/div/div[3]/div[3]/div/div[1]")
    WebElement mapIcon;

    @FindBy(css = "#map_canvas > div > div:nth-child(3) > div:nth-child(4) > div > div:nth-child(1) > ul > li")
    WebElement terrainIcon;

    @FindBy(xpath = "//*[@id='map_canvas']/div/div[3]/div[3]/div/div[2]")
    WebElement satelliteIcon;

    @FindBy(css = "#map_canvas > div > div:nth-child(3) > div:nth-child(4) > div > div:nth-child(2) > ul > li")
    WebElement labelsIcon;

    @FindBy(xpath = "//*[@id='map_canvas']/div/div[3]/div[12]/div/div/div/button[1]")
    WebElement zoomInIcon;

    @FindBy(xpath = "//*[@id='map_canvas']/div/div[3]/div[12]/div/div/div/button[2]")
    WebElement zoomOutIcon;

    @FindBy(xpath = "//*[@id='map_canvas']/div/div[3]/div[12]/div/gmp-internal-camera-control/button")
    WebElement mapCameraControlIcon;

    @FindBy(css = "menu[id*='-'] button[aria-label='Move left']")
    WebElement moveLeftCamera;

    @FindBy(css = "menu[id*='-'] button[aria-label='Move right']")
    WebElement moveRightCamera;

    @FindBy(css = "menu[id*='-'] button[aria-label='Move down']")
    WebElement moveDownCamera;

    @FindBy(css = "menu[id*='-'] button[aria-label='Move up']")
    WebElement moveUpCamera;

    @FindBy(css = "menu[id*='-'] button[aria-label='Zoom in']")
    WebElement zoomInCamera;

    @FindBy(css = "menu[id*='-'] button[aria-label='Zoom out']")
    WebElement zoomOutCamera;

    @FindBy(xpath = "//*[@id='map_canvas']/div/div[3]/div[12]/div/button")
    WebElement pegManIcon;


    public void switchToMapIframe() {
        driver.switchTo().frame( frameID);
//        new WebDriverWait(driver, Duration.ofSeconds(10))
//                .until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameID));
    }

    // this method used for TestNG Test
    public void moveOverAboutTab() throws InterruptedException {
        WebElement aboutTab = driver.findElement(By.id("comp-ii8ja49g1"));
        Thread.sleep(2000);
        actions.moveToElement(aboutTab).perform();
        //aboutTab.click();
    }
    public void clickMapLink(){
        mapLink.click();
        switchToMapIframe();

        toggleFullscreenView.click();
        toggleFullscreenView.click();
        System.out.println("escaped worked");
        driver.switchTo().defaultContent();
    }

    public void clickSatelliteIcon() throws InterruptedException {
        switchToMapIframe();
        actions.moveToElement(satelliteIcon).perform();
        satelliteIcon.click();
        System.out.println("Checkbox selected.");

        if (!labelsIcon.isSelected()){
            labelsIcon.click();
            System.out.println("Checkbox selected.");
        }

        Thread.sleep(1000);

        if (labelsIcon.isSelected()) {
            labelsIcon.click();
            System.out.println("Checkbox deselected.");
        }
//        mapIcon.click();
//        if (!terrainIcon.isSelected()) {
//            terrainIcon.click();
//            System.out.println("Checkbox selected.");
//        }
//
//        Thread.sleep(1000);
//
//        if (terrainIcon.isSelected()) {
//            terrainIcon.click();
//            System.out.println("Checkbox deselected.");
//        }
    }

    public void clickMapAndSelectDeselectTerrain() throws InterruptedException {
        mapIcon.click();
        if (!terrainIcon.isSelected()) {
            terrainIcon.click();
            System.out.println("Checkbox selected.");
        }

        Thread.sleep(1000);

        if (terrainIcon.isSelected()) {
            terrainIcon.click();
            System.out.println("Checkbox deselected.");
        }
    }
    public void clickZoomInZoomOut(){
        zoomInIcon.click();
        zoomOutIcon.click();
    }

    public void clickMapCamera(){
        mapCameraControlIcon.click();
    }

    public void clickAllCameraArrows(){
        moveLeftCamera.click();
        moveRightCamera.click();
        moveDownCamera.click();
        moveUpCamera.click();
        zoomInCamera.click();
        zoomOutCamera.click();
    }

    public void doubleClickPegmanIcon(){
        actions.doubleClick(pegManIcon).perform();
        actions.sendKeys(Keys.ESCAPE).perform();
    }
}
