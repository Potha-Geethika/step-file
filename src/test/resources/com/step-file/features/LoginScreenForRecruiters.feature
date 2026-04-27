
Feature: LoginScreenForRecruiters
  @feature_user_login
  Background: 
    Given the user opens the application in a web browser

  @verify_get_started_button
  Scenario Outline: Login Screen for Recruiters
    When the user waits for the Welcome page to load completely
    And the user looks for the 'Get Started' button on the page
    Then the user should see the 'Get Started' button
    And the button text should be '<button_text>'
    And the button should be visible and clickable

    Examples:
      | button_text     |
      | Get Started     |

  @feature_user_login
  @navigate_to_organization_signup
  Scenario Outline: Login Screen for Recruiters
    When the user locates the 'Get Started' button on the Welcome page
    And the user clicks on the 'Get Started' button
    And the user waits for the navigation to complete
    Then the URL should change to the Organization signup page
    And the Organization signup screen elements should be displayed
    And the page title should reflect the Organization signup

  Examples:
    | username | password |
    |          |          |

  @feature_user_login
  @verify_continue_as_organization_button
  Scenario Outline: Login Screen for Recruiters
    When I wait for the Organization signup screen to load completely
    And I look for the 'Continue as Organization' button on the page
    Then the button should be visible
    And the button text should be '<button_text>'
    And the button should be enabled and clickable
    And any additional instructions should be clear and informative

    Examples:
      | button_text                     |
      | Continue as Organization         |

@navigate_to_login_page
Scenario Outline: Login Screen for Recruiters
  When the user locates the 'Continue as Organization' button
  And the user clicks on the 'Continue as Organization' button
  And the user waits for the navigation to complete
  Then the user should observe the URL change in the browser
  And the Login page elements should be present
  And the page title should reflect the Login page

Examples:
  | username | password |
  |          |          |

  @feature_user_login
  @navigate_to_welcome_page
  Scenario Outline: Login Screen for Recruiters
    When the user locates the back button in the browser
    And the user clicks the back button
    And the user waits for the navigation to complete
    Then the user should observe the URL change in the browser
    And the user should see the Welcome page elements
    And the page title should reflect the Welcome page

  Examples:
    | username | password |
    |          |          |

  @feature_user_login
  @refresh_screen
  Scenario Outline: Login Screen for Recruiters
    When the user clicks the refresh button
    Then the Organization signup screen should reload
    And the 'Continue as Organization' button should be visible
    And the page title should indicate the Organization signup
    And all elements should be intact and functional

  Examples:
    | action                       |
    | Click the refresh button     |

  @feature_user_login
  @navigate_to_organization_signup
  Scenario Outline: Login Screen for Recruiters
    Given the back button is located in the browser
    When the user clicks the back button
    And the user waits for the navigation to complete
    Then the user should be redirected to the Organization signup screen
    And the URL should change to the Organization signup page
    And the Organization signup screen elements should be displayed
    And the page title should indicate the Organization signup screen

  Examples:
    | back_button_location |
    | located in the browser |

  @feature_user_login
  @loading_indicator_verification
  Scenario Outline: Login Screen for Recruiters
    When the user locates the 'Get Started' button
    And the user clicks the 'Get Started' button
    Then a loading indicator appears during navigation
    And the Organization signup screen loads successfully
    When the user clicks the 'Continue as Organization' button
    Then a loading indicator appears during navigation to the Login page
    And the Login page loads successfully

  Examples:
    | username | password |
    |          |          |

  @feature_user_login
  @absence_get_started_button
  Scenario Outline: Login Screen for Recruiters
    When the user attempts to locate the 'Get Started' button
    Then the application should load successfully
    And the Welcome page should be displayed
    And the 'Get Started' button should not be found
    And no error messages should be displayed
    And the user should remain on the Welcome page without navigation

  Examples:
    | username | password |
    |          |          |

@organization_signup_no_button
Scenario Outline: Verify absence of 'Continue as Organization' button on Organization signup screen
  When I wait for the screen to load completely
  And I attempt to locate the 'Continue as Organization' button
  Then the 'Continue as Organization' button is not found
  And no error messages are displayed
  And the user remains on the Organization signup screen without navigation
  And the user can still access other elements of the page

Examples:
  | username | password |
  |          |          |

@no-internet-connection
Scenario Outline: Login Screen for Recruiters
  Given the user locates the 'Get Started' button
  When the user clicks on the 'Get Started' button
  Then the application attempts to load the Organization signup screen
  And an error message indicating no internet connection is displayed
  And the user remains on the Welcome page
  And no navigation occurs
  And the user can still see the 'Get Started' button

Examples:
  | <username> | <password> |
  |            |            |

@multiple_clicks_get_started
Scenario Outline: Login Screen for Recruiters
  Given the user locates the 'Get Started' button
  When the user clicks the 'Get Started' button
  And the user immediately clicks the 'Get Started' button again
  And the user waits for the navigation to complete
  Then the first click on 'Get Started' is registered
  And the user is redirected to the Organization signup screen
  And the second click does not cause any errors
  And the URL changes correctly to the Organization signup page
  And no error messages are displayed

Examples:
  | <get_started_button> |
  | Get Started          |

