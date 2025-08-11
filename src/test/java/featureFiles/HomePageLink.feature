Feature: Verify PageTitle and all the links are functional

  @homePage @smoke
  Scenario: All homepage links should be functional and title should be visible
    Given user is on the homepage
    When user verify homeTitle and subTitle
    And user clicks on AboutTab
    And user clicks on NewsTab
    And user clicks on FAQsTab
    And user clicks LinksTab
    And user clicks on ContactsTab
    And user clicks on HomeTab
    Then user should be able to click facebook link
    And user verify HillWood Mark on the bottom of the page
    And user now close the browser

