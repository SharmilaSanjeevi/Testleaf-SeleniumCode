Feature: CreateLead functionality of Leaftaps application

Scenario Outline: Login with valid crendentials
Given Launch the browser
And Load the url
And Enter the usernamr as 'Democsr2'
And Enter the password as 'crmsfa'
When Click on the Login button
Then It should navigate to the next page
When Click on the Crmsfa link
And Click on the Leads button
And Click on the CreateLead button
And Enter the companyname as <companyname>
And Enter the firstname as <firstname>
And Enter the lastname as <lastname>
When Click on the CreateLead link
Then Lead should be created

Examples:
|companyname|firstname|lastname|
|TestLeaf|Vineeth|Rajendran|
|Qeagle|Hari|R|