@direct_access_error_handling
Scenario Outline: Login Screen for Recruiters
  When the user enters the URL for the Organization signup screen directly
  And the user presses Enter to navigate
  Then an error message or redirect to the Welcome page is displayed
  And the user is redirected to the Welcome page
  And the Welcome page elements are displayed

Examples:
  | <url>                             |
  | https://example.com/signup       |

@crash_scenario
Scenario Outline: Login Screen for Recruiters
  Given the application is closed to simulate a crash
  When I open the application again
  And I navigate to the Welcome page
  And I locate the 'Get Started' button
  And I click the 'Get Started' button
  Then the application should reopen successfully
  And the Welcome page should be displayed
  And the 'Get Started' button should be visible
  And the user should be able to click the button without issues

Examples:
  | username | password |
  |          |          |

  @feature_user_login
  @slow_network_conditions
  Scenario Outline: Login Screen for Recruiters
    When I simulate slow network conditions using browser developer tools
    And I locate the 'Continue as Organization' button
    And I click on the 'Continue as Organization' button
    Then the user should be redirected to the Login page after a delay
    And the URL should change to the Login page
    And the Login page elements should be displayed after loading
    And the page title should indicate the Login page

  Examples:
    | username | password |
    |          |          |

@no_internet_continue_as_organization
Scenario Outline: Login Screen for Recruiters
  When the user clicks on the 'Continue as Organization' button
  Then the application attempts to load the Login page
  And an error message indicating no internet connection is displayed
  And the user remains on the Organization signup screen
  And no navigation occurs
  And the user can still see the 'Continue as Organization' button

Examples:
  | username | password |
  |          |          |

  @feature_user_login
  @verify_login_page_access
  Scenario Outline: Login Screen for Recruiters
    When the user presses Enter to navigate
    And the user waits for the Login page to load completely
    Then the user should see the Login page elements
    And the page title should reflect the Login page

    Examples:
      | url                       |
      | https://example.com/login |

  @valid_recruiter_login
  Scenario Outline: Login Screen for Recruiters
    When I enter "<email>" in the Email ID field
    And I enter "<password>" in the Password field
    And I click the Login button
    Then the user should be redirected to the dashboard

    Examples:
      | email                   | password            |
      | recruiter@example.com   | SecurePassword123   |

@remember_me_functionality
Scenario Outline: Login Screen for Recruiters
  When I enter "<email>" in the Email ID field
  And I enter "<password>" in the Password field
  And I check the "Remember Me" checkbox
  And I click on the Login button
  And I log out from the dashboard
  And I navigate back to the Login Screen
  Then the email address "<email>" should be retained in the Email ID field
  And the password field should be empty
  And the "Remember Me" checkbox should remain checked
  And the Login button should be clickable
  And the user should be able to log in successfully using the retained email

Examples:
  | email               | password          |
  | krishna@gmail.com   | validPassword123  |

@valid-email_login
Scenario Outline: Login Screen for Recruiters
  When I enter "<email>" in the Email ID field
  And I enter "<password>" in the Password field
  And I click on the Login button
  Then the user should be redirected to the dashboard successfully

  Examples:
    | email                | password            |
    | TESTER@EXAMPLE.COM  | correctPassword123  |

  @feature_user_login
  @password_reset_request
  Scenario Outline: Login Screen for Recruiters
    When the user clicks on the "Forgot Password?" link
    And the user enters a registered email address "<email>" in the provided field
    And the user clicks on the "Send Reset Link" button
    Then a confirmation message should be displayed indicating the reset link has been sent
    And the user should be redirected back to the login screen

  Examples:
    | email              |
    | krishna@gmail.com  |

  @feature_user_login
  @autofill_login
  Scenario Outline: Login Screen for Recruiters
    When the user clicks on the Email ID field to trigger autofill
    And the user selects a previously saved email address from the browser's autofill suggestions
    And the user clicks on the Password field to trigger autofill
    And the user selects the corresponding password from the browser's autofill suggestions
    And the user clicks on the Login button
    Then the login screen is displayed
    And the email address is populated correctly from autofill
    And the password is populated correctly from autofill
    And the Login button is clickable and responds to the click
    And the system processes the request without delay
    And the user is redirected to the dashboard successfully
    And the dashboard displays the recruiter's name and relevant information

  Examples:
    | email_address          | password          |
    | <email_address>       | <password>        |

  @valid-login
  Scenario Outline: Login with Valid Credentials in Multiple Browsers
    When the user opens the login screen in <browser>
    And the user enters a valid email address in the Email ID field
    And the user enters a valid password in the Password field
    And the user clicks on the Login button
    And the user waits for the system to process the login request
    Then the user should be redirected to the dashboard successfully
    And the dashboard should display the recruiter's name and relevant information

    Examples:
      | browser  | email                 | password          |
      | Chrome   | <email>              | <password>        |
      | Firefox  | <email>              | <password>        |
      | Safari   | <email>              | <password>        |


  @feature_user_login
  @invalid_email_format
  Scenario Outline: Login Screen for Recruiters
    When I enter "<email>" in the Email ID field
    And I enter "<password>" in the Password field
    And I click on the Login button
    Then the email field should show a validation error for invalid format
    And the password should be accepted without errors
    And the Login button should be clickable but does not proceed
    And the user should remain on the login screen

    Examples:
      | email          | password           |
      | user@domain   | validPassword123   |

