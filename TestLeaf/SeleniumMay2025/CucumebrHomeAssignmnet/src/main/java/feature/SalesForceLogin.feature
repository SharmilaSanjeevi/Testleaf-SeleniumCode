Feature: Login functionality of Saleforce application

Scenario: Login with valid crendentials
Given Launch browser
And Load url
And Enter the usernamr as vidyar@testleaf.com
And Enter the password as Sales@123
When Click on the Login button
Then It should navigate to the next page

When Click on toggle menu button from the left corner 
Then Menu button expanded successfully

When  Click view All 
Then App Launcher popup displayed

When Click on Sales
Then Sales home screen loaded successfully

When Click on Account tab
Then New Account opened sucessfully

When Click on New Account button
Then New Account popup opened sucessfully

Given Enter the account name as Muthu
And Click on the Ownership dropdown
And Select Ownership as Public

When Click on Save button
Then Account name verified successfully