@Login
Feature: Login to Saucedemo

	Background:
		Given I am on the login page
		
		@Smoke @Positive
	  Scenario Outline: Successful login with valid credentials
	    When I enter username "<username>" and password "<password>"
	    And I click the login button
	    Then I should be redirected to the inventory page
	    
	    Examples:
	    	|username      |password    |
	    	|standard_user|secret_sauce |
	    	
		@Negative
	  Scenario Outline: Failed login with invalid credentials
	    When I enter username "<username>" and password "<password>"
	    And I click the login button
	    Then I should see an error message "<error_messages>"
	    
	    Examples:
	    	|username       |password      |error_messages                                                           |
	    	|invalid_user   |wrong_password|Epic sadface: Username and password do not match any user in this service|
	    	|               |secret_sauce  |Epic sadface: Username is required                                       |
	    	|standard_user  |              |Epic sadface: Password is required                                       |
	    	|               |              |Epic sadface: Username is required                                       |
	    	
