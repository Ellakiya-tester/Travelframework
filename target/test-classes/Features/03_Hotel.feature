Feature: TravelGo hotel booking

  Scenario: Book a hotel room
    Given user is on hotel list page check-in "2026-12-10" to "Coimbatore" check-out "2026-12-12"
    When user select hotel city "Coimbatore"
    And user select hotel guests "2 guests"
    And user click stay tonight
    And user click search hotels
    And user select hotel sort by "Price: low to high"
    And user click resort property type
    And user click 5 star rating
    And user move hotel fare slider left 2 times
    And user click free wifi
    And user click swimming pool
    And user click parking
    And user click rated hotels
    And user click view rooms
    And user click standard room
    And user enter guest name "Sara"
    And user enter guest age "20"
    And user enter guest email "sara@example.com"
    And user enter guest mobile "9876543210"
    And user enter guest city "Chennai"
    And user select guest id proof "Aadhaar"
    And user click add breakfast
    And user accept policy
    And user click confirm stay
