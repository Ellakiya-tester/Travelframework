Feature: TravelGo Buses

Scenario: Select buses from buses page
  Given user select from where start journey "Chennai"
  When user select to where journey ended "Coimbatore"
  And user click the date button "Tomorrow"
  Then user click the search button "Search buses"