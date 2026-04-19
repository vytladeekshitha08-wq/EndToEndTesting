Feature: Login Functionality

#Scenario: Successful Login with Valid credentials
#Given User is on login page
#When user enter valid user_name and password
#Then click on Login Button


Scenario Outline: Successful Login with Valid credentials
Given User is on login page
When user enter valid "<user_name>" and "<password>"
Then click on Login Button


Examples:
| user_name | password |
| xyzabcdsg@gmail.com | Vytla@123 |
| bcfsghetv@gmail.com | PassVaitla@7896 |
| 8008113732 | 1234567 |
| 9634221133 | Deeks@123 |