@invalid_login
Scenario Outline: Login Screen for Recruiters
  Given I enter a valid email address <email> in the Email ID field
  And I enter an incorrect password <password> in the Password field
  When I click on the Login button
  Then the system should display an error message indicating incorrect password
  And the system should not redirect to the dashboard

  Examples:
    | email              | password            |
    | krishna@gmail.com  | wrongpassword123    |

  @feature_user_login
  @empty_email_field
  Scenario Outline: Login Screen for Recruiters
    Given the user leaves the Email ID field empty
    And the user enters a valid password in the Password field
    When the user clicks on the Login button
    Then the email field should show a validation error for being empty
    And the password should be accepted without errors
    And the Login button is clickable but does not proceed
    And the system does not redirect to the dashboard
    And the user remains on the login screen

  Examples:
    | email    | password          |
    |          | validPassword123   |

@empty_password_login
Scenario Outline: Login Screen for Recruiters
  When I enter "<email>" in the Email ID field
  And I leave the Password field empty
  And I click on the Login button
  Then the login screen should be displayed
  And the email address should be accepted without errors
  And the password field should show a validation error for being empty
  And the Login button should be clickable but does not proceed
  And the system should not redirect to the dashboard
  And the user should remain on the login screen

Examples:
  | email              |
  | krishna@gmail.com  |

@unregistered_email_login
Scenario Outline: Login when an unregistered email address is entered
  When I enter "<email>" in the Email ID field
  And I enter "<password>" in the Password field
  And I click on the Login button
  Then the login screen should be displayed
  And the email address should be accepted without errors
  And the password should be accepted without errors
  And the Login button should be clickable but not proceed
  And the system should not redirect to the dashboard
  And an error message should be displayed indicating the email is not registered

  Examples:
    | email                        | password       |
    | unregistered_email@example.com | valid_password |

@invalid_login
Scenario Outline: Login Screen for Recruiters
  Given the user enters a valid email address <email> in the Email ID field
  And the user enters a password <password> in the Password field
  When the user clicks on the Login button
  Then the user should see an error message indicating unsupported characters in the password
  And the Login button is clickable but does not proceed
  And the user should not be redirected to the dashboard

Examples:
  | email              | password        |
  | krishna@gmail.com  | p@ssw0rd!*      |

  @invalid_email_format
  Scenario Outline: Login Screen for Recruiters
    Given the user enters an email address with leading or trailing spaces in the Email ID field
    And the user enters a valid password in the Password field
    When the user clicks on the Login button
    Then the email address is rejected due to leading/trailing spaces
    And the password is accepted without errors
    And the Login button is clickable but does not proceed
    And the system does not redirect to the dashboard
    And an error message is displayed indicating invalid email format

    Examples:
      | email                     | password            |
      | " krishna@gmail.com "     | "validPassword123"  |

  @invalid-email
  Scenario Outline: Login Screen for Recruiters
    Given the user is on the Login Screen for Recruiters
    When I enter "<email>" in the Email ID field
    And I enter "<password>" in the Password field
    And I click the Login button
    Then the login screen should be displayed
    And the email address should be rejected due to invalid characters
    And the password should be accepted without errors
    And the Login button should be clickable but does not proceed
    And the system should not redirect to the dashboard
    And an error message should be displayed indicating invalid email format

    Examples:
      | email              | password           |
      | user@domain!com   | ValidPassword123   |

@valid_login_slow_network
Scenario Outline: Login Screen for Recruiters
  When I enter "<email>" in the Email ID field
  And I enter "<password>" in the Password field
  And I click on the Login button
  And I simulate a slow network response
  Then the login screen is displayed
  And the email address is accepted without errors
  And the password is accepted without errors
  And the Login button is clickable and responds to the click
  And a loading indicator is displayed while waiting for the response
  Then the user is eventually redirected to the dashboard successfully
  And the dashboard displays the recruiter's name and relevant information

Examples:
  | email               | password           |
  | krishna@gmail.com   | ValidPassword123   |

@toggle_password_visibility
Scenario Outline: Login Screen for Recruiters
  When I enter <password> in the Password field
  And I click on the 'Show/Hide Password' option
  Then the password should be displayed in plain text
  When I click on the 'Show/Hide Password' option
  Then the password should be hidden
  When I click on the 'Show/Hide Password' option
  Then the password should be displayed in plain text
  When I click on the 'Show/Hide Password' option
  Then the password should be hidden

Examples:
  | password          |
  | ValidPassword123  |

  @feature_user_login
  @valid_password_visibility
  Scenario Outline: Login Screen shows/hides password correctly
    When I enter "<password>" in the Password field
    And I click on the 'Show/Hide Password' option
    Then the password should be displayed in plain text
    When I enter "<new_password>" in the Password field
    And I click on the 'Show/Hide Password' option
    Then the password should be displayed in plain text
    When I click on the 'Show/Hide Password' option again
    Then the current password should be hidden

    Examples:
      | password                  | new_password                |
      | ValidPassword123          | AnotherValidPassword456     |

  @feature_user_login
  @valid-login-admin
  Scenario Outline: Login Screen for Admin
    When the user logs in as an Admin
    And I enter <password> in the Password field
    And I click on the 'Show/Hide Password' option
    Then the password should be displayed in plain text
    When I click on the 'Show/Hide Password' option again
    Then the password should be hidden

  @valid-login-recruiter
  Scenario Outline: Login Screen for Recruiter
    When the user logs out
    And the user logs in as a Recruiter
    And I enter <password> in the Password field
    And I click on the 'Show/Hide Password' option
    Then the password should be displayed in plain text
    When I click on the 'Show/Hide Password' option again
    Then the password should be hidden

  Examples:
    | password          |
    | validPassword123  |

