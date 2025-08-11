Feature: About Tab functionality

  Background: Navigate to About Tab and links
    Given user is on the homepage
    Given user hovers to "AboutTab"

  @aboutTab @regression
  Scenario: Neighborhood Link under About Tab should be functional
    Given And user clicks on AboutTab
    When user clicks on "Aspen" link and close it
    And user clicks on "Birch" link and close it
    And user clicks on "Chestnut" link and close it
    Then user can finally clicks on Loft link and close it
    And user now close the browser

  @neighborhood @regression
  Scenario: User navigates through NeighborhoodLinks
#    Given user hovers to "AboutTab"
    When user hovers to "NeighborhoodLink" and click
    Then user should be able to click all links on the page
    And user now close the browser

    @map @regression
      Scenario: User navigate to WebSite map
      Given user clicks Map link in dropdown and clicks on Toggle Fullscreen View
#      When user clicks on " toggle full screen view" sign and press Escape key
#      When user hovers the Map and also over the "Train" and select and unselect
      When user hovers to Satellite and click and select and unselect Label
      And user should click "Map" sign and select and deselect Terrain
      And user now "zoom in " and "zoom out" the map
      And user clicks "map camera control" sign
      And user is now able to click on all four camera angle and zooms
      Then user finally double click on "Pegman" icon to zoom in the location and press Escape to zoom it out
      And user now close the browser














