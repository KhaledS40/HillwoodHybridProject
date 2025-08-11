@homeTabs
Feature: Link Tabs Navigation
  Background: Navigate to About Tab and links
    Given user is on the homepage
#@neighborhood @regression
#  Scenario: Neighborhood Link under About Tab should be functional
#    Given user mouseover to the "About Tab"
#    When user clicks on "Neighborhood" link
#    And user navigates to the Neighborhood page and verify page title
#    And user can click on "Charles Public Library" link and close the it
#    And user can click on "West End Village" link and close the it
#    And user can click on "Kennedy Center" link and close the it
#    And user can click on National Theater link and close it
#    Then user can finally click on Smithsonian Museum link and close it
#    And user now close the browser

  @aboutTab @regression
  Scenario: Neighborhood Link under About Tab should be functional
    Given And user clicks on AboutTab
    When user clicks on "Aspen" link and close it
    And user clicks on "Birch" link and close it
    And user clicks on "Chestnut" link and close it
    Then user can finally clicks on Loft link and close it
    And user now close the browser

  @news @regression
  Scenario: User navigate to News tab to view the daily posts and news
    Given user is able to clicking news tab
    When user scrolls down the page
    Then user can take screenshot
    And user now close the browser

  @links @regression
  Scenario: User navigate through the links in Links Tab
    Given user wants to click links tab and Links page open
    When user clicks "Alexandria City Council" link
    And user clicks "House of Representative" link
    And user clicks "US Senate" link
    And user clicks "Virginia Governor" link
    And user clicks "Virginia Legilator" link
    And user clicks "Access Condo Docs" link
    And user clicks "Union Bank" link
    And user clicks "Solid Waste Disposal" link
    And user clicks "Recycling Drop Off Center" link
    And user clicks "Van Dorn Metro Station" link
    And user clicks "Dash Bus" link
    And user clicks "Metro Bus" link
    Then user should be now able to click "RideShare" link
    And user now close the browser

  @contacts @regression
  Scenario: User navigate to Contacts page
    Given user wants to click "Contacts" link
    When user verify "Emergency Contacts" text
    Then user will be able to take a screenshot
    And user now close the browser


  @faqs @regression
  Scenario: User can navigate to FAQs links
    Given user is clicking on FAQs tab
    When user clicks on How Dos toggles
    Then user verify the page by capturing screenshot
    And user now close the browser
##        And user clicks on Email and Texting notification link and its toggle
#        And user now can click on Association Emergency link and its toggles
#        And user now clicks on HillWood Facebook page and its toggle
#        And user now clicks on Condo Owner link and its toggles
#        And user now clicks on What Condo Owners can do link and its toggles
#        And user now clicks on Car Towing link and its toggles
#        And user now clicks on Trash and Recycling link and its toggle
#        And user can click on Water Conservation now
#        And user can click on TheClubHouse link and its toggle
#        And user can click on Pets and Pool links and their toggles
#        Then user can finally search for some links and take a screenshot
#        And user now close the browser