@show_hide_password_chrome
Scenario Outline: Show/Hide Password option works correctly in <browser>
  When I open the login screen in "<browser>"
  And I enter a valid password in the Password field
  And I click on the 'Show/Hide Password' option
  Then the password is displayed in plain text in <browser> after the first click
  And I click on the 'Show/Hide Password' option again
  Then the password is hidden in <browser> after the second click

  Examples:
    | browser |
    | Chrome  |
    | Firefox |

  @feature_user_login
  @show_hide_password_test
  Scenario Outline: Login Screen for Recruiters
    When I enter "<password>" in the Password field
    And I click on the 'Show/Hide Password' option
    Then the invalid characters are displayed in plain text
    When I click on the 'Show/Hide Password' option again
    Then the invalid characters are hidden

    Examples:
      | password     |
      | !!!@@@###    |

@password_visibility
Scenario Outline: Login Screen for Recruiters
  When I enter <password> in the Password field
  And I click on the 'Show/Hide Password' option
  And I click the browser back button
  And I click the forward button to return to the Login Screen
  Then the Password field should be hidden

  Examples:
    | password          |
    | validPassword123  |

@show_hide_password
Scenario Outline: Login Screen for Recruiters
  When I enter a password that meets the maximum length requirement in the Password field
  And I click on the 'Show/Hide Password' option
  Then the maximum length password is displayed in plain text
  And I click on the 'Show/Hide Password' option again
  Then the maximum length password is hidden

Examples:
  | password                |
  | aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa |

@verify_show_hide_password
Scenario Outline: Login Screen for Recruiters
  When the user enables autofill for the Password field in the browser settings
  And the user clicks on the Password field to trigger autofill
  And the user clicks on the 'Show/Hide Password' option
  Then the autofilled password is displayed in plain text
  And the user clicks on the 'Show/Hide Password' option again
  Then the autofilled password is hidden

Examples:
  | action                       |
  | enable autofill             |
  | click on Password field      |
  | click on 'Show/Hide Password'|
  | click on 'Show/Hide Password'|

@check_login_button_state
Scenario Outline: Login Screen for Recruiters
  Given the user enters a valid email address <email> in the Email ID field
  And the user enters a valid password <password> in the Password field
  When the user clears the Email ID field
  Then the Login button should be disabled

Examples:
  | email              | password           |
  | krishna@gmail.com  | ValidPassword123   |

@valid_login_reenter_password
Scenario Outline: Login Screen for Recruiters
  Given the user enters <email> in the Email ID field
  And the user clears the Password field
  And the user re-enters <password> in the Password field
  Then the Login button is enabled

  Examples:
    | email              | password          |
    | krishna@gmail.com  | validPassword123  |

  @feature_user_login
  @valid_email_reenter
  Scenario Outline: Login Screen for Recruiters
    Given the user enters <password> in the Password field
    And the user clears the Email ID field
    And the user re-enters <email> in the Email ID field
    Then the Login button should be enabled

    Examples:
      | password          | email                   |
      | validPassword123  | validemail@example.com  |

@valid_email_corrected
Scenario Outline: Login Screen for Recruiters
  When I enter "<invalid_email>" in the Email ID field
  And I enter "<valid_password>" in the Password field
  And I correct the Email ID to "<valid_email>"
  Then the Login button should be enabled

  Examples:
    | invalid_email | valid_password      | valid_email        |
    | abc@          | validPassword123    | krishna@gmail.com   |

@valid-password-correction
Scenario Outline: Login Screen for Recruiters
  Given I enter a valid email address "<email>" in the Email ID field
  And I enter an invalid password "<invalid_password>" in the Password field
  When I correct the Password to a valid one "<valid_password>"
  Then the Login button should be enabled

Examples:
  | email              | invalid_password | valid_password      |
  | krishna@gmail.com  | 12345            | ValidPassword123    |

@valid_login
Scenario Outline: Login Screen for Recruiters
  Given the user copies a valid email address
  And the user pastes the email address into the Email ID field
  And the user copies a valid password
  And the user pastes the password into the Password field
  Then the Login button should be enabled

  Examples:
    | email               | password           |
    | krishna@gmail.com   | ValidPassword123   |

  @disabled_login_button
  Scenario Outline: Login Screen for Recruiters
    Given the Email ID field is <email_id>
    And I enter <password> in the Password field
    Then the Login button is disabled

    Examples:
      | email_id | password          |
      |          | ValidPassword123  |

  @disabled_login_button
  Scenario Outline: Login Screen for Recruiters
    Given the Email ID field is <email_id>
    And the Password field is <password>
    When the user observes the state of the Login button
    Then the Login button should be <button_state>

    Examples:
      | email_id | password | button_state   |
      | empty    | empty    | disabled        |

