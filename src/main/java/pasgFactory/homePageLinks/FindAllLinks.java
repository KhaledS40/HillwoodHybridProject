package pasgFactory.homePageLinks;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;


public class FindAllLinks {


    @FindBy(tagName = "a")
    List<WebElement> allLinks;

    WebDriver driver;
    public FindAllLinks(WebDriver driver){
        PageFactory.initElements(driver, this);
        this.driver = driver;
    }

    // Return only valid (non-empty, http-based) hrefs
    public List<String> getValidLinks() {
        List<String> validLinks = new ArrayList<>();
        for (WebElement link : allLinks) {
            String href = link.getAttribute("href");
            if (href != null && !href.isEmpty() && href.startsWith("http")) {
                validLinks.add(href);
            }
        }
        return validLinks;
    }

    // Check status of all valid links
    public void checkBrokenLinks() {
        List<String> validLinks = getValidLinks();
        System.out.println("Total valid links found: " + validLinks.size());

        for (String url : validLinks) {
            try {
                HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
                conn.setRequestMethod("HEAD");
                conn.connect();

                int statusCode = conn.getResponseCode();
                if (statusCode >= 400) {
                    System.out.println("❌ BROKEN: " + url + " — Status Code: " + statusCode);
                } else {
                    System.out.println("✅ OK: " + url + " — Status Code: " + statusCode);
                }

            } catch (Exception e) {
                System.out.println("❌ ERROR: " + url + " — " + e.getMessage());
            }
        }
    }
}
