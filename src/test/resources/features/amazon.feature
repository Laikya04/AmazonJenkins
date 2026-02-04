Feature: Amazon basic functionality without login

Scenario: Verify Amazon home page title
  Given user launches Amazon application
  Then verify page title contains "Amazon"

Scenario: Search for a product
  Given user searches for "Laptop"
  Then verify search results are displayed

Scenario: Apply category filter
  Given user searches for "Mobile Phones"
  Then verify search results are displayed

Scenario: Open product details page
  Given user searches for "Headphones"
  When user opens first product
  Then verify product details page is displayed

Scenario: Add product to cart without login
  Given user searches for "USB Cable"
  When user opens first product
  And user adds product to cart
  Then verify cart is updated