@invalid_login
Scenario Outline: Login Screen for Recruiters
  Given the user enters "<email>" in the Email ID field
  And the user enters "<password>" in the Password field
  Then the Login button should be disabled

  Examples:
    | email               | password |
    | krishna@gmail.com   | short    |

  @disabled_login_button
  Scenario Outline: Login Screen for Recruiters
    Given I enter a valid email address <email> in the Email ID field
    And I enter a password exceeding the maximum character limit <password> in the Password field
    Then the Login button should be disabled

    Examples:
      | email              | password     |
      | krishna@gmail.com  | a * 101      |

@disabled_login_button
Scenario Outline: Login Screen for Recruiters
  Given I enter "<email>" in the Email ID field
  And I enter "<password>" in the Password field
  Then the Login button should be disabled

  Examples:
    | email               | password          |
    |  krishna@gmail.com  | validPassword123  |

@valid_login_button_state
Scenario Outline: Login Screen for Recruiters
  Given the user enters "<email>" in the Email ID field
  And the user enters "<password>" in the Password field
  Then the Login button should be enabled

Examples:
  | email     | password  |
  | a@b.c    | pass123   |

  @feature_user_login
  @valid_email_incorrect_password
  Scenario Outline: Login Screen for Recruiters
    Given the user enters "<email>" in the Email ID field
    And the user enters "<password>" in the Password field
    And the user clicks on the Login button
    Then the system displays an error message indicating incorrect credentials
    And the Email ID field retains "<email>"
    And the Password field is cleared
    And the focus is on the Email ID field after refresh

    Examples:
      | email              | password       |
      | krishna@gmail.com  | wrongpassword  |

@valid_login
Scenario Outline: Login Screen for Recruiters
  Given the user is on the Login Screen
  When I enter "<email>" in the Email ID field
  And I enter "<password>" in the Password field
  And the user clicks the Login button
  Then the user should be redirected to the dashboard

  Examples:
    | email                   | password            |
    | recruiter@example.com   | SecurePassword123    |

  @failed_login_attempt
  Scenario Outline: Login Screen for Recruiters
    Given the user enters a valid email address <email> in the Email ID field
    And the user enters an incorrect password <incorrect_password> in the Password field
    And the user clicks on the Login button
    Then the system displays an error message indicating incorrect credentials
    And the Email ID field retains the previously entered valid email address
    And the Password field is cleared after the first attempt
    Given the user enters the correct password <correct_password> in the Password field
    And the user clicks on the Login button again
    Then the user is logged in successfully
    And the user is redirected to the dashboard

    Examples:
      | email              | incorrect_password | correct_password |
      | krishna@gmail.com  | wrongpassword      | correctpassword  |

  @feature_user_login
  @failed_login_test
  Scenario Outline: Login Screen for Recruiters
    Given the user enters a valid email address in the Email ID field
    And the user enters an incorrect password in the Password field
    And the user clicks on the Login button
    When the system processes the login request
    Then the system displays the Login screen again
    And the Email ID field retains the previously entered valid email address
    And the Password field is cleared
    And the focus is on the Email ID field
    And the user clicks the browser back button
    Then the system displays the Login screen again

  Examples:
    | email                | password          |
    | krishna@gmail.com    | invalid_password   |

  @case_insensitive_email_login
  Scenario Outline: Login Screen for Recruiters
    When I enter "<email>" in the Email ID field
    And I enter "<password>" in the Password field
    And I click on the Login button
    Then the user should be logged in successfully
    And the user should be redirected to the dashboard
    And a session should be created for the user
    And the welcome message should be displayed on the dashboard

    Examples:
      | email               | password            |
      | USER@EXAMPLE.COM    | CorrectPassword123  |

@valid_login_subdomain
Scenario Outline: Login Screen for Recruiters
  Given the user enters a valid email address with a subdomain "<email>"
  And the user enters the correct password "<password>"
  And the user clicks on the Login button
  Then the system logs the user in successfully with the subdomain email address
  And the user is redirected to the dashboard
  And the session is created for the user
  And the welcome message is displayed on the dashboard

Examples:
  | email                   | password        |
  | user@mail.example.com   | correctPassword |

@error_message_display
Scenario Outline: Login Screen for Recruiters
  Given the user enters <email> in the Email ID field
  And the user leaves the Password field empty
  When the user clicks on the Login button
  Then the system displays an error message indicating that the password cannot be empty
  And the Email ID field retains the valid email address
  And the Password field remains empty
  And the focus remains on the Password field

Examples:
  | email              |
  | krishna@gmail.com  |

@multiple_failed_logins
Scenario Outline: Login Screen for Recruiters
  When I enter "<email>" in the Email ID field
  And I enter an incorrect password in the Password field
  And I click on the Login button
  And I wait for the system to process the login request
  When I enter "<email>" in the Email ID field
  And I enter an incorrect password in the Password field
  And I click on the Login button
  And I wait for the system to process the login request
  When I enter "<email>" in the Email ID field
  And I enter an incorrect password in the Password field
  And I click on the Login button
  And I wait for the system to process the login request
  When I enter "<email>" in the Email ID field
  And I enter an incorrect password in the Password field
  And I click on the Login button
  And I wait for the system to process the login request
  When I enter "<email>" in the Email ID field
  And I enter an incorrect password in the Password field
  And I click on the Login button
  Then the system should display an error message after the final failed attempt
  And the Email ID field should retain "<email>" after each attempt
  And the Password field should be cleared after each attempt
  And the system may lock the account or display a warning message after multiple attempts

