Feature: SauceDemo E-commerce Website Testing
  As a customer
  I want to browse and purchase products
  So that I can complete my online shopping

  Background:
    Given I navigate to SauceDemo website
    Then I should see the page title as "Swag Labs"

  @smoke @regression
  Scenario: Complete purchase flow with valid credentials
    When I login with username "standard_user" and password "secret_sauce"
    Then I should be logged in successfully
    When I add multiple items to cart
      | Sauce Labs Backpack     |
      | Sauce Labs Bike Light   |
      | Sauce Labs Bolt T-Shirt |
    And I proceed to checkout
    And I provide checkout information
      | firstName | lastName | zipCode |
      | John      | Doe      | 12345   |
    And I click on finish
    Then I should see the confirmation message "Thank you for your order!"