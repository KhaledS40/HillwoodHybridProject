package testNG.contactTab;
import org.testng.annotations.Test;
import pasgFactory.homeTabs.contactTab.ContactsTab;
import testNG.testBases.TestBase;



public class ContactTabLink extends TestBase {

    ContactsTab contactsTab;

    @Test
    public void testContactTab(){
        contactsTab = new ContactsTab(driver);
        contactsTab.clickContactsTab();
        contactsTab.isEmergencyContactsVisible();
    }
}