Examples:
  | email              |
  | krishna@gmail.com  |

@max_length_email
Scenario Outline: Login Screen for Recruiters with Maximum Length Email
  When I enter "<email>" in the Email ID field
  And I enter "<password>" in the Password field
  And I click on the Login button
  Then the system should accept the maximum length email address without errors
  And the Email ID field should retain "<email>"
  And the Password field should be cleared

  Examples:
    | email                                                                                                                                                                                                                     | password     |
    | aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa | anyPassword  |
    | aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa | anyPassword  |

@valid_email_special_characters
Scenario Outline: Login Screen for Recruiters
  Given the user enters a valid email address "<email>"
  And the user enters a password "<password>"
  When the user clicks on the Login button
  Then the system accepts the email address with special characters without errors
  And the email ID field retains the entered email address
  And the password field is cleared

Examples:
  | email                     | password     |
  | user.name+tag@example.com | password123  |

  @feature_user_login
  @invalid_email_format
  Scenario Outline: Login Screen for Recruiters
    Given the user enters "<email>" in the Email ID field
    And the user enters "<password>" in the Password field
    When the user clicks on the Login button
    Then the system displays an error message indicating that the email format is invalid
    And the Email ID field retains "<email>"
    And the Password field remains unchanged
    And the focus remains on the Email ID field

    Examples:
      | email                     | password         |
      | user..name@example.com    | anyPassword123   |

  @feature_user_login
  @valid_login
  Scenario Outline: Login Screen for Recruiters
    Given the user enters a valid email address <email> in the Email ID field
    And the user enters a valid password <password> that includes special characters
    When the user clicks on the Login button
    Then the user should be redirected to the dashboard
    And the dashboard should display the correct user information

    Examples:
      | email                  | password     |
      | recruiter@example.com  | P@ssw0rd!    |

@valid-login
Scenario Outline: Login Screen for Recruiters
  Given the user enters a valid email address <email> in the Email ID field
  And the user enters a valid password that includes numeric characters <password>
  When the user clicks on the Login button
  Then the user should be redirected to the dashboard
  And the dashboard displays the correct user information

Examples:
  | email                   | password          |
  | recruiter@example.com   | P@ssw0rd123!     |

@valid_login
Scenario Outline: Login Screen for Recruiters
  Given the user enters a valid email address <email> in the Email ID field
  And the user enters a valid password with mixed case <password>
  When the user clicks on the Login button
  Then the user should be redirected to the dashboard
  And the dashboard should display the correct user information

Examples:
  | email                   | password     |
  | recruiter@example.com   | P@ssW0rd!    |

  @invalid-email-login
  Scenario Outline: Login with Invalid Email Format
    When I enter "<email>" in the Email ID field
    And I enter "<password>" in the Password field
    And I click on the Login button
    Then the system should display an error message indicating invalid email format
    And the user should remain on the login screen

    Examples:
      | email                  | password      |
      | recruiterexample.com   | Password123   |

  @feature_user_login
  @invalid-login
  Scenario Outline: Login Screen for Recruiters
    Given the user enters "<email>" in the Email ID field
    And the user enters "<password>" in the Password field
    When the user clicks the Login button
    Then the system should display an error message indicating incorrect password
    And the user should remain on the login screen

    Examples:
      | email                   | password            |
      | recruiter@example.com   | WrongPassword123    |

  @feature_user_login
  @empty_email
  Scenario Outline: Login Screen for Recruiters
    Given the email ID field is <email>
    And I enter "<password>" in the password field
    When I click on the Login button
    Then the system should display an error message indicating that the email field is required
    And the user should remain on the login screen

    Examples:
      | email | password      |
      |       | Password123   |

  @feature_user_login
  @short_password
  Scenario Outline: Login Screen for Recruiters
    Given the user enters a valid email address <email> in the Email ID field
    And the user enters a password <password>
    When the user clicks on the Login button
    Then the user should see an error message indicating that the password is too short
    And the user remains on the login screen

    Examples:
      | email                   | password |
      | recruiter@example.com   | P@1     |

  @feature_user_login
  @valid_login
  Scenario Outline: Login Screen for Recruiters
    Given the user enters a valid email address <email>
    And the user enters a valid password <password>
    When the user clicks the Login button
    Then the user should be redirected to the dashboard
    And the dashboard should display the correct user information

    Examples:
      | email                      | password     |
      | recruiter+test@example.com | P@ssw0rd!    |

  @feature_user_login
  @valid-login-attempt
  Scenario Outline: Login Screen for Recruiters
    When I enter "<email>" in the Email ID field
    And I enter "<password>" in the Password field
    And I click on the Login button
    And I wait for the system to process the login request
    Then the recruiter should be redirected to the dashboard
    And the dashboard should display correctly
    And I log out from the dashboard

  @valid-login-attempt
  Scenario Outline: Login Screen for Recruiters (Attempt 2)
    When I enter "<email>" in the Email ID field
    And I enter "<password>" in the Password field
    And I click on the Login button
    And I wait for the system to process the login request
    Then the recruiter should be redirected to the dashboard
    And the dashboard should display correctly
    And I log out from the dashboard

  @valid-login-attempt
  Scenario Outline: Login Screen for Recruiters (Attempt 3)
    When I enter "<email>" in the Email ID field
    And I enter "<password>" in the Password field
    And I click on the Login button
    And I wait for the system to process the login request
    Then the recruiter should be redirected to the dashboard
    And the dashboard should display correctly
    And I log out from the dashboard
    Then the system does not lock the account after three successful logins

  Examples:
    | email                   | password            |
    | recruiter@example.com   | SecurePassword123   |

