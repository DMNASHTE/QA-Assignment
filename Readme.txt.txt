AYANWORKS – QA Intern Assignment
Tester Name: Dhanashri Nashte

Application Tested:
https://dev.sovio.id/

Objective:
The objective of this assignment was to perform manual and basic automation testing
on the Sovio ID application as part of the QA Intern evaluation process.

Scope of Testing:
The following functionalities were tested:
1. User Registration
2. Sign In using Password
3. Passkey Registration
4. Sign In using Passkey

Types of Testing Performed:
- Functional Testing
- UI/UX Validation
- Input Validation
- Negative and Edge Case Testing

Manual Testing:
Manual test cases were written and executed for all the above flows.
Each test case includes:
- Test Scenario
- Test Steps
- Test Data
- Expected Result
- Actual Result
- Pass/Fail Status

All manual test cases are documented in:
Manual_Test_Cases.xlsx

Bug Reporting:
Issues identified during testing were documented in a separate bug list.
Each bug includes:
- Bug ID
- Related Test Case ID
- Summary
- Steps to Reproduce
- Expected Result
- Actual Result
- Severity
- Priority
- Screenshot reference

All bugs are documented in:
Bug_List.xlsx

Screenshots for failed test cases are available in the Screenshots folder.

Automation Testing:
Basic automation testing was implemented using Selenium WebDriver with Java.
Automation covers core login scenarios such as:
- Login with invalid password
- Validation of error message on failed login

Passkey authentication automation is limited to initiation of the passkey flow,
as passkey verification is handled by browser and OS-level security, which cannot
be automated using Selenium.

Automation scripts and execution details are available in the Automation folder.

Tools Used:
- Manual Testing
- Selenium WebDriver with Java
- Chrome Browser
- Maven
- Excel for documentation

Notes:
All testing was performed manually on a desktop browser.
Automation coverage is limited due to the nature of OS-level passkey authentication.

End of Document
