Feature: TravelGo bus booking

  Scenario: Book a bus ticket
    Given user is on bus list page from "Chennai" to "Coimbatore"
    When user select bus sort by "Fare: low to high"
    And user click morning departure time
    And user click AC bus type
    And user click operator
    And user move bus fare slider left 3 times
    And user click view seats
    And user click seat
    And user select boarding point "Guindy"
    And user select dropping point "Ukkadam"
    And user click continue booking
    And user enter passenger name "Sara"
    And user enter passenger age "20"
    And user select passenger gender "Female"
    And user enter contact mobile "9876543210"
    And user enter contact email "sara@example.com"
    And user select whatsapp updates
    And user click UPI payment
    And user enter UPI id "sara@upi"
    And user accept terms
    And user click book