@valid_login
Scenario Outline: Login Screen for Recruiters
  Given the recruiter enters a valid email address in the Email ID field
  And the recruiter enters a valid password in the Password field
  And the recruiter clicks on the Login button
  When the system processes the login request
  And the recruiter uses the browser back button to return to the login screen
  Then the login screen is displayed correctly

  Examples:
    | email                | password           |
    | krishna@gmail.com    | ValidPassword123   |

  @feature_user_login
  @valid-login
  Scenario Outline: Login Screen for Recruiters
    Given I enter a valid email address in the Email ID field
    And I enter a valid password in the Password field
    And I click on the Login button
    And I observe the system's responsiveness during the login process
    And I wait for the system to process the login request
    Then the dashboard should load without delay

    Examples:
      | email                   | password          |
      | recruiter@example.com   | ValidPassword123   |

  @invalid-email-login
  Scenario Outline: Verify that the system does not allow login when an invalid email address is entered
    Given the user enters "<email>" in the Email ID field
    And the user enters "<password>" in the Password field
    When the user clicks on the Login button
    Then the email address is rejected with an appropriate error message
    And the password field remains unchanged
    And the Login button is disabled or does not proceed with the login
    And the user remains on the login screen
    And no account lockout occurs

    Examples:
      | email   | password            |
      | abc@    | validPassword123    |

  @empty_password
  Scenario Outline: Login Screen for Recruiters
    Given I enter "<email>" in the Email ID field
    And I leave the Password field empty
    When I click on the Login button
    Then the system displays an error message indicating that the password field is required
    And the email address field remains unchanged
    And the Login button does not proceed with the login
    And the user remains on the login screen
    And no account lockout occurs

    Examples:
      | email              |
      | krishna@gmail.com  |

  @invalid-email-login
  Scenario Outline: Login Screen for Recruiters
    When I enter "<email>" in the Email ID field
    And I enter "<password>" in the Password field
    And I click on the Login button
    Then the system should display an error message indicating that the email format is invalid
    And the password field should remain unchanged
    And the Login button should not proceed with the login
    And the user should remain on the login screen
    And no account lockout should occur

    Examples:
      | email          | password            |
      | user@domain   | validPassword123    |

  @invalid-email-length
  Scenario Outline: Login Screen for Recruiters
    Given the user enters "<email>" in the Email ID field
    And the user enters "<password>" in the Password field
    When the user clicks the Login button
    Then the system displays an error message indicating that the email address exceeds the maximum length
    And the password field remains unchanged
    And the Login button does not proceed with the login
    And the user remains on the login screen
    And no account lockout occurs

    Examples:
      | email          | password           |
      | a * 100       | validPassword123   |

  @feature_user_login
  @invalid_login_existing_email
  Scenario Outline: Login Screen for Recruiters
    Given the user enters "<email>" in the Email ID field
    And the user enters "<password>" in the Password field
    When the user clicks on the Login button
    Then the system displays an error message indicating that the email address is already in use
    And the password field remains unchanged
    And the Login button does not proceed with the login
    And the user remains on the login screen
    And no account lockout occurs

    Examples:
      | email                      | password          |
      | existing_email@example.com | validPassword123  |

@valid_login_max_characters
Scenario Outline: Login Screen for Recruiters
  Given I enter an email address with the maximum allowed characters "<email>"
  And I enter a valid password "<password>"
  And I click on the Login button
  Then the recruiter should be redirected to the dashboard

Examples:
  | email                                                                                                           | password          |
  | a@a.aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa | ValidPassword123  |

  @valid_login_special_characters
  Scenario Outline: Login Screen for Recruiters
    Given the recruiter enters "<email>" in the Email ID field
    And the recruiter enters "<password>" in the Password field
    When the recruiter clicks on the Login button
    Then the recruiter should be redirected to the dashboard

    Examples:
      | email                     | password           |
      | krishna+test@gmail.com   | validPassword123   |

  @max_length_email_login
  Scenario Outline: Login Screen for Recruiters
    When I enter "<email>" in the Email ID field
    And I enter "<password>" in the Password field
    And I click the Login button
    Then the user should be redirected to the dashboard

    Examples:
      | email                                                                                     | password            |
      | a@b.cdefghijklmnopqrstuvwxyzabcdefghijklmnopqrstuvwxyzabcdefghijklmno | ValidPassword123!   |

  @feature_user_login
  @valid-login
  Scenario Outline: Login Screen for Recruiters
    Given the user enters a valid email address <email> in the Email ID field
    And the user enters a valid password <password> that includes numbers
    When the user clicks on the Login button
    Then the user should be redirected to the dashboard page
    And the dashboard should display the correct user information

    Examples:
      | email                   | password      |
      | recruiter@example.com   | Password123   |

@valid_login_case_sensitivity
Scenario Outline: Login with a valid email address in different case sensitivity
  When I enter "<email>"
  And I enter "<password>"
  And I click on the Login button
  Then the user should be redirected to the dashboard page
  And the dashboard displays the correct user information

  Examples:
    | email                    | password     |
    | RECRUITER@EXAMPLE.COM   | Password123  |
    | recruiter@example.com    | Password123  |
    | ReCrUiTeR@ExAmPlE.cOm   | Password123  |

