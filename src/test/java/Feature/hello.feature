Feature: Verify Title of the page

Background:
Given On browser page
When user tries to type url
Then registration window gets open


@smoke2
Scenario:
Given On Home Page
When user tries to login with correct credentials 
Then user able to login 
And title should display


@sanity @smoke
Scenario:
Given On Login Page
When user tries to login with incorrect credentials 
Then user not able to login 



@sanity
Scenario:
Given On product Page
When user tries to select product
Then user able to select required product
