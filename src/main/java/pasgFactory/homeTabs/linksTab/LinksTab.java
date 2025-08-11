package pasgFactory.homeTabs.linksTab;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class LinksTab {

    public WebDriver driver;

    public LinksTab(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        initLinkMap();
    }

    @FindBy(id = "comp-ii8ja49g4")
    WebElement linksTab;

    @FindBy(xpath = "//a[normalize-space()='Alexandria City Council']")
    WebElement alexandriaCityCouncil;

    @FindBy(xpath = "//a[normalize-space()='House of Representatives']")
    WebElement houseOfRepresentative;

    @FindBy(xpath = "//a[normalize-space()='U.S. Senate']")
    WebElement usSenate;

    @FindBy(xpath = "//a[normalize-space()='Virginia Governor']")
    WebElement virginiaGovernor;

    @FindBy(xpath = "//a[normalize-space()='Virginia Legislators']")
    WebElement virginiaLegislator;

    @FindBy(xpath = "//a[normalize-space()='Access Condo Docs, Minutes, Bylaws']")
    WebElement accessCondoDocs;

    @FindBy(xpath = "//a[normalize-space()='Union Bank (HOA Payments)']")
    WebElement unionBank;

    @FindBy(xpath = "//a[normalize-space()='Solid Waste Disposal Facilities']")
    WebElement solidWasteDisposalFacilities;

    @FindBy(xpath = "//a[normalize-space()='Recycling Drop Off Centers']")
    WebElement recyclingDropOffCenter;

    @FindBy(xpath = "//a[normalize-space()='Van Dorn Metro Station']")
    WebElement vanDornMetroStation;

    @FindBy(xpath = "//a[normalize-space()='DASH Bus']")
    WebElement dashBus;

    @FindBy(xpath = "//a[normalize-space()='Metrobus']")
    WebElement metroBus;

    @FindBy(xpath = "//a[normalize-space()='Rideshare']")
    WebElement rideShare;
//    @FindBy(css = "")
//    WebElement ;@FindBy(css = "")
//    WebElement ;

    public void clickLinksTab() {
        linksTab.click();
    }

    // this is another way to do it by using HashMap it is cleaner
    private Map<String, WebElement> linkMap;

    private void initLinkMap() {
        linkMap = new HashMap<>();
        linkMap.put("alexandria city council", alexandriaCityCouncil);
        linkMap.put("house of representative", houseOfRepresentative);
        linkMap.put("us senate", usSenate);
        linkMap.put("virginia governor", virginiaGovernor);
        linkMap.put("virginia legislators", virginiaLegislator);
        linkMap.put("access condo docs", accessCondoDocs);
        linkMap.put("union bank", unionBank);
        linkMap.put("solid waste disposal", solidWasteDisposalFacilities);
        linkMap.put("recycling drop off center", recyclingDropOffCenter);
        linkMap.put("van dorn metro station", vanDornMetroStation);
        linkMap.put("dash bus", dashBus);
        linkMap.put("metro bus", metroBus);
        linkMap.put("ride share", rideShare);
    }

    public void clickLinksToOpenAndClose(String linkText) {
        WebElement link = linkMap.get(linkText.trim().toLowerCase());
        if (link != null) {
            String originalWindow = driver.getWindowHandle();
            link.click();

            for (String handle : driver.getWindowHandles()) {
                if (!handle.equals(originalWindow)) {
                    driver.switchTo().window(handle);
                    driver.close();
                    break;
                }
            }
            driver.switchTo().window(originalWindow);
        } else {
            System.out.println(" No matching link found for: " + linkText);
        }
    }

    // this method is for TestNG Test
    public void clickAllLinks() {
        if (linkMap == null) {
            initLinkMap();
        }

        for (String linkText : linkMap.keySet()) {
            clickLinksToOpenAndClose(linkText);
        }
    }
}


//    public void clickLinksToOpenAndClose(String linkText){
//        String originalWindow = driver.getWindowHandle();
//
//        WebElement link = null;
//        switch (linkText.toLowerCase()){
//            case "alexandria city council":
//                link = alexandriaCityCouncil;
//                break;
//            case "house of representative":
//                link = houseOfRepresentative;
//                break;
//            case "us senate":
//                link = usSenate;
//                break;
//            case "virginia governor":
//                link = virginiaGovernor;
//                break;
//            case "virginia legislators":
//                link = virginiaLegislator;
//                break;
//            case "access condo docs":
//                link = accessCondoDocs;
//                break;
//            case "union bank":
//                link = unionBank;
//                break;
//            case "solid waste disposal":
//                link = solidWasteDisposalFacilities;
//                break;
//            case "recycling drop off center":
//                link = recyclingDropOffCenter;
//                break;
//            case "van dorn metro station":
//                link = vanDornMetroStation;
//                break;
//            case "dash bus":
//                link = dashBus;
//                break;
//            case "metro bus":
//                link = metroBus;
//                break;
//            case "ride share":
//                link = rideShare;
//                break;
//        }
//        if (link != null){
//            link.click();
//            for (String handle : driver.getWindowHandles()){
//                if (!handle.equals(originalWindow)){
//                    driver.switchTo().window(handle);
//                    driver.close();
//                    break;
//                }
//            }
//            driver.switchTo().window(originalWindow);
//        }
//    }