@valid-login
Scenario Outline: Login Screen for Recruiters
  Given the user enters a valid email address <email>
  And the user enters a valid password <password>
  When the user clicks on the Login button
  And the system processes the login request
  Then the user should be redirected to the dashboard
  And the dashboard should display the correct user information

  Examples:
    | email                   | password        |
    | recruiter@example.com   | Passw0rd!23     |

@valid_login
Scenario Outline: Login Screen for Recruiters
  Given the user enters a valid email address <email>
  And the user enters a valid password <password>
  And the user clicks on the Login button
  When the system processes the login request
  Then the user should be redirected to the dashboard page
  And the dashboard should display the correct user information

Examples:
  | email                   | password  |
  | recruiter@example.com   | 12345678  |

  @feature_user_login
  @valid_login
  Scenario Outline: Login Screen for Recruiters
    Given the user enters a valid email address <email>
    And the user enters a valid password that includes spaces <password>
    When the user clicks on the Login button
    Then the user should be redirected to the dashboard page
    And the dashboard should display the correct user information

    Examples:
      | email                   | password        |
      | recruiter@example.com   | Password 123    |

@invalid-email-format
Scenario Outline: Login Screen for Recruiters
  When I enter "<email>" as the email address
  And I enter "<password>" as the password
  And I click on the Login button
  Then the user should see an error message indicating invalid email format
  And the password field should remain intact
  And the login button should not proceed
  And the user should remain on the login screen
  And no session should be created

Examples:
  | email                   | password     |
  | recruiterexample.com    | Password123  |

@empty_email
Scenario Outline: Login Screen for Recruiters
  Given the email field is <email>
  And I enter <password> as the password
  When I click on the Login button
  Then the email field should be rejected with an error message indicating it cannot be empty
  And the password field should remain intact
  And the login button should not proceed
  And the user should remain on the login screen
  And the error message should be clear and instructive
  And no session should be created

Examples:
  | email | password      |
  |       | Password123   |

  @empty_password
  Scenario Outline: Login Screen for Recruiters
    Given the user enters a valid email address <email>
    And the user leaves the password field empty
    When the user clicks on the Login button
    Then the user should see an error message indicating the password cannot be empty
    And the user should remain on the Login Screen
    And the login button should not proceed
    And no session should be created

    Examples:
      | email                  |
      | recruiter@example.com  |

@invalid-email-login
Scenario Outline: Login Screen for Recruiters
  When I enter "<email>"
  And I enter "<password>"
  And I click on the Login button
  Then the user should see an error message indicating the email is not registered
  And the password field remains intact
  And the user should remain on the login screen
  And no session should be created

  Examples:
    | email                     | password     |
    | unregistered@example.com  | Password123  |

@invalid_login
Scenario Outline: Login Screen for Recruiters
  Given the user enters a valid email address <email>
  When the user enters a password that does not meet complexity <password>
  And the user clicks on the Login button
  Then the user should see an error message indicating the password does not meet complexity requirements
  And the user should remain on the login screen

  Examples:
    | email                   | password |
    | recruiter@example.com   | password |

  @invalid_password_length
  Scenario Outline: Login Screen for Recruiters
    Given the user enters a valid email address <email>
    And the user enters a password that exceeds the maximum length
    When the user clicks on the Login button
    Then the user should see an error message indicating the password exceeds maximum length
    And the user should remain on the Login Screen for Recruiters
    And the session should not be created

    Examples:
      | email                   |
      | recruiter@example.com   |

@invalid-password
Scenario Outline: Login Screen for Recruiters
  Given the user enters a valid email address <email>
  And the user enters a password that contains only letters <password>
  When the user clicks on the Login button
  Then the error message should indicate the password does not meet complexity requirements
  And the user should remain on the login screen

Examples:
  | email                   | password |
  | recruiter@example.com   | Password |

@maximum_length_login
Scenario Outline: Login Screen for Recruiters
  Given the user enters "<email>"
  And the user enters "<password>"
  When the user clicks the Login button
  And the user waits for the system to process the login request
  Then the user should be redirected to the dashboard page
  And the dashboard should display the correct user information

  Examples:
    | email                                                                                                           | password                                                                                                           |
    | a@longemailaddress.comaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa | a1234567890a1234567890a1234567890a1234567890a1234567890a1234567890a1234567890a1234567890a1234567890a1234567890a1234567890 |

@valid_login_recruiter
Scenario Outline: Login Screen for Recruiters
  Given the recruiter enters a valid email address <email>
  And the recruiter enters a minimum length valid password <password>
  When the recruiter clicks on the Login button
  Then the recruiter should be redirected to the dashboard page
  And the dashboard should display the correct user information

  Examples:
    | email                   | password |
    | recruiter@example.com   | P1      |

  @valid_login
  Scenario Outline: Login Screen for Recruiters
    Given the user enters "<email>"
    And the user enters "<password>"
    When the user clicks the Login button
    And the system processes the login request
    Then the user should be redirected to the dashboard page
    And the dashboard should display the correct user information

    Examples:
      | email                       | password     |
      | recruiter+test@example.com  | Password123  |
