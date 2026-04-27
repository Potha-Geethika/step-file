package com.step-file.stepdefinitions;

import com..utils.ElementUtils;
import org.junit.Assert;
import com..driverfactory.DriverFactory;
import com.step-file.pages.LoginScreenForRecruitersPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
public class LoginScreenForRecruiters extends DriverFactory {
LoginScreenForRecruitersPage loginScreenForRecruitersPage = new LoginScreenForRecruitersPage(driver);
@Given("the user opens the application in a web browser")
public void the_user_opens_the_application_in_a_web_browser() {
driver = DriverFactory.getDriver();
}
@When("the user waits for the Welcome page to load completely")
public void the_user_waits_for_the_welcome_page_to_load_completely() {
loginScreenForRecruitersPage.waitForWelcomePageToLoad();
}
@And("the user looks for the 'Get Started' button on the page")
public void the_user_looks_for_the_get_started_button_on_the_page() {
loginScreenForRecruitersPage.findGetStartedButton();
}
@Then("the user should see the 'Get Started' button")
public void the_user_should_see_the_get_started_button() {
"Get Started button should be visible", loginScreenForRecruitersPage.isGetStartedButtonVisible();
}
@And("the button text should be {string}")
public void the_button_text_should_be(String buttonText) {
Assert.assertEquals("Button text should match", buttonText, loginScreenForRecruitersPage.getGetStartedButtonText());
}
@And("the button should be visible and clickable")
public void the_button_should_be_visible_and_clickable() {
"Get Started button should be clickable", loginScreenForRecruitersPage.isGetStartedButtonClickable();
}
@When("the user locates the 'Get Started' button on the Welcome page")
public void the_user_locates_the_get_started_button_on_the_welcome_page() {
loginScreenForRecruitersPage.findGetStartedButton();
}
@And("the user clicks on the 'Get Started' button")
public void the_user_clicks_on_the_get_started_button() {
loginScreenForRecruitersPage.clickGetStartedButton();
}
@And("the user waits for the navigation to complete")
public void the_user_waits_for_the_navigation_to_complete() {
loginScreenForRecruitersPage.waitForNavigationToComplete();
}
@Then("the URL should change to the Organization signup page")
public void the_url_should_change_to_the_organization_signup_page() {
Assert.assertEquals("URL should be Organization signup page", "expected_organization_signup_url", driver.getCurrentUrl());
}
@And("the Organization signup screen elements should be displayed")
public void the_organization_signup_screen_elements_should_be_displayed() {
"Organization signup screen should be displayed", loginScreenForRecruitersPage.isOrganizationSignupScreenDisplayed();
}
@And("the page title should reflect the Organization signup")
public void the_page_title_should_reflect_the_organization_signup() {
Assert.assertEquals("Page title should be Organization Signup", "Organization Signup", driver.getTitle());
}
@When("I wait for the Organization signup screen to load completely")
public void i_wait_for_the_organization_signup_screen_to_load_completely() {
loginScreenForRecruitersPage.waitForOrganizationSignupScreenToLoad();
}
@And("I look for the 'Continue as Organization' button on the page")
public void i_look_for_the_continue_as_organization_button_on_the_page() {
loginScreenForRecruitersPage.findContinueAsOrganizationButton();
}
@Then("the button should be visible")
public void the_button_should_be_visible() {
"Continue as Organization button should be visible", loginScreenForRecruitersPage.isContinueAsOrganizationButtonVisible();
}
//    @And("the button text should be {string}")
// DUPLICATE METHOD:     public void the_button_text_should_be(String buttonText) {
// DUPLICATE METHOD:         Assert.assertEquals("Button text should match", buttonText, loginScreenForRecruitersPage.getContinueAsOrganizationButtonText());
// DUPLICATE METHOD:     }
@And("the button should be enabled and clickable")
public void the_button_should_be_enabled_and_clickable() {
"Continue as Organization button should be enabled", loginScreenForRecruitersPage.isContinueAsOrganizationButtonEnabled();
}
@And("any additional instructions should be clearElement and informative")
public void any_additional_instructions_should_be_clear_and_informative() {
"Additional instructions should be clearElement", loginScreenForRecruitersPage.areAdditionalInstructionsClear();
}
@When("the user locates the 'Continue as Organization' button")
public void the_user_locates_the_continue_as_organization_button() {
loginScreenForRecruitersPage.findContinueAsOrganizationButton();
}
@And("the user clicks on the 'Continue as Organization' button")
public void the_user_clicks_on_the_continue_as_organization_button() {
loginScreenForRecruitersPage.clickContinueAsOrganizationButton();
}
@Then("the user should observe the URL change in the browser")
public void the_user_should_observe_the_url_change_in_the_browser() {
Assert.assertEquals("URL should change to Login page", "expected_login_page_url", driver.getCurrentUrl());
}
@And("the Login page elements should be present")
public void the_login_page_elements_should_be_present() {
"Login page elements should be present", loginScreenForRecruitersPage.isLoginPageElementsDisplayed();
}
@And("the page title should reflect the Login page")
public void the_page_title_should_reflect_the_login_page() {
Assert.assertEquals("Page title should be Login", "Login", driver.getTitle());
}
@When("the user locates the back button in the browser")
public void the_user_locates_the_back_button_in_the_browser() {
// Logic to locate the back button
}
@And("the user clicks the back button")
public void the_user_clicks_the_back_button() {
// Logic to clickElement the back button
}
//    @Then("the user should observe the URL change in the browser")
// DUPLICATE METHOD:     public void the_user_should_observe_the_url_change_in_the_browser() {
// DUPLICATE METHOD:         Assert.assertEquals("URL should change to Welcome page", "expected_welcome_page_url", driver.getCurrentUrl());
// DUPLICATE METHOD:     }
@And("the user should see the Welcome page elements")
public void the_user_should_see_the_welcome_page_elements() {
"Welcome page elements should be displayed", loginScreenForRecruitersPage.isWelcomePageElementsDisplayed();
}
@And("the page title should reflect the Welcome page")
public void the_page_title_should_reflect_the_welcome_page() {
Assert.assertEquals("Page title should be Welcome", "Welcome", driver.getTitle());
}
@When("the user clicks the refresh button")
public void the_user_clicks_the_refresh_button() {
driver.navigate().refresh();
}
@Then("the Organization signup screen should reload")
public void the_organization_signup_screen_should_reload() {
"Organization signup screen should reload", loginScreenForRecruitersPage.isOrganizationSignupScreenDisplayed();
}
@And("the 'Continue as Organization' button should be visible")
public void the_continue_as_organization_button_should_be_visible() {
"Continue as Organization button should be visible", loginScreenForRecruitersPage.isContinueAsOrganizationButtonVisible();
}
@And("the page title should indicate the Organization signup")
public void the_page_title_should_indicate_the_organization_signup() {
Assert.assertEquals("Page title should be Organization Signup", "Organization Signup", driver.getTitle());
}
@And("all elements should be intact and functional")
public void all_elements_should_be_intact_and_functional() {
"All elements should be functional", loginScreenForRecruitersPage.areAllElementsFunctional();
}
@Given("the back button is located in the browser")
public void the_back_button_is_located_in_the_browser() {
// Logic to confirm back button is located
}
@Then("the user should be redirected to the Organization signup screen")
public void the_user_should_be_redirected_to_the_organization_signup_screen() {
"User should be redirected to Organization signup screen", loginScreenForRecruitersPage.isOrganizationSignupScreenDisplayed();
}
//    @And("the URL should change to the Organization signup page")
// DUPLICATE METHOD:     public void the_url_should_change_to_the_organization_signup_page() {
// DUPLICATE METHOD:         Assert.assertEquals("URL should be Organization signup page", "expected_organization_signup_url", driver.getCurrentUrl());
// DUPLICATE METHOD:     }
//    @And("the Organization signup screen elements should be displayed")
// DUPLICATE METHOD:     public void the_organization_signup_screen_elements_should_be_displayed() {
// DUPLICATE METHOD:         "Organization signup screen should be displayed", loginScreenForRecruitersPage.isOrganizationSignupScreenDisplayed();
// DUPLICATE METHOD:     }
@And("the page title should indicate the Organization signup screen")
public void the_page_title_should_indicate_the_organization_signup_screen() {
Assert.assertEquals("Page title should be Organization Signup", "Organization Signup", driver.getTitle());
}
@When("the user locates the 'Get Started' button")
public void the_user_locates_the_get_started_button() {
loginScreenForRecruitersPage.findGetStartedButton();
}
@When("the user clicks the 'Get Started' button")
public void the_user_clicks_the_get_started_button() {
loginScreenForRecruitersPage.clickGetStartedButton();
}
@Then("a loading indicator appears during navigation")
public void a_loading_indicator_appears_during_navigation() {
"Loading indicator should be visible", loginScreenForRecruitersPage.isLoadingIndicatorVisible();
}
@And("the Organization signup screen loads successfully")
public void the_organization_signup_screen_loads_successfully() {
"Organization signup screen should load successfully", loginScreenForRecruitersPage.isOrganizationSignupScreenDisplayed();
}
@When("the user clicks the 'Continue as Organization' button")
public void the_user_clicks_the_continue_as_organization_button() {
loginScreenForRecruitersPage.clickContinueAsOrganizationButton();
}
@Then("a loading indicator appears during navigation to the Login page")
public void a_loading_indicator_appears_during_navigation_to_the_login_page() {
"Loading indicator should be visible", loginScreenForRecruitersPage.isLoadingIndicatorVisible();
}
@And("the Login page loads successfully")
public void the_login_page_loads_successfully() {
"Login page should load successfully", loginScreenForRecruitersPage.isLoginPageElementsDisplayed();
}
@When("the user attempts to locate the 'Get Started' button")
public void the_user_attempts_to_locate_the_get_started_button() {
// Logic to attempt to locate the button
}
@Then("the application should load successfully")
public void the_application_should_load_successfully() {
"Application should load successfully", loginScreenForRecruitersPage.isApplicationLoaded();
}
@And("the Welcome page should be displayed")
public void the_welcome_page_should_be_displayed() {
"Welcome page should be displayed", loginScreenForRecruitersPage.isWelcomePageDisplayed();
}
@And("the 'Get Started' button should not be found")
public void the_get_started_button_should_not_be_found() {
"Get Started button should not be visible", loginScreenForRecruitersPage.isGetStartedButtonVisible();
}
@And("no error messages should be displayed")
public void no_error_messages_should_be_displayed() {
"No error messages should be displayed", loginScreenForRecruitersPage.isErrorMessageDisplayed();
}
@And("the user should remain on the Welcome page without navigation")
public void the_user_should_remain_on_the_welcome_page_without_navigation() {
"User should remain on Welcome page", loginScreenForRecruitersPage.isWelcomePageDisplayed();
}
@Given("the application is closed to simulate a crash")
public void the_application_is_closed_to_simulate_a_crash() {
// Logic to simulate application crash
}
@When("I open the application again")
public void i_open_the_application_again() {
driver = DriverFactory.getDriver();
}
@And("I navigate to the Welcome page")
public void i_navigate_to_the_welcome_page() {
loginScreenForRecruitersPage.navigateToWelcomePage();
}
@And("I locate the 'Get Started' button")
public void i_locate_the_get_started_button() {
loginScreenForRecruitersPage.findGetStartedButton();
}
@And("I click the 'Get Started' button")
public void i_click_the_get_started_button() {
loginScreenForRecruitersPage.clickGetStartedButton();
}
@Then("the application should reopen successfully")
public void the_application_should_reopen_successfully() {
"Application should reopen successfully", loginScreenForRecruitersPage.isApplicationLoaded();
}
//    @And("the Welcome page should be displayed")
// DUPLICATE METHOD:     public void the_welcome_page_should_be_displayed() {
// DUPLICATE METHOD:         "Welcome page should be displayed", loginScreenForRecruitersPage.isWelcomePageDisplayed();
// DUPLICATE METHOD:     }
@And("the 'Get Started' button should be visible")
public void the_get_started_button_should_be_visible() {
"Get Started button should be visible", loginScreenForRecruitersPage.isGetStartedButtonVisible();
}
@And("the user should be able to click the button without issues")
public void the_user_should_be_able_to_click_the_button_without_issues() {
"User should be able to clickElement the button", loginScreenForRecruitersPage.isGetStartedButtonClickable();
}
@When("I simulate slow network conditions using browser developer tools")
public void i_simulate_slow_network_conditions_using_browser_developer_tools() {
// Logic to simulate slow network conditions
}
@And("I locate the 'Continue as Organization' button")
public void i_locate_the_continue_as_organization_button() {
loginScreenForRecruitersPage.findContinueAsOrganizationButton();
}
@And("I click on the 'Continue as Organization' button")
public void i_click_on_the_continue_as_organization_button() {
loginScreenForRecruitersPage.clickContinueAsOrganizationButton();
}
@Then("the user should be redirected to the Login page after a delay")
public void the_user_should_be_redirected_to_the_login_page_after_a_delay() {
Assert.assertEquals("User should be redirected to Login page", "expected_login_page_url", driver.getCurrentUrl());
}
@And("the URL should change to the Login page")
public void the_url_should_change_to_the_login_page() {
Assert.assertEquals("URL should be Login page", "expected_login_page_url", driver.getCurrentUrl());
}
@And("the Login page elements should be displayed after loading")
public void the_login_page_elements_should_be_displayed_after_loading() {
"Login page elements should be displayed", loginScreenForRecruitersPage.isLoginPageElementsDisplayed();
}
@And("the page title should indicate the Login page")
public void the_page_title_should_indicate_the_login_page() {
Assert.assertEquals("Page title should be Login", "Login", driver.getTitle());
}
//    @When("the user clicks on the 'Continue as Organization' button")
// DUPLICATE METHOD:     public void the_user_clicks_on_the_continue_as_organization_button() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.clickContinueAsOrganizationButton();
// DUPLICATE METHOD:     }
@Then("the application attempts to load the Login page")
public void the_application_attempts_to_load_the_login_page() {
// Logic to check if the application attempts to load the page
}
@And("an error message indicating no internet connection is displayed")
public void an_error_message_indicating_no_internet_connection_is_displayed() {
"No internet connection error should be displayed", loginScreenForRecruitersPage.isNoInternetConnectionErrorDisplayed();
}
@And("the user remains on the Organization signup screen")
public void the_user_remains_on_the_organization_signup_screen() {
"User should remain on Organization signup screen", loginScreenForRecruitersPage.isOrganizationSignupScreenDisplayed();
}
@And("no navigation occurs")
public void no_navigation_occurs() {
Assert.assertEquals("URL should remain on Organization signup page", "expected_organization_signup_url", driver.getCurrentUrl());
}
@And("the user can still see the 'Continue as Organization' button")
public void the_user_can_still_see_the_continue_as_organization_button() {
"Continue as Organization button should be visible", loginScreenForRecruitersPage.isContinueAsOrganizationButtonVisible();
}
@When("the user enters the URL for the Organization signup screen directly")
public void the_user_enters_the_url_for_the_organization_signup_screen_directly() {
driver.get("expected_organization_signup_url");
}
@And("the user presses Enter to navigate")
public void the_user_presses_enter_to_navigate() {
// Logic to simulate pressing Enter
}
@Then("an error message or redirect to the Welcome page is displayed")
public void an_error_message_or_redirect_to_the_welcome_page_is_displayed() {
"Error message should be displayed", loginScreenForRecruitersPage.isErrorMessageDisplayed();
}
@And("the user is redirected to the Welcome page")
public void the_user_is_redirected_to_the_welcome_page() {
"User should be redirected to Welcome page", loginScreenForRecruitersPage.isWelcomePageDisplayed();
}
@And("the Welcome page elements are displayed")
public void the_welcome_page_elements_are_displayed() {
"Welcome page elements should be displayed", loginScreenForRecruitersPage.isWelcomePageElementsDisplayed();
}
//    @When("the user enters the URL for the Organization signup screen directly")
// DUPLICATE METHOD:     public void the_user_enters_the_url_for_the_organization_signup_screen_directly() {
// DUPLICATE METHOD:         driver.get("expected_organization_signup_url");
// DUPLICATE METHOD:     }
//    @And("the user presses Enter to navigate")
// DUPLICATE METHOD:     public void the_user_presses_enter_to_navigate() {
// DUPLICATE METHOD:         // Logic to simulate pressing Enter
// DUPLICATE METHOD:     }
//    @Then("an error message or redirect to the Welcome page is displayed")
// DUPLICATE METHOD:     public void an_error_message_or_redirect_to_the_welcome_page_is_displayed() {
// DUPLICATE METHOD:         "Error message should be displayed", loginScreenForRecruitersPage.isErrorMessageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the user is redirected to the Welcome page")
// DUPLICATE METHOD:     public void the_user_is_redirected_to_the_welcome_page() {
// DUPLICATE METHOD:         "User should be redirected to Welcome page", loginScreenForRecruitersPage.isWelcomePageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the Welcome page elements are displayed")
// DUPLICATE METHOD:     public void the_welcome_page_elements_are_displayed() {
// DUPLICATE METHOD:         "Welcome page elements should be displayed", loginScreenForRecruitersPage.isWelcomePageElementsDisplayed();
// DUPLICATE METHOD:     }
//    @Given("the application is closed to simulate a crash")
// DUPLICATE METHOD:     public void the_application_is_closed_to_simulate_a_crash() {
// DUPLICATE METHOD:         // Logic to simulate application crash
// DUPLICATE METHOD:     }
//    @When("I open the application again")
// DUPLICATE METHOD:     public void i_open_the_application_again() {
// DUPLICATE METHOD:         driver = DriverFactory.getDriver();
// DUPLICATE METHOD:     }
//    @And("I navigate to the Welcome page")
// DUPLICATE METHOD:     public void i_navigate_to_the_welcome_page() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.navigateToWelcomePage();
// DUPLICATE METHOD:     }
//    @And("I locate the 'Get Started' button")
// DUPLICATE METHOD:     public void i_locate_the_get_started_button() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.findGetStartedButton();
// DUPLICATE METHOD:     }
//    @And("I click the 'Get Started' button")
// DUPLICATE METHOD:     public void i_click_the_get_started_button() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.clickGetStartedButton();
// DUPLICATE METHOD:     }
//    @Then("the application should reopen successfully")
// DUPLICATE METHOD:     public void the_application_should_reopen_successfully() {
// DUPLICATE METHOD:         "Application should reopen successfully", loginScreenForRecruitersPage.isApplicationLoaded();
// DUPLICATE METHOD:     }
//    @And("the Welcome page should be displayed")
// DUPLICATE METHOD:     public void the_welcome_page_should_be_displayed() {
// DUPLICATE METHOD:         "Welcome page should be displayed", loginScreenForRecruitersPage.isWelcomePageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the 'Get Started' button should be visible")
// DUPLICATE METHOD:     public void the_get_started_button_should_be_visible() {
// DUPLICATE METHOD:         "Get Started button should be visible", loginScreenForRecruitersPage.isGetStartedButtonVisible();
// DUPLICATE METHOD:     }
//    @And("the user should be able to click the button without issues")
// DUPLICATE METHOD:     public void the_user_should_be_able_to_click_the_button_without_issues() {
// DUPLICATE METHOD:         "User should be able to clickElement the button", loginScreenForRecruitersPage.isGetStartedButtonClickable();
// DUPLICATE METHOD:     }
//    @When("I simulate slow network conditions using browser developer tools")
// DUPLICATE METHOD:     public void i_simulate_slow_network_conditions_using_browser_developer_tools() {
// DUPLICATE METHOD:         // Logic to simulate slow network conditions
// DUPLICATE METHOD:     }
//    @And("I locate the 'Continue as Organization' button")
// DUPLICATE METHOD:     public void i_locate_the_continue_as_organization_button() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.findContinueAsOrganizationButton();
// DUPLICATE METHOD:     }
//    @And("I click on the 'Continue as Organization' button")
// DUPLICATE METHOD:     public void i_click_on_the_continue_as_organization_button() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.clickContinueAsOrganizationButton();
// DUPLICATE METHOD:     }
//    @Then("the user should be redirected to the Login page after a delay")
// DUPLICATE METHOD:     public void the_user_should_be_redirected_to_the_login_page_after_a_delay() {
// DUPLICATE METHOD:         Assert.assertEquals("User should be redirected to Login page", "expected_login_page_url", driver.getCurrentUrl());
// DUPLICATE METHOD:     }
//    @And("the URL should change to the Login page")
// DUPLICATE METHOD:     public void the_url_should_change_to_the_login_page() {
// DUPLICATE METHOD:         Assert.assertEquals("URL should be Login page", "expected_login_page_url", driver.getCurrentUrl());
// DUPLICATE METHOD:     }
//    @And("the Login page elements should be displayed after loading")
// DUPLICATE METHOD:     public void the_login_page_elements_should_be_displayed_after_loading() {
// DUPLICATE METHOD:         "Login page elements should be displayed", loginScreenForRecruitersPage.isLoginPageElementsDisplayed();
// DUPLICATE METHOD:     }
//    @And("the page title should indicate the Login page")
// DUPLICATE METHOD:     public void the_page_title_should_indicate_the_login_page() {
// DUPLICATE METHOD:         Assert.assertEquals("Page title should be Login", "Login", driver.getTitle());
// DUPLICATE METHOD:     }
//    @When("the user clicks on the 'Continue as Organization' button")
// DUPLICATE METHOD:     public void the_user_clicks_on_the_continue_as_organization_button() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.clickContinueAsOrganizationButton();
// DUPLICATE METHOD:     }
//    @Then("the application attempts to load the Login page")
// DUPLICATE METHOD:     public void the_application_attempts_to_load_the_login_page() {
// DUPLICATE METHOD:         // Logic to check if the application attempts to load the page
// DUPLICATE METHOD:     }
//    @And("an error message indicating no internet connection is displayed")
// DUPLICATE METHOD:     public void an_error_message_indicating_no_internet_connection_is_displayed() {
// DUPLICATE METHOD:         "No internet connection error should be displayed", loginScreenForRecruitersPage.isNoInternetConnectionErrorDisplayed();
// DUPLICATE METHOD:     }
//    @And("the user remains on the Organization signup screen")
// DUPLICATE METHOD:     public void the_user_remains_on_the_organization_signup_screen() {
// DUPLICATE METHOD:         "User should remain on Organization signup screen", loginScreenForRecruitersPage.isOrganizationSignupScreenDisplayed();
// DUPLICATE METHOD:     }
//    @And("no navigation occurs")
// DUPLICATE METHOD:     public void no_navigation_occurs() {
// DUPLICATE METHOD:         Assert.assertEquals("URL should remain on Organization signup page", "expected_organization_signup_url", driver.getCurrentUrl());
// DUPLICATE METHOD:     }
//    @And("the user can still see the 'Continue as Organization' button")
// DUPLICATE METHOD:     public void the_user_can_still_see_the_continue_as_organization_button() {
// DUPLICATE METHOD:         "Continue as Organization button should be visible", loginScreenForRecruitersPage.isContinueAsOrganizationButtonVisible();
// DUPLICATE METHOD:     }
//    @When("the user enters the URL for the Organization signup screen directly")
// DUPLICATE METHOD:     public void the_user_enters_the_url_for_the_organization_signup_screen_directly() {
// DUPLICATE METHOD:         driver.get("expected_organization_signup_url");
// DUPLICATE METHOD:     }
//    @And("the user presses Enter to navigate")
// DUPLICATE METHOD:     public void the_user_presses_enter_to_navigate() {
// DUPLICATE METHOD:         // Logic to simulate pressing Enter
// DUPLICATE METHOD:     }
//    @Then("an error message or redirect to the Welcome page is displayed")
// DUPLICATE METHOD:     public void an_error_message_or_redirect_to_the_welcome_page_is_displayed() {
// DUPLICATE METHOD:         "Error message should be displayed", loginScreenForRecruitersPage.isErrorMessageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the user is redirected to the Welcome page")
// DUPLICATE METHOD:     public void the_user_is_redirected_to_the_welcome_page() {
// DUPLICATE METHOD:         "User should be redirected to Welcome page", loginScreenForRecruitersPage.isWelcomePageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the Welcome page elements are displayed")
// DUPLICATE METHOD:     public void the_welcome_page_elements_are_displayed() {
// DUPLICATE METHOD:         "Welcome page elements should be displayed", loginScreenForRecruitersPage.isWelcomePageElementsDisplayed();
// DUPLICATE METHOD:     }
//    @When("the user enters the URL for the Organization signup screen directly")
// DUPLICATE METHOD:     public void the_user_enters_the_url_for_the_organization_signup_screen_directly() {
// DUPLICATE METHOD:         driver.get("expected_organization_signup_url");
// DUPLICATE METHOD:     }
//    @And("the user presses Enter to navigate")
// DUPLICATE METHOD:     public void the_user_presses_enter_to_navigate() {
// DUPLICATE METHOD:         // Logic to simulate pressing Enter
// DUPLICATE METHOD:     }
//    @Then("an error message or redirect to the Welcome page is displayed")
// DUPLICATE METHOD:     public void an_error_message_or_redirect_to_the_welcome_page_is_displayed() {
// DUPLICATE METHOD:         "Error message should be displayed", loginScreenForRecruitersPage.isErrorMessageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the user is redirected to the Welcome page")
// DUPLICATE METHOD:     public void the_user_is_redirected_to_the_welcome_page() {
// DUPLICATE METHOD:         "User should be redirected to Welcome page", loginScreenForRecruitersPage.isWelcomePageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the Welcome page elements are displayed")
// DUPLICATE METHOD:     public void the_welcome_page_elements_are_displayed() {
// DUPLICATE METHOD:         "Welcome page elements should be displayed", loginScreenForRecruitersPage.isWelcomePageElementsDisplayed();
// DUPLICATE METHOD:     }
//    @Given("the application is closed to simulate a crash")
// DUPLICATE METHOD:     public void the_application_is_closed_to_simulate_a_crash() {
// DUPLICATE METHOD:         // Logic to simulate application crash
// DUPLICATE METHOD:     }
//    @When("I open the application again")
// DUPLICATE METHOD:     public void i_open_the_application_again() {
// DUPLICATE METHOD:         driver = DriverFactory.getDriver();
// DUPLICATE METHOD:     }
//    @And("I navigate to the Welcome page")
// DUPLICATE METHOD:     public void i_navigate_to_the_welcome_page() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.navigateToWelcomePage();
// DUPLICATE METHOD:     }
//    @And("I locate the 'Get Started' button")
// DUPLICATE METHOD:     public void i_locate_the_get_started_button() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.findGetStartedButton();
// DUPLICATE METHOD:     }
//    @And("I click the 'Get Started' button")
// DUPLICATE METHOD:     public void i_click_the_get_started_button() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.clickGetStartedButton();
// DUPLICATE METHOD:     }
//    @Then("the application should reopen successfully")
// DUPLICATE METHOD:     public void the_application_should_reopen_successfully() {
// DUPLICATE METHOD:         "Application should reopen successfully", loginScreenForRecruitersPage.isApplicationLoaded();
// DUPLICATE METHOD:     }
//    @And("the Welcome page should be displayed")
// DUPLICATE METHOD:     public void the_welcome_page_should_be_displayed() {
// DUPLICATE METHOD:         "Welcome page should be displayed", loginScreenForRecruitersPage.isWelcomePageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the 'Get Started' button should be visible")
// DUPLICATE METHOD:     public void the_get_started_button_should_be_visible() {
// DUPLICATE METHOD:         "Get Started button should be visible", loginScreenForRecruitersPage.isGetStartedButtonVisible();
// DUPLICATE METHOD:     }
//    @And("the user should be able to click the button without issues")
// DUPLICATE METHOD:     public void the_user_should_be_able_to_click_the_button_without_issues() {
// DUPLICATE METHOD:         "User should be able to clickElement the button", loginScreenForRecruitersPage.isGetStartedButtonClickable();
// DUPLICATE METHOD:     }
//    @When("I simulate slow network conditions using browser developer tools")
// DUPLICATE METHOD:     public void i_simulate_slow_network_conditions_using_browser_developer_tools() {
// DUPLICATE METHOD:         // Logic to simulate slow network conditions
// DUPLICATE METHOD:     }
//    @And("I locate the 'Continue as Organization' button")
// DUPLICATE METHOD:     public void i_locate_the_continue_as_organization_button() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.findContinueAsOrganizationButton();
// DUPLICATE METHOD:     }
//    @And("I click on the 'Continue as Organization' button")
// DUPLICATE METHOD:     public void i_click_on_the_continue_as_organization_button() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.clickContinueAsOrganizationButton();
// DUPLICATE METHOD:     }
//    @Then("the user should be redirected to the Login page after a delay")
// DUPLICATE METHOD:     public void the_user_should_be_redirected_to_the_login_page_after_a_delay() {
// DUPLICATE METHOD:         Assert.assertEquals("User should be redirected to Login page", "expected_login_page_url", driver.getCurrentUrl());
// DUPLICATE METHOD:     }
//    @And("the URL should change to the Login page")
// DUPLICATE METHOD:     public void the_url_should_change_to_the_login_page() {
// DUPLICATE METHOD:         Assert.assertEquals("URL should be Login page", "expected_login_page_url", driver.getCurrentUrl());
// DUPLICATE METHOD:     }
//    @And("the Login page elements should be displayed after loading")
// DUPLICATE METHOD:     public void the_login_page_elements_should_be_displayed_after_loading() {
// DUPLICATE METHOD:         "Login page elements should be displayed", loginScreenForRecruitersPage.isLoginPageElementsDisplayed();
// DUPLICATE METHOD:     }
//    @And("the page title should indicate the Login page")
// DUPLICATE METHOD:     public void the_page_title_should_indicate_the_login_page() {
// DUPLICATE METHOD:         Assert.assertEquals("Page title should be Login", "Login", driver.getTitle());
// DUPLICATE METHOD:     }
//    @When("the user clicks on the 'Continue as Organization' button")
// DUPLICATE METHOD:     public void the_user_clicks_on_the_continue_as_organization_button() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.clickContinueAsOrganizationButton();
// DUPLICATE METHOD:     }
//    @Then("the application attempts to load the Login page")
// DUPLICATE METHOD:     public void the_application_attempts_to_load_the_login_page() {
// DUPLICATE METHOD:         // Logic to check if the application attempts to load the page
// DUPLICATE METHOD:     }
//    @And("an error message indicating no internet connection is displayed")
// DUPLICATE METHOD:     public void an_error_message_indicating_no_internet_connection_is_displayed() {
// DUPLICATE METHOD:         "No internet connection error should be displayed", loginScreenForRecruitersPage.isNoInternetConnectionErrorDisplayed();
// DUPLICATE METHOD:     }
//    @And("the user remains on the Organization signup screen")
// DUPLICATE METHOD:     public void the_user_remains_on_the_organization_signup_screen() {
// DUPLICATE METHOD:         "User should remain on Organization signup screen", loginScreenForRecruitersPage.isOrganizationSignupScreenDisplayed();
// DUPLICATE METHOD:     }
//    @And("no navigation occurs")
// DUPLICATE METHOD:     public void no_navigation_occurs() {
// DUPLICATE METHOD:         Assert.assertEquals("URL should remain on Organization signup page", "expected_organization_signup_url", driver.getCurrentUrl());
// DUPLICATE METHOD:     }
//    @And("the user can still see the 'Continue as Organization' button")
// DUPLICATE METHOD:     public void the_user_can_still_see_the_continue_as_organization_button() {
// DUPLICATE METHOD:         "Continue as Organization button should be visible", loginScreenForRecruitersPage.isContinueAsOrganizationButtonVisible();
// DUPLICATE METHOD:     }
//    @When("the user enters the URL for the Organization signup screen directly")
// DUPLICATE METHOD:     public void the_user_enters_the_url_for_the_organization_signup_screen_directly() {
// DUPLICATE METHOD:         driver.get("expected_organization_signup_url");
// DUPLICATE METHOD:     }
//    @And("the user presses Enter to navigate")
// DUPLICATE METHOD:     public void the_user_presses_enter_to_navigate() {
// DUPLICATE METHOD:         // Logic to simulate pressing Enter
// DUPLICATE METHOD:     }
//    @Then("an error message or redirect to the Welcome page is displayed")
// DUPLICATE METHOD:     public void an_error_message_or_redirect_to_the_welcome_page_is_displayed() {
// DUPLICATE METHOD:         "Error message should be displayed", loginScreenForRecruitersPage.isErrorMessageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the user is redirected to the Welcome page")
// DUPLICATE METHOD:     public void the_user_is_redirected_to_the_welcome_page() {
// DUPLICATE METHOD:         "User should be redirected to Welcome page", loginScreenForRecruitersPage.isWelcomePageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the Welcome page elements are displayed")
// DUPLICATE METHOD:     public void the_welcome_page_elements_are_displayed() {
// DUPLICATE METHOD:         "Welcome page elements should be displayed", loginScreenForRecruitersPage.isWelcomePageElementsDisplayed();
// DUPLICATE METHOD:     }
//    @When("the user enters the URL for the Organization signup screen directly")
// DUPLICATE METHOD:     public void the_user_enters_the_url_for_the_organization_signup_screen_directly() {
// DUPLICATE METHOD:         driver.get("expected_organization_signup_url");
// DUPLICATE METHOD:     }
//    @And("the user presses Enter to navigate")
// DUPLICATE METHOD:     public void the_user_presses_enter_to_navigate() {
// DUPLICATE METHOD:         // Logic to simulate pressing Enter
// DUPLICATE METHOD:     }
//    @Then("an error message or redirect to the Welcome page is displayed")
// DUPLICATE METHOD:     public void an_error_message_or_redirect_to_the_welcome_page_is_displayed() {
// DUPLICATE METHOD:         "Error message should be displayed", loginScreenForRecruitersPage.isErrorMessageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the user is redirected to the Welcome page")
// DUPLICATE METHOD:     public void the_user_is_redirected_to_the_welcome_page() {
// DUPLICATE METHOD:         "User should be redirected to Welcome page", loginScreenForRecruitersPage.isWelcomePageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the Welcome page elements are displayed")
// DUPLICATE METHOD:     public void the_welcome_page_elements_are_displayed() {
// DUPLICATE METHOD:         "Welcome page elements should be displayed", loginScreenForRecruitersPage.isWelcomePageElementsDisplayed();
// DUPLICATE METHOD:     }
//    @Given("the application is closed to simulate a crash")
// DUPLICATE METHOD:     public void the_application_is_closed_to_simulate_a_crash() {
// DUPLICATE METHOD:         // Logic to simulate application crash
// DUPLICATE METHOD:     }
//    @When("I open the application again")
// DUPLICATE METHOD:     public void i_open_the_application_again() {
// DUPLICATE METHOD:         driver = DriverFactory.getDriver();
// DUPLICATE METHOD:     }
//    @And("I navigate to the Welcome page")
// DUPLICATE METHOD:     public void i_navigate_to_the_welcome_page() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.navigateToWelcomePage();
// DUPLICATE METHOD:     }
//    @And("I locate the 'Get Started' button")
// DUPLICATE METHOD:     public void i_locate_the_get_started_button() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.findGetStartedButton();
// DUPLICATE METHOD:     }
//    @And("I click the 'Get Started' button")
// DUPLICATE METHOD:     public void i_click_the_get_started_button() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.clickGetStartedButton();
// DUPLICATE METHOD:     }
//    @Then("the application should reopen successfully")
// DUPLICATE METHOD:     public void the_application_should_reopen_successfully() {
// DUPLICATE METHOD:         "Application should reopen successfully", loginScreenForRecruitersPage.isApplicationLoaded();
// DUPLICATE METHOD:     }
//    @And("the Welcome page should be displayed")
// DUPLICATE METHOD:     public void the_welcome_page_should_be_displayed() {
// DUPLICATE METHOD:         "Welcome page should be displayed", loginScreenForRecruitersPage.isWelcomePageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the 'Get Started' button should be visible")
// DUPLICATE METHOD:     public void the_get_started_button_should_be_visible() {
// DUPLICATE METHOD:         "Get Started button should be visible", loginScreenForRecruitersPage.isGetStartedButtonVisible();
// DUPLICATE METHOD:     }
//    @And("the user should be able to click the button without issues")
// DUPLICATE METHOD:     public void the_user_should_be_able_to_click_the_button_without_issues() {
// DUPLICATE METHOD:         "User should be able to clickElement the button", loginScreenForRecruitersPage.isGetStartedButtonClickable();
// DUPLICATE METHOD:     }
//    @When("I simulate slow network conditions using browser developer tools")
// DUPLICATE METHOD:     public void i_simulate_slow_network_conditions_using_browser_developer_tools() {
// DUPLICATE METHOD:         // Logic to simulate slow network conditions
// DUPLICATE METHOD:     }
//    @And("I locate the 'Continue as Organization' button")
// DUPLICATE METHOD:     public void i_locate_the_continue_as_organization_button() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.findContinueAsOrganizationButton();
// DUPLICATE METHOD:     }
//    @And("I click on the 'Continue as Organization' button")
// DUPLICATE METHOD:     public void i_click_on_the_continue_as_organization_button() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.clickContinueAsOrganizationButton();
// DUPLICATE METHOD:     }
//    @Then("the user should be redirected to the Login page after a delay")
// DUPLICATE METHOD:     public void the_user_should_be_redirected_to_the_login_page_after_a_delay() {
// DUPLICATE METHOD:         Assert.assertEquals("User should be redirected to Login page", "expected_login_page_url", driver.getCurrentUrl());
// DUPLICATE METHOD:     }
//    @And("the URL should change to the Login page")
// DUPLICATE METHOD:     public void the_url_should_change_to_the_login_page() {
// DUPLICATE METHOD:         Assert.assertEquals("URL should be Login page", "expected_login_page_url", driver.getCurrentUrl());
// DUPLICATE METHOD:     }
//    @And("the Login page elements should be displayed after loading")
// DUPLICATE METHOD:     public void the_login_page_elements_should_be_displayed_after_loading() {
// DUPLICATE METHOD:         "Login page elements should be displayed", loginScreenForRecruitersPage.isLoginPageElementsDisplayed();
// DUPLICATE METHOD:     }
//    @And("the page title should indicate the Login page")
// DUPLICATE METHOD:     public void the_page_title_should_indicate_the_login_page() {
// DUPLICATE METHOD:         Assert.assertEquals("Page title should be Login", "Login", driver.getTitle());
// DUPLICATE METHOD:     }
//    @When("the user clicks on the 'Continue as Organization' button")
// DUPLICATE METHOD:     public void the_user_clicks_on_the_continue_as_organization_button() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.clickContinueAsOrganizationButton();
// DUPLICATE METHOD:     }
//    @Then("the application attempts to load the Login page")
// DUPLICATE METHOD:     public void the_application_attempts_to_load_the_login_page() {
// DUPLICATE METHOD:         // Logic to check if the application attempts to load the page
// DUPLICATE METHOD:     }
//    @And("an error message indicating no internet connection is displayed")
// DUPLICATE METHOD:     public void an_error_message_indicating_no_internet_connection_is_displayed() {
// DUPLICATE METHOD:         "No internet connection error should be displayed", loginScreenForRecruitersPage.isNoInternetConnectionErrorDisplayed();
// DUPLICATE METHOD:     }
//    @And("the user remains on the Organization signup screen")
// DUPLICATE METHOD:     public void the_user_remains_on_the_organization_signup_screen() {
// DUPLICATE METHOD:         "User should remain on Organization signup screen", loginScreenForRecruitersPage.isOrganizationSignupScreenDisplayed();
// DUPLICATE METHOD:     }
//    @And("no navigation occurs")
// DUPLICATE METHOD:     public void no_navigation_occurs() {
// DUPLICATE METHOD:         Assert.assertEquals("URL should remain on Organization signup page", "expected_organization_signup_url", driver.getCurrentUrl());
// DUPLICATE METHOD:     }
//    @And("the user can still see the 'Continue as Organization' button")
// DUPLICATE METHOD:     public void the_user_can_still_see_the_continue_as_organization_button() {
// DUPLICATE METHOD:         "Continue as Organization button should be visible", loginScreenForRecruitersPage.isContinueAsOrganizationButtonVisible();
// DUPLICATE METHOD:     }
//    @When("the user enters the URL for the Organization signup screen directly")
// DUPLICATE METHOD:     public void the_user_enters_the_url_for_the_organization_signup_screen_directly() {
// DUPLICATE METHOD:         driver.get("expected_organization_signup_url");
// DUPLICATE METHOD:     }
//    @And("the user presses Enter to navigate")
// DUPLICATE METHOD:     public void the_user_presses_enter_to_navigate() {
// DUPLICATE METHOD:         // Logic to simulate pressing Enter
// DUPLICATE METHOD:     }
//    @Then("an error message or redirect to the Welcome page is displayed")
// DUPLICATE METHOD:     public void an_error_message_or_redirect_to_the_welcome_page_is_displayed() {
// DUPLICATE METHOD:         "Error message should be displayed", loginScreenForRecruitersPage.isErrorMessageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the user is redirected to the Welcome page")
// DUPLICATE METHOD:     public void the_user_is_redirected_to_the_welcome_page() {
// DUPLICATE METHOD:         "User should be redirected to Welcome page", loginScreenForRecruitersPage.isWelcomePageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the Welcome page elements are displayed")
// DUPLICATE METHOD:     public void the_welcome_page_elements_are_displayed() {
// DUPLICATE METHOD:         "Welcome page elements should be displayed", loginScreenForRecruitersPage.isWelcomePageElementsDisplayed();
// DUPLICATE METHOD:     }
//    @When("the user enters the URL for the Organization signup screen directly")
// DUPLICATE METHOD:     public void the_user_enters_the_url_for_the_organization_signup_screen_directly() {
// DUPLICATE METHOD:         driver.get("expected_organization_signup_url");
// DUPLICATE METHOD:     }
//    @And("the user presses Enter to navigate")
// DUPLICATE METHOD:     public void the_user_presses_enter_to_navigate() {
// DUPLICATE METHOD:         // Logic to simulate pressing Enter
// DUPLICATE METHOD:     }
//    @Then("an error message or redirect to the Welcome page is displayed")
// DUPLICATE METHOD:     public void an_error_message_or_redirect_to_the_welcome_page_is_displayed() {
// DUPLICATE METHOD:         "Error message should be displayed", loginScreenForRecruitersPage.isErrorMessageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the user is redirected to the Welcome page")
// DUPLICATE METHOD:     public void the_user_is_redirected_to_the_welcome_page() {
// DUPLICATE METHOD:         "User should be redirected to Welcome page", loginScreenForRecruitersPage.isWelcomePageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the Welcome page elements are displayed")
// DUPLICATE METHOD:     public void the_welcome_page_elements_are_displayed() {
// DUPLICATE METHOD:         "Welcome page elements should be displayed", loginScreenForRecruitersPage.isWelcomePageElementsDisplayed();
// DUPLICATE METHOD:     }
//    @Given("the application is closed to simulate a crash")
// DUPLICATE METHOD:     public void the_application_is_closed_to_simulate_a_crash() {
// DUPLICATE METHOD:         // Logic to simulate application crash
// DUPLICATE METHOD:     }
//    @When("I open the application again")
// DUPLICATE METHOD:     public void i_open_the_application_again() {
// DUPLICATE METHOD:         driver = DriverFactory.getDriver();
// DUPLICATE METHOD:     }
//    @And("I navigate to the Welcome page")
// DUPLICATE METHOD:     public void i_navigate_to_the_welcome_page() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.navigateToWelcomePage();
// DUPLICATE METHOD:     }
//    @And("I locate the 'Get Started' button")
// DUPLICATE METHOD:     public void i_locate_the_get_started_button() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.findGetStartedButton();
// DUPLICATE METHOD:     }
//    @And("I click the 'Get Started' button")
// DUPLICATE METHOD:     public void i_click_the_get_started_button() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.clickGetStartedButton();
// DUPLICATE METHOD:     }
//    @Then("the application should reopen successfully")
// DUPLICATE METHOD:     public void the_application_should_reopen_successfully() {
// DUPLICATE METHOD:         "Application should reopen successfully", loginScreenForRecruitersPage.isApplicationLoaded();
// DUPLICATE METHOD:     }
//    @And("the Welcome page should be displayed")
// DUPLICATE METHOD:     public void the_welcome_page_should_be_displayed() {
// DUPLICATE METHOD:         "Welcome page should be displayed", loginScreenForRecruitersPage.isWelcomePageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the 'Get Started' button should be visible")
// DUPLICATE METHOD:     public void the_get_started_button_should_be_visible() {
// DUPLICATE METHOD:         "Get Started button should be visible", loginScreenForRecruitersPage.isGetStartedButtonVisible();
// DUPLICATE METHOD:     }
//    @And("the user should be able to click the button without issues")
// DUPLICATE METHOD:     public void the_user_should_be_able_to_click_the_button_without_issues() {
// DUPLICATE METHOD:         "User should be able to clickElement the button", loginScreenForRecruitersPage.isGetStartedButtonClickable();
// DUPLICATE METHOD:     }
//    @When("I simulate slow network conditions using browser developer tools")
// DUPLICATE METHOD:     public void i_simulate_slow_network_conditions_using_browser_developer_tools() {
// DUPLICATE METHOD:         // Logic to simulate slow network conditions
// DUPLICATE METHOD:     }
//    @And("I locate the 'Continue as Organization' button")
// DUPLICATE METHOD:     public void i_locate_the_continue_as_organization_button() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.findContinueAsOrganizationButton();
// DUPLICATE METHOD:     }
//    @And("I click on the 'Continue as Organization' button")
// DUPLICATE METHOD:     public void i_click_on_the_continue_as_organization_button() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.clickContinueAsOrganizationButton();
// DUPLICATE METHOD:     }
//    @Then("the user should be redirected to the Login page after a delay")
// DUPLICATE METHOD:     public void the_user_should_be_redirected_to_the_login_page_after_a_delay() {
// DUPLICATE METHOD:         Assert.assertEquals("User should be redirected to Login page", "expected_login_page_url", driver.getCurrentUrl());
// DUPLICATE METHOD:     }
//    @And("the URL should change to the Login page")
// DUPLICATE METHOD:     public void the_url_should_change_to_the_login_page() {
// DUPLICATE METHOD:         Assert.assertEquals("URL should be Login page", "expected_login_page_url", driver.getCurrentUrl());
// DUPLICATE METHOD:     }
//    @And("the Login page elements should be displayed after loading")
// DUPLICATE METHOD:     public void the_login_page_elements_should_be_displayed_after_loading() {
// DUPLICATE METHOD:         "Login page elements should be displayed", loginScreenForRecruitersPage.isLoginPageElementsDisplayed();
// DUPLICATE METHOD:     }
//    @And("the page title should indicate the Login page")
// DUPLICATE METHOD:     public void the_page_title_should_indicate_the_login_page() {
// DUPLICATE METHOD:         Assert.assertEquals("Page title should be Login", "Login", driver.getTitle());
// DUPLICATE METHOD:     }
//    @When("the user clicks on the 'Continue as Organization' button")
// DUPLICATE METHOD:     public void the_user_clicks_on_the_continue_as_organization_button() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.clickContinueAsOrganizationButton();
// DUPLICATE METHOD:     }
//    @Then("the application attempts to load the Login page")
// DUPLICATE METHOD:     public void the_application_attempts_to_load_the_login_page() {
// DUPLICATE METHOD:         // Logic to check if the application attempts to load the page
// DUPLICATE METHOD:     }
//    @And("an error message indicating no internet connection is displayed")
// DUPLICATE METHOD:     public void an_error_message_indicating_no_internet_connection_is_displayed() {
// DUPLICATE METHOD:         "No internet connection error should be displayed", loginScreenForRecruitersPage.isNoInternetConnectionErrorDisplayed();
// DUPLICATE METHOD:     }
//    @And("the user remains on the Organization signup screen")
// DUPLICATE METHOD:     public void the_user_remains_on_the_organization_signup_screen() {
// DUPLICATE METHOD:         "User should remain on Organization signup screen", loginScreenForRecruitersPage.isOrganizationSignupScreenDisplayed();
// DUPLICATE METHOD:     }
//    @And("no navigation occurs")
// DUPLICATE METHOD:     public void no_navigation_occurs() {
// DUPLICATE METHOD:         Assert.assertEquals("URL should remain on Organization signup page", "expected_organization_signup_url", driver.getCurrentUrl());
// DUPLICATE METHOD:     }
//    @And("the user can still see the 'Continue as Organization' button")
// DUPLICATE METHOD:     public void the_user_can_still_see_the_continue_as_organization_button() {
// DUPLICATE METHOD:         "Continue as Organization button should be visible", loginScreenForRecruitersPage.isContinueAsOrganizationButtonVisible();
// DUPLICATE METHOD:     }
//    @When("the user enters the URL for the Organization signup screen directly")
// DUPLICATE METHOD:     public void the_user_enters_the_url_for_the_organization_signup_screen_directly() {
// DUPLICATE METHOD:         driver.get("expected_organization_signup_url");
// DUPLICATE METHOD:     }
//    @And("the user presses Enter to navigate")
// DUPLICATE METHOD:     public void the_user_presses_enter_to_navigate() {
// DUPLICATE METHOD:         // Logic to simulate pressing Enter
// DUPLICATE METHOD:     }
//    @Then("an error message or redirect to the Welcome page is displayed")
// DUPLICATE METHOD:     public void an_error_message_or_redirect_to_the_welcome_page_is_displayed() {
// DUPLICATE METHOD:         "Error message should be displayed", loginScreenForRecruitersPage.isErrorMessageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the user is redirected to the Welcome page")
// DUPLICATE METHOD:     public void the_user_is_redirected_to_the_welcome_page() {
// DUPLICATE METHOD:         "User should be redirected to Welcome page", loginScreenForRecruitersPage.isWelcomePageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the Welcome page elements are displayed")
// DUPLICATE METHOD:     public void the_welcome_page_elements_are_displayed() {
// DUPLICATE METHOD:         "Welcome page elements should be displayed", loginScreenForRecruitersPage.isWelcomePageElementsDisplayed();
// DUPLICATE METHOD:     }
//    @When("the user enters the URL for the Organization signup screen directly")
// DUPLICATE METHOD:     public void the_user_enters_the_url_for_the_organization_signup_screen_directly() {
// DUPLICATE METHOD:         driver.get("expected_organization_signup_url");
// DUPLICATE METHOD:     }
//    @And("the user presses Enter to navigate")
// DUPLICATE METHOD:     public void the_user_presses_enter_to_navigate() {
// DUPLICATE METHOD:         // Logic to simulate pressing Enter
// DUPLICATE METHOD:     }
//    @Then("an error message or redirect to the Welcome page is displayed")
// DUPLICATE METHOD:     public void an_error_message_or_redirect_to_the_welcome_page_is_displayed() {
// DUPLICATE METHOD:         "Error message should be displayed", loginScreenForRecruitersPage.isErrorMessageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the user is redirected to the Welcome page")
// DUPLICATE METHOD:     public void the_user_is_redirected_to_the_welcome_page() {
// DUPLICATE METHOD:         "User should be redirected to Welcome page", loginScreenForRecruitersPage.isWelcomePageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the Welcome page elements are displayed")
// DUPLICATE METHOD:     public void the_welcome_page_elements_are_displayed() {
// DUPLICATE METHOD:         "Welcome page elements should be displayed", loginScreenForRecruitersPage.isWelcomePageElementsDisplayed();
// DUPLICATE METHOD:     }
//    @Given("the application is closed to simulate a crash")
// DUPLICATE METHOD:     public void the_application_is_closed_to_simulate_a_crash() {
// DUPLICATE METHOD:         // Logic to simulate application crash
// DUPLICATE METHOD:     }
//    @When("I open the application again")
// DUPLICATE METHOD:     public void i_open_the_application_again() {
// DUPLICATE METHOD:         driver = DriverFactory.getDriver();
// DUPLICATE METHOD:     }
//    @And("I navigate to the Welcome page")
// DUPLICATE METHOD:     public void i_navigate_to_the_welcome_page() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.navigateToWelcomePage();
// DUPLICATE METHOD:     }
//    @And("I locate the 'Get Started' button")
// DUPLICATE METHOD:     public void i_locate_the_get_started_button() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.findGetStartedButton();
// DUPLICATE METHOD:     }
//    @And("I click the 'Get Started' button")
// DUPLICATE METHOD:     public void i_click_the_get_started_button() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.clickGetStartedButton();
// DUPLICATE METHOD:     }
//    @Then("the application should reopen successfully")
// DUPLICATE METHOD:     public void the_application_should_reopen_successfully() {
// DUPLICATE METHOD:         "Application should reopen successfully", loginScreenForRecruitersPage.isApplicationLoaded();
// DUPLICATE METHOD:     }
//    @And("the Welcome page should be displayed")
// DUPLICATE METHOD:     public void the_welcome_page_should_be_displayed() {
// DUPLICATE METHOD:         "Welcome page should be displayed", loginScreenForRecruitersPage.isWelcomePageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the 'Get Started' button should be visible")
// DUPLICATE METHOD:     public void the_get_started_button_should_be_visible() {
// DUPLICATE METHOD:         "Get Started button should be visible", loginScreenForRecruitersPage.isGetStartedButtonVisible();
// DUPLICATE METHOD:     }
//    @And("the user should be able to click the button without issues")
// DUPLICATE METHOD:     public void the_user_should_be_able_to_click_the_button_without_issues() {
// DUPLICATE METHOD:         "User should be able to clickElement the button", loginScreenForRecruitersPage.isGetStartedButtonClickable();
// DUPLICATE METHOD:     }
//    @When("I simulate slow network conditions using browser developer tools")
// DUPLICATE METHOD:     public void i_simulate_slow_network_conditions_using_browser_developer_tools() {
// DUPLICATE METHOD:         // Logic to simulate slow network conditions
// DUPLICATE METHOD:     }
//    @And("I locate the 'Continue as Organization' button")
// DUPLICATE METHOD:     public void i_locate_the_continue_as_organization_button() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.findContinueAsOrganizationButton();
// DUPLICATE METHOD:     }
//    @And("I click on the 'Continue as Organization' button")
// DUPLICATE METHOD:     public void i_click_on_the_continue_as_organization_button() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.clickContinueAsOrganizationButton();
// DUPLICATE METHOD:     }
//    @Then("the user should be redirected to the Login page after a delay")
// DUPLICATE METHOD:     public void the_user_should_be_redirected_to_the_login_page_after_a_delay() {
// DUPLICATE METHOD:         Assert.assertEquals("User should be redirected to Login page", "expected_login_page_url", driver.getCurrentUrl());
// DUPLICATE METHOD:     }
//    @And("the URL should change to the Login page")
// DUPLICATE METHOD:     public void the_url_should_change_to_the_login_page() {
// DUPLICATE METHOD:         Assert.assertEquals("URL should be Login page", "expected_login_page_url", driver.getCurrentUrl());
// DUPLICATE METHOD:     }
//    @And("the Login page elements should be displayed after loading")
// DUPLICATE METHOD:     public void the_login_page_elements_should_be_displayed_after_loading() {
// DUPLICATE METHOD:         "Login page elements should be displayed", loginScreenForRecruitersPage.isLoginPageElementsDisplayed();
// DUPLICATE METHOD:     }
//    @And("the page title should indicate the Login page")
// DUPLICATE METHOD:     public void the_page_title_should_indicate_the_login_page() {
// DUPLICATE METHOD:         Assert.assertEquals("Page title should be Login", "Login", driver.getTitle());
// DUPLICATE METHOD:     }
//    @When("the user clicks on the 'Continue as Organization' button")
// DUPLICATE METHOD:     public void the_user_clicks_on_the_continue_as_organization_button() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.clickContinueAsOrganizationButton();
// DUPLICATE METHOD:     }
//    @Then("the application attempts to load the Login page")
// DUPLICATE METHOD:     public void the_application_attempts_to_load_the_login_page() {
// DUPLICATE METHOD:         // Logic to check if the application attempts to load the page
// DUPLICATE METHOD:     }
//    @And("an error message indicating no internet connection is displayed")
// DUPLICATE METHOD:     public void an_error_message_indicating_no_internet_connection_is_displayed() {
// DUPLICATE METHOD:         "No internet connection error should be displayed", loginScreenForRecruitersPage.isNoInternetConnectionErrorDisplayed();
// DUPLICATE METHOD:     }
//    @And("the user remains on the Organization signup screen")
// DUPLICATE METHOD:     public void the_user_remains_on_the_organization_signup_screen() {
// DUPLICATE METHOD:         "User should remain on Organization signup screen", loginScreenForRecruitersPage.isOrganizationSignupScreenDisplayed();
// DUPLICATE METHOD:     }
//    @And("no navigation occurs")
// DUPLICATE METHOD:     public void no_navigation_occurs() {
// DUPLICATE METHOD:         Assert.assertEquals("URL should remain on Organization signup page", "expected_organization_signup_url", driver.getCurrentUrl());
// DUPLICATE METHOD:     }
//    @And("the user can still see the 'Continue as Organization' button")
// DUPLICATE METHOD:     public void the_user_can_still_see_the_continue_as_organization_button() {
// DUPLICATE METHOD:         "Continue as Organization button should be visible", loginScreenForRecruitersPage.isContinueAsOrganizationButtonVisible();
// DUPLICATE METHOD:     }
//    @When("the user enters the URL for the Organization signup screen directly")
// DUPLICATE METHOD:     public void the_user_enters_the_url_for_the_organization_signup_screen_directly() {
// DUPLICATE METHOD:         driver.get("expected_organization_signup_url");
// DUPLICATE METHOD:     }
//    @And("the user presses Enter to navigate")
// DUPLICATE METHOD:     public void the_user_presses_enter_to_navigate() {
// DUPLICATE METHOD:         // Logic to simulate pressing Enter
// DUPLICATE METHOD:     }
//    @Then("an error message or redirect to the Welcome page is displayed")
// DUPLICATE METHOD:     public void an_error_message_or_redirect_to_the_welcome_page_is_displayed() {
// DUPLICATE METHOD:         "Error message should be displayed", loginScreenForRecruitersPage.isErrorMessageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the user is redirected to the Welcome page")
// DUPLICATE METHOD:     public void the_user_is_redirected_to_the_welcome_page() {
// DUPLICATE METHOD:         "User should be redirected to Welcome page", loginScreenForRecruitersPage.isWelcomePageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the Welcome page elements are displayed")
// DUPLICATE METHOD:     public void the_welcome_page_elements_are_displayed() {
// DUPLICATE METHOD:         "Welcome page elements should be displayed", loginScreenForRecruitersPage.isWelcomePageElementsDisplayed();
// DUPLICATE METHOD:     }
//    @When("the user enters the URL for the Organization signup screen directly")
// DUPLICATE METHOD:     public void the_user_enters_the_url_for_the_organization_signup_screen_directly() {
// DUPLICATE METHOD:         driver.get("expected_organization_signup_url");
// DUPLICATE METHOD:     }
//    @And("the user presses Enter to navigate")
// DUPLICATE METHOD:     public void the_user_presses_enter_to_navigate() {
// DUPLICATE METHOD:         // Logic to simulate pressing Enter
// DUPLICATE METHOD:     }
//    @Then("an error message or redirect to the Welcome page is displayed")
// DUPLICATE METHOD:     public void an_error_message_or_redirect_to_the_welcome_page_is_displayed() {
// DUPLICATE METHOD:         "Error message should be displayed", loginScreenForRecruitersPage.isErrorMessageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the user is redirected to the Welcome page")
// DUPLICATE METHOD:     public void the_user_is_redirected_to_the_welcome_page() {
// DUPLICATE METHOD:         "User should be redirected to Welcome page", loginScreenForRecruitersPage.isWelcomePageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the Welcome page elements are displayed")
// DUPLICATE METHOD:     public void the_welcome_page_elements_are_displayed() {
// DUPLICATE METHOD:         "Welcome page elements should be displayed", loginScreenForRecruitersPage.isWelcomePageElementsDisplayed();
// DUPLICATE METHOD:     }
//    @Given("the application is closed to simulate a crash")
// DUPLICATE METHOD:     public void the_application_is_closed_to_simulate_a_crash() {
// DUPLICATE METHOD:         // Logic to simulate application crash
// DUPLICATE METHOD:     }
//    @When("I open the application again")
// DUPLICATE METHOD:     public void i_open_the_application_again() {
// DUPLICATE METHOD:         driver = DriverFactory.getDriver();
// DUPLICATE METHOD:     }
//    @And("I navigate to the Welcome page")
// DUPLICATE METHOD:     public void i_navigate_to_the_welcome_page() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.navigateToWelcomePage();
// DUPLICATE METHOD:     }
//    @And("I locate the 'Get Started' button")
// DUPLICATE METHOD:     public void i_locate_the_get_started_button() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.findGetStartedButton();
// DUPLICATE METHOD:     }
//    @And("I click the 'Get Started' button")
// DUPLICATE METHOD:     public void i_click_the_get_started_button() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.clickGetStartedButton();
// DUPLICATE METHOD:     }
//    @Then("the application should reopen successfully")
// DUPLICATE METHOD:     public void the_application_should_reopen_successfully() {
// DUPLICATE METHOD:         "Application should reopen successfully", loginScreenForRecruitersPage.isApplicationLoaded();
// DUPLICATE METHOD:     }
//    @And("the Welcome page should be displayed")
// DUPLICATE METHOD:     public void the_welcome_page_should_be_displayed() {
// DUPLICATE METHOD:         "Welcome page should be displayed", loginScreenForRecruitersPage.isWelcomePageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the 'Get Started' button should be visible")
// DUPLICATE METHOD:     public void the_get_started_button_should_be_visible() {
// DUPLICATE METHOD:         "Get Started button should be visible", loginScreenForRecruitersPage.isGetStartedButtonVisible();
// DUPLICATE METHOD:     }
//    @And("the user should be able to click the button without issues")
// DUPLICATE METHOD:     public void the_user_should_be_able_to_click_the_button_without_issues() {
// DUPLICATE METHOD:         "User should be able to clickElement the button", loginScreenForRecruitersPage.isGetStartedButtonClickable();
// DUPLICATE METHOD:     }
//    @When("I simulate slow network conditions using browser developer tools")
// DUPLICATE METHOD:     public void i_simulate_slow_network_conditions_using_browser_developer_tools() {
// DUPLICATE METHOD:         // Logic to simulate slow network conditions
// DUPLICATE METHOD:     }
//    @And("I locate the 'Continue as Organization' button")
// DUPLICATE METHOD:     public void i_locate_the_continue_as_organization_button() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.findContinueAsOrganizationButton();
// DUPLICATE METHOD:     }
//    @And("I click on the 'Continue as Organization' button")
// DUPLICATE METHOD:     public void i_click_on_the_continue_as_organization_button() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.clickContinueAsOrganizationButton();
// DUPLICATE METHOD:     }
//    @Then("the user should be redirected to the Login page after a delay")
// DUPLICATE METHOD:     public void the_user_should_be_redirected_to_the_login_page_after_a_delay() {
// DUPLICATE METHOD:         Assert.assertEquals("User should be redirected to Login page", "expected_login_page_url", driver.getCurrentUrl());
// DUPLICATE METHOD:     }
//    @And("the URL should change to the Login page")
// DUPLICATE METHOD:     public void the_url_should_change_to_the_login_page() {
// DUPLICATE METHOD:         Assert.assertEquals("URL should be Login page", "expected_login_page_url", driver.getCurrentUrl());
// DUPLICATE METHOD:     }
//    @And("the Login page elements should be displayed after loading")
// DUPLICATE METHOD:     public void the_login_page_elements_should_be_displayed_after_loading() {
// DUPLICATE METHOD:         "Login page elements should be displayed", loginScreenForRecruitersPage.isLoginPageElementsDisplayed();
// DUPLICATE METHOD:     }
//    @And("the page title should indicate the Login page")
// DUPLICATE METHOD:     public void the_page_title_should_indicate_the_login_page() {
// DUPLICATE METHOD:         Assert.assertEquals("Page title should be Login", "Login", driver.getTitle());
// DUPLICATE METHOD:     }
//    @When("the user clicks on the 'Continue as Organization' button")
// DUPLICATE METHOD:     public void the_user_clicks_on_the_continue_as_organization_button() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.clickContinueAsOrganizationButton();
// DUPLICATE METHOD:     }
//    @Then("the application attempts to load the Login page")
// DUPLICATE METHOD:     public void the_application_attempts_to_load_the_login_page() {
// DUPLICATE METHOD:         // Logic to check if the application attempts to load the page
// DUPLICATE METHOD:     }
//    @And("an error message indicating no internet connection is displayed")
// DUPLICATE METHOD:     public void an_error_message_indicating_no_internet_connection_is_displayed() {
// DUPLICATE METHOD:         "No internet connection error should be displayed", loginScreenForRecruitersPage.isNoInternetConnectionErrorDisplayed();
// DUPLICATE METHOD:     }
//    @And("the user remains on the Organization signup screen")
// DUPLICATE METHOD:     public void the_user_remains_on_the_organization_signup_screen() {
// DUPLICATE METHOD:         "User should remain on Organization signup screen", loginScreenForRecruitersPage.isOrganizationSignupScreenDisplayed();
// DUPLICATE METHOD:     }
//    @And("no navigation occurs")
// DUPLICATE METHOD:     public void no_navigation_occurs() {
// DUPLICATE METHOD:         Assert.assertEquals("URL should remain on Organization signup page", "expected_organization_signup_url", driver.getCurrentUrl());
// DUPLICATE METHOD:     }
//    @And("the user can still see the 'Continue as Organization' button")
// DUPLICATE METHOD:     public void the_user_can_still_see_the_continue_as_organization_button() {
// DUPLICATE METHOD:         "Continue as Organization button should be visible", loginScreenForRecruitersPage.isContinueAsOrganizationButtonVisible();
// DUPLICATE METHOD:     }
//    @When("the user enters the URL for the Organization signup screen directly")
// DUPLICATE METHOD:     public void the_user_enters_the_url_for_the_organization_signup_screen_directly() {
// DUPLICATE METHOD:         driver.get("expected_organization_signup_url");
// DUPLICATE METHOD:     }
//    @And("the user presses Enter to navigate")
// DUPLICATE METHOD:     public void the_user_presses_enter_to_navigate() {
// DUPLICATE METHOD:         // Logic to simulate pressing Enter
// DUPLICATE METHOD:     }
//    @Then("an error message or redirect to the Welcome page is displayed")
// DUPLICATE METHOD:     public void an_error_message_or_redirect_to_the_welcome_page_is_displayed() {
// DUPLICATE METHOD:         "Error message should be displayed", loginScreenForRecruitersPage.isErrorMessageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the user is redirected to the Welcome page")
// DUPLICATE METHOD:     public void the_user_is_redirected_to_the_welcome_page() {
// DUPLICATE METHOD:         "User should be redirected to Welcome page", loginScreenForRecruitersPage.isWelcomePageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the Welcome page elements are displayed")
// DUPLICATE METHOD:     public void the_welcome_page_elements_are_displayed() {
// DUPLICATE METHOD:         "Welcome page elements should be displayed", loginScreenForRecruitersPage.isWelcomePageElementsDisplayed();
// DUPLICATE METHOD:     }
//    @When("the user enters the URL for the Organization signup screen directly")
// DUPLICATE METHOD:     public void the_user_enters_the_url_for_the_organization_signup_screen_directly() {
// DUPLICATE METHOD:         driver.get("expected_organization_signup_url");
// DUPLICATE METHOD:     }
//    @And("the user presses Enter to navigate")
// DUPLICATE METHOD:     public void the_user_presses_enter_to_navigate() {
// DUPLICATE METHOD:         // Logic to simulate pressing Enter
// DUPLICATE METHOD:     }
//    @Then("an error message or redirect to the Welcome page is displayed")
// DUPLICATE METHOD:     public void an_error_message_or_redirect_to_the_welcome_page_is_displayed() {
// DUPLICATE METHOD:         "Error message should be displayed", loginScreenForRecruitersPage.isErrorMessageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the user is redirected to the Welcome page")
// DUPLICATE METHOD:     public void the_user_is_redirected_to_the_welcome_page() {
// DUPLICATE METHOD:         "User should be redirected to Welcome page", loginScreenForRecruitersPage.isWelcomePageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the Welcome page elements are displayed")
// DUPLICATE METHOD:     public void the_welcome_page_elements_are_displayed() {
// DUPLICATE METHOD:         "Welcome page elements should be displayed", loginScreenForRecruitersPage.isWelcomePageElementsDisplayed();
// DUPLICATE METHOD:     }
//    @Given("the application is closed to simulate a crash")
// DUPLICATE METHOD:     public void the_application_is_closed_to_simulate_a_crash() {
// DUPLICATE METHOD:         // Logic to simulate application crash
// DUPLICATE METHOD:     }
//    @When("I open the application again")
// DUPLICATE METHOD:     public void i_open_the_application_again() {
// DUPLICATE METHOD:         driver = DriverFactory.getDriver();
// DUPLICATE METHOD:     }
//    @And("I navigate to the Welcome page")
// DUPLICATE METHOD:     public void i_navigate_to_the_welcome_page() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.navigateToWelcomePage();
// DUPLICATE METHOD:     }
//    @And("I locate the 'Get Started' button")
// DUPLICATE METHOD:     public void i_locate_the_get_started_button() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.findGetStartedButton();
// DUPLICATE METHOD:     }
//    @And("I click the 'Get Started' button")
// DUPLICATE METHOD:     public void i_click_the_get_started_button() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.clickGetStartedButton();
// DUPLICATE METHOD:     }
//    @Then("the application should reopen successfully")
// DUPLICATE METHOD:     public void the_application_should_reopen_successfully() {
// DUPLICATE METHOD:         "Application should reopen successfully", loginScreenForRecruitersPage.isApplicationLoaded();
// DUPLICATE METHOD:     }
//    @And("the Welcome page should be displayed")
// DUPLICATE METHOD:     public void the_welcome_page_should_be_displayed() {
// DUPLICATE METHOD:         "Welcome page should be displayed", loginScreenForRecruitersPage.isWelcomePageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the 'Get Started' button should be visible")
// DUPLICATE METHOD:     public void the_get_started_button_should_be_visible() {
// DUPLICATE METHOD:         "Get Started button should be visible", loginScreenForRecruitersPage.isGetStartedButtonVisible();
// DUPLICATE METHOD:     }
//    @And("the user should be able to click the button without issues")
// DUPLICATE METHOD:     public void the_user_should_be_able_to_click_the_button_without_issues() {
// DUPLICATE METHOD:         "User should be able to clickElement the button", loginScreenForRecruitersPage.isGetStartedButtonClickable();
// DUPLICATE METHOD:     }
//    @When("I simulate slow network conditions using browser developer tools")
// DUPLICATE METHOD:     public void i_simulate_slow_network_conditions_using_browser_developer_tools() {
// DUPLICATE METHOD:         // Logic to simulate slow network conditions
// DUPLICATE METHOD:     }
//    @And("I locate the 'Continue as Organization' button")
// DUPLICATE METHOD:     public void i_locate_the_continue_as_organization_button() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.findContinueAsOrganizationButton();
// DUPLICATE METHOD:     }
//    @And("I click on the 'Continue as Organization' button")
// DUPLICATE METHOD:     public void i_click_on_the_continue_as_organization_button() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.clickContinueAsOrganizationButton();
// DUPLICATE METHOD:     }
//    @Then("the user should be redirected to the Login page after a delay")
// DUPLICATE METHOD:     public void the_user_should_be_redirected_to_the_login_page_after_a_delay() {
// DUPLICATE METHOD:         Assert.assertEquals("User should be redirected to Login page", "expected_login_page_url", driver.getCurrentUrl());
// DUPLICATE METHOD:     }
//    @And("the URL should change to the Login page")
// DUPLICATE METHOD:     public void the_url_should_change_to_the_login_page() {
// DUPLICATE METHOD:         Assert.assertEquals("URL should be Login page", "expected_login_page_url", driver.getCurrentUrl());
// DUPLICATE METHOD:     }
//    @And("the Login page elements should be displayed after loading")
// DUPLICATE METHOD:     public void the_login_page_elements_should_be_displayed_after_loading() {
// DUPLICATE METHOD:         "Login page elements should be displayed", loginScreenForRecruitersPage.isLoginPageElementsDisplayed();
// DUPLICATE METHOD:     }
//    @And("the page title should indicate the Login page")
// DUPLICATE METHOD:     public void the_page_title_should_indicate_the_login_page() {
// DUPLICATE METHOD:         Assert.assertEquals("Page title should be Login", "Login", driver.getTitle());
// DUPLICATE METHOD:     }
//    @When("the user clicks on the 'Continue as Organization' button")
// DUPLICATE METHOD:     public void the_user_clicks_on_the_continue_as_organization_button() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.clickContinueAsOrganizationButton();
// DUPLICATE METHOD:     }
//    @Then("the application attempts to load the Login page")
// DUPLICATE METHOD:     public void the_application_attempts_to_load_the_login_page() {
// DUPLICATE METHOD:         // Logic to check if the application attempts to load the page
// DUPLICATE METHOD:     }
//    @And("an error message indicating no internet connection is displayed")
// DUPLICATE METHOD:     public void an_error_message_indicating_no_internet_connection_is_displayed() {
// DUPLICATE METHOD:         "No internet connection error should be displayed", loginScreenForRecruitersPage.isNoInternetConnectionErrorDisplayed();
// DUPLICATE METHOD:     }
//    @And("the user remains on the Organization signup screen")
// DUPLICATE METHOD:     public void the_user_remains_on_the_organization_signup_screen() {
// DUPLICATE METHOD:         "User should remain on Organization signup screen", loginScreenForRecruitersPage.isOrganizationSignupScreenDisplayed();
// DUPLICATE METHOD:     }
//    @And("no navigation occurs")
// DUPLICATE METHOD:     public void no_navigation_occurs() {
// DUPLICATE METHOD:         Assert.assertEquals("URL should remain on Organization signup page", "expected_organization_signup_url", driver.getCurrentUrl());
// DUPLICATE METHOD:     }
//    @And("the user can still see the 'Continue as Organization' button")
// DUPLICATE METHOD:     public void the_user_can_still_see_the_continue_as_organization_button() {
// DUPLICATE METHOD:         "Continue as Organization button should be visible", loginScreenForRecruitersPage.isContinueAsOrganizationButtonVisible();
// DUPLICATE METHOD:     }
//    @When("the user enters the URL for the Organization signup screen directly")
// DUPLICATE METHOD:     public void the_user_enters_the_url_for_the_organization_signup_screen_directly() {
// DUPLICATE METHOD:         driver.get("expected_organization_signup_url");
// DUPLICATE METHOD:     }
//    @And("the user presses Enter to navigate")
// DUPLICATE METHOD:     public void the_user_presses_enter_to_navigate() {
// DUPLICATE METHOD:         // Logic to simulate pressing Enter
// DUPLICATE METHOD:     }
//    @Then("an error message or redirect to the Welcome page is displayed")
// DUPLICATE METHOD:     public void an_error_message_or_redirect_to_the_welcome_page_is_displayed() {
// DUPLICATE METHOD:         "Error message should be displayed", loginScreenForRecruitersPage.isErrorMessageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the user is redirected to the Welcome page")
// DUPLICATE METHOD:     public void the_user_is_redirected_to_the_welcome_page() {
// DUPLICATE METHOD:         "User should be redirected to Welcome page", loginScreenForRecruitersPage.isWelcomePageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the Welcome page elements are displayed")
// DUPLICATE METHOD:     public void the_welcome_page_elements_are_displayed() {
// DUPLICATE METHOD:         "Welcome page elements should be displayed", loginScreenForRecruitersPage.isWelcomePageElementsDisplayed();
// DUPLICATE METHOD:     }
//    @When("the user enters the URL for the Organization signup screen directly")
// DUPLICATE METHOD:     public void the_user_enters_the_url_for_the_organization_signup_screen_directly() {
// DUPLICATE METHOD:         driver.get("expected_organization_signup_url");
// DUPLICATE METHOD:     }
//    @And("the user presses Enter to navigate")
// DUPLICATE METHOD:     public void the_user_presses_enter_to_navigate() {
// DUPLICATE METHOD:         // Logic to simulate pressing Enter
// DUPLICATE METHOD:     }
//    @Then("an error message or redirect to the Welcome page is displayed")
// DUPLICATE METHOD:     public void an_error_message_or_redirect_to_the_welcome_page_is_displayed() {
// DUPLICATE METHOD:         "Error message should be displayed", loginScreenForRecruitersPage.isErrorMessageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the user is redirected to the Welcome page")
// DUPLICATE METHOD:     public void the_user_is_redirected_to_the_welcome_page() {
// DUPLICATE METHOD:         "User should be redirected to Welcome page", loginScreenForRecruitersPage.isWelcomePageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the Welcome page elements are displayed")
// DUPLICATE METHOD:     public void the_welcome_page_elements_are_displayed() {
// DUPLICATE METHOD:         "Welcome page elements should be displayed", loginScreenForRecruitersPage.isWelcomePageElementsDisplayed();
// DUPLICATE METHOD:     }
//    @Given("the application is closed to simulate a crash")
// DUPLICATE METHOD:     public void the_application_is_closed_to_simulate_a_crash() {
// DUPLICATE METHOD:         // Logic to simulate application crash
// DUPLICATE METHOD:     }
//    @When("I open the application again")
// DUPLICATE METHOD:     public void i_open_the_application_again() {
// DUPLICATE METHOD:         driver = DriverFactory.getDriver();
// DUPLICATE METHOD:     }
//    @And("I navigate to the Welcome page")
// DUPLICATE METHOD:     public void i_navigate_to_the_welcome_page() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.navigateToWelcomePage();
// DUPLICATE METHOD:     }
//    @And("I locate the 'Get Started' button")
// DUPLICATE METHOD:     public void i_locate_the_get_started_button() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.findGetStartedButton();
// DUPLICATE METHOD:     }
//    @And("I click the 'Get Started' button")
// DUPLICATE METHOD:     public void i_click_the_get_started_button() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.clickGetStartedButton();
// DUPLICATE METHOD:     }
//    @Then("the application should reopen successfully")
// DUPLICATE METHOD:     public void the_application_should_reopen_successfully() {
// DUPLICATE METHOD:         "Application should reopen successfully", loginScreenForRecruitersPage.isApplicationLoaded();
// DUPLICATE METHOD:     }
//    @And("the Welcome page should be displayed")
// DUPLICATE METHOD:     public void the_welcome_page_should_be_displayed() {
// DUPLICATE METHOD:         "Welcome page should be displayed", loginScreenForRecruitersPage.isWelcomePageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the 'Get Started' button should be visible")
// DUPLICATE METHOD:     public void the_get_started_button_should_be_visible() {
// DUPLICATE METHOD:         "Get Started button should be visible", loginScreenForRecruitersPage.isGetStartedButtonVisible();
// DUPLICATE METHOD:     }
//    @And("the user should be able to click the button without issues")
// DUPLICATE METHOD:     public void the_user_should_be_able_to_click_the_button_without_issues() {
// DUPLICATE METHOD:         "User should be able to clickElement the button", loginScreenForRecruitersPage.isGetStartedButtonClickable();
// DUPLICATE METHOD:     }
//    @When("I simulate slow network conditions using browser developer tools")
// DUPLICATE METHOD:     public void i_simulate_slow_network_conditions_using_browser_developer_tools() {
// DUPLICATE METHOD:         // Logic to simulate slow network conditions
// DUPLICATE METHOD:     }
//    @And("I locate the 'Continue as Organization' button")
// DUPLICATE METHOD:     public void i_locate_the_continue_as_organization_button() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.findContinueAsOrganizationButton();
// DUPLICATE METHOD:     }
//    @And("I click on the 'Continue as Organization' button")
// DUPLICATE METHOD:     public void i_click_on_the_continue_as_organization_button() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.clickContinueAsOrganizationButton();
// DUPLICATE METHOD:     }
//    @Then("the user should be redirected to the Login page after a delay")
// DUPLICATE METHOD:     public void the_user_should_be_redirected_to_the_login_page_after_a_delay() {
// DUPLICATE METHOD:         Assert.assertEquals("User should be redirected to Login page", "expected_login_page_url", driver.getCurrentUrl());
// DUPLICATE METHOD:     }
//    @And("the URL should change to the Login page")
// DUPLICATE METHOD:     public void the_url_should_change_to_the_login_page() {
// DUPLICATE METHOD:         Assert.assertEquals("URL should be Login page", "expected_login_page_url", driver.getCurrentUrl());
// DUPLICATE METHOD:     }
//    @And("the Login page elements should be displayed after loading")
// DUPLICATE METHOD:     public void the_login_page_elements_should_be_displayed_after_loading() {
// DUPLICATE METHOD:         "Login page elements should be displayed", loginScreenForRecruitersPage.isLoginPageElementsDisplayed();
// DUPLICATE METHOD:     }
//    @And("the page title should indicate the Login page")
// DUPLICATE METHOD:     public void the_page_title_should_indicate_the_login_page() {
// DUPLICATE METHOD:         Assert.assertEquals("Page title should be Login", "Login", driver.getTitle());
// DUPLICATE METHOD:     }
//    @When("the user clicks on the 'Continue as Organization' button")
// DUPLICATE METHOD:     public void the_user_clicks_on_the_continue_as_organization_button() {
// DUPLICATE METHOD:         loginScreenForRecruitersPage.clickContinueAsOrganizationButton();
// DUPLICATE METHOD:     }
//    @Then("the application attempts to load the Login page")
// DUPLICATE METHOD:     public void the_application_attempts_to_load_the_login_page() {
// DUPLICATE METHOD:         // Logic to check if the application attempts to load the page
// DUPLICATE METHOD:     }
//    @And("an error message indicating no internet connection is displayed")
// DUPLICATE METHOD:     public void an_error_message_indicating_no_internet_connection_is_displayed() {
// DUPLICATE METHOD:         "No internet connection error should be displayed", loginScreenForRecruitersPage.isNoInternetConnectionErrorDisplayed();
// DUPLICATE METHOD:     }
//    @And("the user remains on the Organization signup screen")
// DUPLICATE METHOD:     public void the_user_remains_on_the_organization_signup_screen() {
// DUPLICATE METHOD:         "User should remain on Organization signup screen", loginScreenForRecruitersPage.isOrganizationSignupScreenDisplayed();
// DUPLICATE METHOD:     }
//    @And("no navigation occurs")
// DUPLICATE METHOD:     public void no_navigation_occurs() {
// DUPLICATE METHOD:         Assert.assertEquals("URL should remain on Organization signup page", "expected_organization_signup_url", driver.getCurrentUrl());
// DUPLICATE METHOD:     }
//    @And("the user can still see the 'Continue as Organization' button")
// DUPLICATE METHOD:     public void the_user_can_still_see_the_continue_as_organization_button() {
// DUPLICATE METHOD:         "Continue as Organization button should be visible", loginScreenForRecruitersPage.isContinueAsOrganizationButtonVisible();
// DUPLICATE METHOD:     }
//    @When("the user enters the URL for the Organization signup screen directly")
// DUPLICATE METHOD:     public void the_user_enters_the_url_for_the_organization_signup_screen_directly() {
// DUPLICATE METHOD:         driver.get("expected_organization_signup_url");
// DUPLICATE METHOD:     }
//    @And("the user presses Enter to navigate")
// DUPLICATE METHOD:     public void the_user_presses_enter_to_navigate() {
// DUPLICATE METHOD:         // Logic to simulate pressing Enter
// DUPLICATE METHOD:     }
//    @Then("an error message or redirect to the Welcome page is displayed")
// DUPLICATE METHOD:     public void an_error_message_or_redirect_to_the_welcome_page_is_displayed() {
// DUPLICATE METHOD:         "Error message should be displayed", loginScreenForRecruitersPage.isErrorMessageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the user is redirected to the Welcome page")
// DUPLICATE METHOD:     public void the_user_is_redirected_to_the_welcome_page() {
// DUPLICATE METHOD:         "User should be redirected to Welcome page", loginScreenForRecruitersPage.isWelcomePageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the Welcome page elements are displayed")
// DUPLICATE METHOD:     public void the_welcome_page_elements_are_displayed() {
// DUPLICATE METHOD:         "Welcome page elements should be displayed", loginScreenForRecruitersPage.isWelcomePageElementsDisplayed();
// DUPLICATE METHOD:     }
//    @When("the user enters the URL for the Organization signup screen directly")
// DUPLICATE METHOD:     public void the_user_enters_the_url_for_the_organization_signup_screen_directly() {
// DUPLICATE METHOD:         driver.get("expected_organization_signup_url");
// DUPLICATE METHOD:     }
//    @And("the user presses Enter to navigate")
// DUPLICATE METHOD:     public void the_user_presses_enter_to_navigate() {
// DUPLICATE METHOD:         // Logic to simulate pressing Enter
// DUPLICATE METHOD:     }
//    @Then("an error message or redirect to the Welcome page is displayed")
// DUPLICATE METHOD:     public void an_error_message_or_redirect_to_the_welcome_page_is_displayed() {
// DUPLICATE METHOD:         "Error message should be displayed", loginScreenForRecruitersPage.isErrorMessageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the user is redirected to the Welcome page")
// DUPLICATE METHOD:     public void the_user_is_redirected_to_the_welcome_page() {
// DUPLICATE METHOD:         "User should be redirected to Welcome page", loginScreenForRecruitersPage.isWelcomePageDisplayed();
// DUPLICATE METHOD:     }
//    @And("the Welcome page elements are displayed")
// DUPLICATE METHOD:     public void the_welcome_page_elements_are_displayed() {
// DUPLICATE METHOD:         "Welcome page elements should be displayed", loginScreenForRecruitersPage.isWelcomePageElementsDisplayed();
// DUPLICATE METHOD:     }
//    @Given("the application is closed to simulate a crash")
// DUPLICATE METHOD:     public void the_application_is_closed_to_simulate_a_crash() {
// DUPLICATE METHOD: }

@Given("the user clicks on the send reset link button")
public void the_user_clicks_on_the_send_reset_link_button() {
loginScreenForRecruitersPage.clickSendResetLinkButton();
}
@Then("the login button is clickable but does not proceed")
public void the_login_button_is_clickable_but_does_not_proceed() {
loginScreenForRecruitersPage.isLoginButtonClickable();
loginScreenForRecruitersPage.isLoginButtonProceeding();
}
@Then("the login screen is displayed correctly")
public void the_login_screen_is_displayed_correctly() {
loginScreenForRecruitersPage.isLoginScreenDisplayed();
}
@Then("the login button is clickable responds to the clickElement")
public void the_login_button_is_clickable_responds_to_the_click() {
loginScreenForRecruitersPage.isLoginButtonClickable();
loginScreenForRecruitersPage.clickLoginButton();
}
@When("the user pastes the email address into the email id field")
public void the_user_pastes_the_email_address_into_the_email_id_field() {
loginScreenForRecruitersPage.pasteEmailAddress();
}
@Then("the system displays an error message indicating that the email format is invalid")
public void the_system_displays_an_error_message_indicating_that_the_email_format_is_invalid() {
loginScreenForRecruitersPage.isEmailFormatInvalidErrorDisplayed();
}
@Then("the welcome message is displayed on the dashboard")
public void the_welcome_message_is_displayed_on_the_dashboard() {
loginScreenForRecruitersPage.isWelcomeMessageDisplayed();
}
@When("I enter an invalid password {string} in the password field")
public void i_enter_an_invalid_password_in_the_password_field(String invalidPassword) {
loginScreenForRecruitersPage.enterPassword(invalidPassword);
}
@Then("the email id field retains the entered email address")
public void the_email_id_field_retains_the_entered_email_address() {
Assert.assertEquals(loginScreenForRecruitersPage.getEmailIdFieldValue(), loginScreenForRecruitersPage.getEnteredEmailAddress());
}
@When("the recruiter enters {string} in the password field")
public void the_recruiter_enters_in_the_password_field(String password) {
loginScreenForRecruitersPage.enterPassword(password);
}
@When("the user enters a valid password with mixed case {string}")
public void the_user_enters_a_valid_password_with_mixed_case(String validPassword) {
loginScreenForRecruitersPage.enterPassword(validPassword);
}
@Then("the email field should show a validation error for being empty")
public void the_email_field_should_show_a_validation_error_for_being_empty() {
loginScreenForRecruitersPage.isEmailFieldEmptyErrorDisplayed();
}
@Then("the system displays an error message indicating incorrect credentials")
public void the_system_displays_an_error_message_indicating_incorrect_credentials() {
loginScreenForRecruitersPage.isIncorrectCredentialsErrorDisplayed();
}
@When("the user clicks on the login button")
public void the_user_clicks_on_the_login_button() {
loginScreenForRecruitersPage.clickLoginButton();
}
@When("I enter an incorrect password in the password field")
public void i_enter_an_incorrect_password_in_the_password_field() {
loginScreenForRecruitersPage.enterIncorrectPassword();
}
@Then("the current password should be hidden")
public void the_current_password_should_be_hidden() {
loginScreenForRecruitersPage.isPasswordHidden();
}
@Then("the user should not be redirected to the dashboard")
public void the_user_should_not_be_redirected_to_the_dashboard() {
loginScreenForRecruitersPage.isRedirectedToDashboard();
}
@When("the email address is accepted without errors")
public void the_email_address_is_accepted_without_errors() {
loginScreenForRecruitersPage.acceptEmailAddress();
}
@Then("the system displays an error message indicating that the password field is required")
public void the_system_displays_an_error_message_indicating_that_the_password_field_is_required() {
loginScreenForRecruitersPage.isPasswordFieldRequiredErrorDisplayed();
}
@When("I clickElement the login button")
public void i_click_the_login_button() {
loginScreenForRecruitersPage.clickLoginButton();
}
@Then("an error message should be displayed indicating the email is not registered")
public void an_error_message_should_be_displayed_indicating_the_email_is_not_registered() {
loginScreenForRecruitersPage.isEmailNotRegisteredErrorDisplayed();
}
@Then("the user should be redirected back to the login screen")
public void the_user_should_be_redirected_back_to_the_login_screen() {
loginScreenForRecruitersPage.isOnLoginScreen();
}
@When("the user clicks on the 'show/hide password' option")
public void the_user_clicks_on_the_show_hide_password_option() {
loginScreenForRecruitersPage.toggleShowHidePassword();
}
@Then("the user is redirected to the organization signup screen")
public void the_user_is_redirected_to_the_organization_signup_screen() {
loginScreenForRecruitersPage.isOnOrganizationSignupScreen();
}
@Then("the user waits for the login page to load completely")
public void the_user_waits_for_the_login_page_to_load_completely() {
loginScreenForRecruitersPage.waitForLoginPageToLoad();
}
@Then("the dashboard should load without delay")
public void the_dashboard_should_load_without_delay() {
loginScreenForRecruitersPage.isDashboardLoadedWithoutDelay();
}
@Then("the session is created for the user")
public void the_session_is_created_for_the_user() {
loginScreenForRecruitersPage.isSessionCreated();
}
@When("I enter {string} in the email id field")
public void i_enter_in_the_email_id_field(String email) {
loginScreenForRecruitersPage.enterEmail(email);
}
@Then("the system should not redirect to the dashboard")
public void the_system_should_not_redirect_to_the_dashboard() {
loginScreenForRecruitersPage.isRedirectedToDashboard();
}
@Then("the email address should be accepted without errors")
public void the_email_address_should_be_accepted_without_errors() {
loginScreenForRecruitersPage.isEmailAccepted();
}
@Then("a confirmation message should be displayed indicating the reset link has been sent")
public void a_confirmation_message_should_be_displayed_indicating_the_reset_link_has_been_sent() {
loginScreenForRecruitersPage.isResetLinkSentConfirmationDisplayed();
}
@Then("the password field should remain intact")
public void the_password_field_should_remain_intact() {
loginScreenForRecruitersPage.isPasswordFieldIntact();
}
@Then("the login button should not proceed")
public void the_login_button_should_not_proceed() {
loginScreenForRecruitersPage.isLoginButtonProceeding();
}
@Then("the system displays the login screen again")
public void the_system_displays_the_login_screen_again() {
loginScreenForRecruitersPage.isLoginScreenDisplayed();
}
@When("I enter {string} as the email address")
public void i_enter_as_the_email_address(String email) {
loginScreenForRecruitersPage.enterEmail(email);
}
@Then("the user should see an error message indicating invalid email format")
public void the_user_should_see_an_error_message_indicating_invalid_email_format() {
loginScreenForRecruitersPage.isInvalidEmailFormatErrorDisplayed();
}
@Then("the password field should be cleared after each attempt")
public void the_password_field_should_be_cleared_after_each_attempt() {
loginScreenForRecruitersPage.isPasswordFieldCleared();
}
@When("I clickElement on the 'show/hide password' option again")
public void i_click_on_the_show_hide_password_option_again() {
loginScreenForRecruitersPage.toggleShowHidePassword();
}
@Then("the user is eventually redirected to the dashboard successfully")
public void the_user_is_eventually_redirected_to_the_dashboard_successfully() {
loginScreenForRecruitersPage.isRedirectedToDashboard();
}
@Then("the system does not lock the account after three successful logins")
public void the_system_does_not_lock_the_account_after_three_successful_logins() {
loginScreenForRecruitersPage.isAccountLocked();
}
@Then("the system displays an error message indicating that the email address exceeds the maximum length")
public void the_system_displays_an_error_message_indicating_that_the_email_address_exceeds_the_maximum_length() {
loginScreenForRecruitersPage.isEmailAddressMaxLengthErrorDisplayed();
}
@When("the user enters a valid password that includes spaces {string}")
public void the_user_enters_a_valid_password_that_includes_spaces(String validPassword) {
loginScreenForRecruitersPage.enterPassword(validPassword);
}
@Then("the login button does not proceed with the login")
public void the_login_button_does_not_proceed_with_the_login() {
loginScreenForRecruitersPage.isLoginButtonProceeding();
}
@Then("the maximum length password is displayed in plain text")
public void the_maximum_length_password_is_displayed_in_plain_text() {
loginScreenForRecruitersPage.isMaxLengthPasswordDisplayedInPlainText();
}
@Then("the user remains on the organization signup screen without navigation")
public void the_user_remains_on_the_organization_signup_screen_without_navigation() {
loginScreenForRecruitersPage.isOnOrganizationSignupScreen();
}
@Then("the password field should remain unchanged")
public void the_password_field_should_remain_unchanged() {
loginScreenForRecruitersPage.isPasswordFieldUnchanged();
}
@When("the user clicks on the forgot password? link")
public void the_user_clicks_on_the_forgot_password_link() {
loginScreenForRecruitersPage.clickForgotPasswordLink();
}
@Then("the email address is rejected with an appropriate error message")
public void the_email_address_is_rejected_with_an_appropriate_error_message() {
loginScreenForRecruitersPage.isEmailRejectedErrorDisplayed();
}
@Then("the focus is on the email id field after refresh")
public void the_focus_is_on_the_email_id_field_after_refresh() {
loginScreenForRecruitersPage.isEmailIdFieldFocused();
}
@Then("no session should be created")
public void no_session_should_be_created() {
loginScreenForRecruitersPage.isSessionCreated();
}
@Then("the user should be redirected to the dashboard successfully")
public void the_user_should_be_redirected_to_the_dashboard_successfully() {
loginScreenForRecruitersPage.isRedirectedToDashboard();
}
@Then("the system should display an error message indicating incorrect password")
public void the_system_should_display_an_error_message_indicating_incorrect_password() {
loginScreenForRecruitersPage.isIncorrectPasswordErrorDisplayed();
}
@Then("the user remains on the welcome page")
public void the_user_remains_on_the_welcome_page() {
loginScreenForRecruitersPage.isOnWelcomePage();
}
@Then("the login button should be {string}")
public void the_login_button_should_be(String buttonState) {
Assert.assertEquals(buttonState, loginScreenForRecruitersPage.getLoginButtonState());
}
@When("the recruiter enters a valid password in the password field")
public void the_recruiter_enters_a_valid_password_in_the_password_field() {
loginScreenForRecruitersPage.enterValidPassword();
}
@Then("the login screen is displayed")
public void the_login_screen_is_displayed() {
loginScreenForRecruitersPage.isLoginScreenDisplayed();
}
@Then("I wait for the screen to load completely")
public void i_wait_for_the_screen_to_load_completely() {
loginScreenForRecruitersPage.waitForScreenToLoad();
}
@Then("the error message should indicate the password does not meet complexity requirements")
public void the_error_message_should_indicate_the_password_does_not_meet_complexity_requirements() {
loginScreenForRecruitersPage.isPasswordComplexityErrorDisplayed();
}
@Then("the email address field remains unchanged")
public void the_email_address_field_remains_unchanged() {
loginScreenForRecruitersPage.isEmailFieldUnchanged();
}
@Then("the system should display an error message indicating invalid email format")
public void the_system_should_display_an_error_message_indicating_invalid_email_format() {
loginScreenForRecruitersPage.isInvalidEmailFormatErrorDisplayed();
}
@Then("the user is redirected to the dashboard successfully")
public void the_user_is_redirected_to_the_dashboard_successfully() {
loginScreenForRecruitersPage.isRedirectedToDashboard();
}
@Then("the maximum length password is hidden")
public void the_maximum_length_password_is_hidden() {
loginScreenForRecruitersPage.isMaxLengthPasswordHidden();
}
@Then("the system should accept the maximum length email address without errors")
public void the_system_should_accept_the_maximum_length_email_address_without_errors() {
loginScreenForRecruitersPage.isMaxLengthEmailAccepted();
}
@Then("the dashboard should display the correct user information")
public void the_dashboard_should_display_the_correct_user_information() {
loginScreenForRecruitersPage.isUserInformationCorrect();
}
@Then("the password is populated correctly from autofill")
public void the_password_is_populated_correctly_from_autofill() {
loginScreenForRecruitersPage.isPasswordAutofilledCorrectly();
}
@Then("the email field should show a validation error for invalid format")
public void the_email_field_should_show_a_validation_error_for_invalid_format() {
loginScreenForRecruitersPage.isEmailFieldInvalidFormatErrorDisplayed();
}
@When("the user clicks on the 'show/hide password' option again")
public void the_user_clicks_on_the_show_hide_password_option_again() {
loginScreenForRecruitersPage.toggleShowHidePassword();
}
@When("the recruiter clicks on the login button")
public void the_recruiter_clicks_on_the_login_button() {
loginScreenForRecruitersPage.clickLoginButton();
}
@Then("the password field remains unchanged")
public void the_password_field_remains_unchanged() {
loginScreenForRecruitersPage.isPasswordFieldUnchanged();
}
@Then("the user logs in as a recruiter")
public void the_user_logs_in_as_a_recruiter() {
loginScreenForRecruitersPage.loginAsRecruiter();
}
@Then("the user should be redirected to the dashboard")
public void the_user_should_be_redirected_to_the_dashboard() {
loginScreenForRecruitersPage.isRedirectedToDashboard();
}
@Then("the dashboard should display the recruiter's name relevant information")
public void the_dashboard_should_display_the_recruiters_name_relevant_information() {
loginScreenForRecruitersPage.isRecruiterNameDisplayed();
}
@Then("the system accepts the email address with special characters without errors")
public void the_system_accepts_the_email_address_with_special_characters_without_errors() {
loginScreenForRecruitersPage.isSpecialCharacterEmailAccepted();
}
@When("the user enters a password {string}")
public void the_user_enters_a_password(String password) {
loginScreenForRecruitersPage.enterPassword(password);
}
@Then("the error message should be clearElement instructive")
public void the_error_message_should_be_clear_instructive() {
loginScreenForRecruitersPage.isErrorMessageClearAndInstructive();
}
@When("the user enters a valid password {string} that includes special characters")
public void the_user_enters_a_valid_password_that_includes_special_characters(String validPassword) {
loginScreenForRecruitersPage.enterPassword(validPassword);
}
@When("the user re-enters {string} in the password field")
public void the_user_re_enters_in_the_password_field(String password) {
loginScreenForRecruitersPage.reEnterPassword(password);
}
@When("the user logs out")
public void the_user_logs_out() {
loginScreenForRecruitersPage.logout();
}
@Then("the user should see an error message indicating the password does not meet complexity requirements")
public void the_user_should_see_an_error_message_indicating_the_password_does_not_meet_complexity_requirements() {
loginScreenForRecruitersPage.isPasswordComplexityErrorDisplayed();
}
@Then("the user should remain on the login screen for recruiters")
public void the_user_should_remain_on_the_login_screen_for_recruiters() {
loginScreenForRecruitersPage.isOnLoginScreen();
}
@Then("the system displays an error message indicating that the email address is already in use")
public void the_system_displays_an_error_message_indicating_that_the_email_address_is_already_in_use() {
loginScreenForRecruitersPage.isEmailAlreadyInUseErrorDisplayed();
}
@When("the user logs in as an admin")
public void the_user_logs_in_as_an_admin() {
loginScreenForRecruitersPage.loginAsAdmin();
}
@When("I clickElement the forward button to return to the login screen")
public void i_click_the_forward_button_to_return_to_the_login_screen() {
loginScreenForRecruitersPage.clickForwardButton();
}
@When("I log out from the dashboard")
public void i_log_out_from_the_dashboard() {
loginScreenForRecruitersPage.logout();
}
@Then("the user should see an error message indicating the password exceeds maximum length")
public void the_user_should_see_an_error_message_indicating_the_password_exceeds_maximum_length() {
loginScreenForRecruitersPage.isPasswordExceedsMaxLengthErrorDisplayed();
}
@Then("the second clickElement does not cause any errors")
public void the_second_click_does_not_cause_any_errors() {
loginScreenForRecruitersPage.isSecondClickErrorFree();
}
@Then("the password is accepted without errors")
public void the_password_is_accepted_without_errors() {
loginScreenForRecruitersPage.isPasswordAccepted();
}
@Then("a session should be created for the user")
public void a_session_should_be_created_for_the_user() {
loginScreenForRecruitersPage.isSessionCreated();
}
@Then("the invalid characters are hidden")
public void the_invalid_characters_are_hidden() {
loginScreenForRecruitersPage.areInvalidCharactersHidden();
}
@When("I open the login screen in {string}")
public void i_open_the_login_screen_in(String url) {
loginScreenForRecruitersPage.openLoginScreen(url);
}
@Then("the system should display an error message after the final failed attempt")
public void the_system_should_display_an_error_message_after_the_final_failed_attempt() {
loginScreenForRecruitersPage.isFinalFailedAttemptErrorDisplayed();
}
@Then("the password field should be empty")
public void the_password_field_should_be_empty() {
loginScreenForRecruitersPage.isPasswordFieldEmpty();
}
@When("the user enters a valid password {string} in the password field")
public void the_user_enters_a_valid_password_in_the_password_field(String validPassword) {
loginScreenForRecruitersPage.enterPassword(validPassword);
}
@When("I correct the password to a valid one {string}")
public void i_correct_the_password_to_a_valid_one(String validPassword) {
loginScreenForRecruitersPage.correctPassword(validPassword);
}
@Then("the user is redirected to the dashboard")
public void the_user_is_redirected_to_the_dashboard() {
loginScreenForRecruitersPage.isRedirectedToDashboard();
}
@Then("the password field should be cleared")
public void the_password_field_should_be_cleared() {
loginScreenForRecruitersPage.isPasswordFieldCleared();
}
@When("the user immediately clicks the 'get started' button again")
public void the_user_immediately_clicks_the_get_started_button_again() {
loginScreenForRecruitersPage.clickGetStartedButton();
}
@Then("the user is logged in successfully")
public void the_user_is_logged_in_successfully() {
loginScreenForRecruitersPage.isLoggedInSuccessfully();
}
@Then("the application attempts to load the organization signup screen")
public void the_application_attempts_to_load_the_organization_signup_screen() {
loginScreenForRecruitersPage.isLoadingOrganizationSignupScreen();
}
@Then("the password is displayed in plain text in {string} after the first clickElement")
public void the_password_is_displayed_in_plain_text_in_after_the_first_click(String password) {
loginScreenForRecruitersPage.isPasswordDisplayedInPlainText(password);
}
@When("I clickElement on the login button")
public void i_click_on_the_login_button() {
loginScreenForRecruitersPage.clickLoginButton();
}
@Then("the user waits for the system to process the login request")
public void the_user_waits_for_the_system_to_process_the_login_request() {
loginScreenForRecruitersPage.waitForLoginRequestToProcess();
}
@Then("the login button should be clickable")
public void the_login_button_should_be_clickable() {
loginScreenForRecruitersPage.isLoginButtonClickable();
}
@When("I correct the email id to {string}")
public void i_correct_the_email_id_to(String email) {
loginScreenForRecruitersPage.correctEmailId(email);
}
@When("the user re-enters {string} in the email id field")
public void the_user_re_enters_in_the_email_id_field(String email) {
loginScreenForRecruitersPage.reEnterEmailId(email);
}
@When("I enter a password exceeding the maximum character limit {string} in the password field")
public void i_enter_a_password_exceeding_the_maximum_character_limit_in_the_password_field(String password) {
loginScreenForRecruitersPage.enterPasswordExceedingMaxLength(password);
}
@Then("the password field remains intact")
public void the_password_field_remains_intact() {
loginScreenForRecruitersPage.isPasswordFieldIntact();
}
@Then("the email id field should retain {string} after each attempt")
public void the_email_id_field_should_retain_after_each_attempt(String email) {
Assert.assertEquals(email, loginScreenForRecruitersPage.getEmailIdFieldValue());
}
@When("the user enters a password that exceeds the maximum length")
public void the_user_enters_a_password_that_exceeds_the_maximum_length() {
loginScreenForRecruitersPage.enterPasswordExceedingMaxLength();
}
@Then("the user can still access other elements of the page")
public void the_user_can_still_access_other_elements_of_the_page() {
loginScreenForRecruitersPage.canAccessOtherElements();
}
@Then("the password field is cleared after the first attempt")
public void the_password_field_is_cleared_after_the_first_attempt() {
loginScreenForRecruitersPage.isPasswordFieldClearedAfterFirstAttempt();
}
@Then("the button text should be '{string}'")
public void the_button_text_should_be(String buttonText) {
Assert.assertEquals(buttonText, loginScreenForRecruitersPage.getButtonText());
}
@Then("the focus remains on the email id field")
public void the_focus_remains_on_the_email_id_field() {
loginScreenForRecruitersPage.isEmailIdFieldFocused();
}
@When("the user enters a password that contains only letters {string}")
public void the_user_enters_a_password_that_contains_only_letters(String password) {
loginScreenForRecruitersPage.enterPassword(password);
}
@When("the user enters {string}")
public void the_user_enters(String input) {
loginScreenForRecruitersPage.enterInput(input);
}
@Then("the email id field retains the previously entered valid email address")
public void the_email_id_field_retains_the_previously_entered_valid_email_address() {
Assert.assertEquals(loginScreenForRecruitersPage.getPreviouslyEnteredEmailAddress(), loginScreenForRecruitersPage.getEmailIdFieldValue());
}
@Then("the system does not redirect to the dashboard")
public void the_system_does_not_redirect_to_the_dashboard() {
loginScreenForRecruitersPage.isRedirectedToDashboard();
}
@Then("the recruiter should be redirected to the dashboard page")
public void the_recruiter_should_be_redirected_to_the_dashboard_page() {
loginScreenForRecruitersPage.isRedirectedToDashboard();
}
@When("the user copies a valid password")
public void the_user_copies_a_valid_password() {
loginScreenForRecruitersPage.copyValidPassword();
}
@Then("the login button should not proceed with the login")
public void the_login_button_should_not_proceed_with_the_login() {
loginScreenForRecruitersPage.isLoginButtonProceeding();
}
@When("I enter {string}")
public void i_enter(String input) {
loginScreenForRecruitersPage.enterInput(input);
}
@Then("the focus is on the email id field")
public void the_focus_is_on_the_email_id_field() {
loginScreenForRecruitersPage.isEmailIdFieldFocused();
}
@When("the user leaves the password field empty")
public void the_user_leaves_the_password_field_empty() {
loginScreenForRecruitersPage.leavePasswordFieldEmpty();
}
@When("I enter an incorrect password {string} in the password field")
public void i_enter_an_incorrect_password_in_the_password_field(String incorrectPassword) {
loginScreenForRecruitersPage.enterIncorrectPassword(incorrectPassword);
}
@When("the user selects the corresponding password from the browser's autofill suggestions")
public void the_user_selects_the_corresponding_password_from_the_browsers_autofill_suggestions() {
loginScreenForRecruitersPage.selectPasswordFromAutofill();
}
@When("I enter a password that meets the maximum length requirement in the password field")
public void i_enter_a_password_that_meets_the_maximum_length_requirement_in_the_password_field() {
loginScreenForRecruitersPage.enterPasswordMeetingMaxLength();
}
@Then("the welcome message should be displayed on the dashboard")
public void the_welcome_message_should_be_displayed_on_the_dashboard() {
loginScreenForRecruitersPage.isWelcomeMessageDisplayed();
}
@When("the user clicks the browser back button")
public void the_user_clicks_the_browser_back_button() {
loginScreenForRecruitersPage.clickBrowserBackButton();
}
@When("the user enters a valid password that includes numeric characters {string}")
public void the_user_enters_a_valid_password_that_includes_numeric_characters(String validPassword) {
loginScreenForRecruitersPage.enterPassword(validPassword);
}
@Then("the email field should be rejected with an error message indicating it cannot be empty")
public void the_email_field_should_be_rejected_with_an_error_message_indicating_it_cannot_be_empty() {
loginScreenForRecruitersPage.isEmailFieldCannotBeEmptyErrorDisplayed();
}
@When("the user enters an incorrect password in the password field")
public void the_user_enters_an_incorrect_password_in_the_password_field() {
loginScreenForRecruitersPage.enterIncorrectPassword();
}
@When("I clickElement on the 'show/hide password' option")
public void i_click_on_the_show_hide_password_option() {
loginScreenForRecruitersPage.toggleShowHidePassword();
}
@Then("the user observes the state of the login button")
public void the_user_observes_the_state_of_the_login_button() {
loginScreenForRecruitersPage.isLoginButtonStateObserved();
}
@When("the user clears the email id field")
public void the_user_clears_the_email_id_field() {
loginScreenForRecruitersPage.clearEmailIdField();
}
@Then("the password is hidden in {string} after the second clickElement")
public void the_password_is_hidden_in_after_the_second_click(String password) {
loginScreenForRecruitersPage.isPasswordHiddenAfterSecondClick(password);
}
@When("I attempt to locate the 'continue as organization' button")
public void i_attempt_to_locate_the_continue_as_organization_button() {
loginScreenForRecruitersPage.locateContinueAsOrganizationButton();
}
@Then("the email id field retains {string}")
public void the_email_id_field_retains(String email) {
Assert.assertEquals(email, loginScreenForRecruitersPage.getEmailIdFieldValue());
}
@Then("the session should not be created")
public void the_session_should_not_be_created() {
loginScreenForRecruitersPage.isSessionCreated();
}
@When("the user pastes the password into the password field")
public void the_user_pastes_the_password_into_the_password_field() {
loginScreenForRecruitersPage.pastePassword();
}
@Then("the invalid characters are displayed in plain text")
public void the_invalid_characters_are_displayed_in_plain_text() {
loginScreenForRecruitersPage.areInvalidCharactersDisplayedInPlainText();
}
@Then("the user can still see the 'get started' button")
public void the_user_can_still_see_the_get_started_button() {
loginScreenForRecruitersPage.isGetStartedButtonVisible();
}
@Then("the email id field should retain {string}")
public void the_email_id_field_should_retain(String email) {
Assert.assertEquals(email, loginScreenForRecruitersPage.getEmailIdFieldValue());
}
@Then("the user remains on the login screen")
public void the_user_remains_on_the_login_screen() {
loginScreenForRecruitersPage.isOnLoginScreen();
}
@Then("the password field should show a validation error for being empty")
public void the_password_field_should_show_a_validation_error_for_being_empty() {
loginScreenForRecruitersPage.isPasswordFieldEmptyErrorDisplayed();
}
@When("the user selects a previously saved email address from the browser's autofill suggestions")
public void the_user_selects_a_previously_saved_email_address_from_the_browsers_autofill_suggestions() {
loginScreenForRecruitersPage.selectEmailFromAutofill();
}
@Then("the first clickElement on 'get started' is registered")
public void the_first_click_on_get_started_is_registered() {
loginScreenForRecruitersPage.isGetStartedFirstClickRegistered();
}
@Then("the password should be hidden")
public void the_password_should_be_hidden() {
loginScreenForRecruitersPage.isPasswordHidden();
}
@When("the user enters a password {string} in the password field")
public void the_user_enters_a_password_in_the_password_field(String password) {
loginScreenForRecruitersPage.enterPassword(password);
}
@When("I simulate a slow network response")
public void i_simulate_a_slow_network_response() {
loginScreenForRecruitersPage.simulateSlowNetworkResponse();
}
@When("the user enables autofill for the password field in the browser settings")
public void the_user_enables_autofill_for_the_password_field_in_the_browser_settings() {
loginScreenForRecruitersPage.enablePasswordAutofill();
}
@Then("the 'continue as organization' button is not found")
public void the_continue_as_organization_button_is_not_found() {
loginScreenForRecruitersPage.isContinueAsOrganizationButtonFound();
}
@Then("the user should be able to log in successfully using the retained email")
public void the_user_should_be_able_to_log_in_successfully_using_the_retained_email() {
loginScreenForRecruitersPage.canLoginWithRetainedEmail();
}
@Then("the user should see an error message indicating that the password is too short")
public void the_user_should_see_an_error_message_indicating_that_the_password_is_too_short() {
loginScreenForRecruitersPage.isPasswordTooShortErrorDisplayed();
}
@Then("an error message should be displayed indicating invalid email format")
public void an_error_message_should_be_displayed_indicating_invalid_email_format() {
loginScreenForRecruitersPage.isInvalidEmailFormatErrorDisplayed();
}
@Then("no error messages are displayed")
public void no_error_messages_are_displayed() {
loginScreenForRecruitersPage.areErrorMessagesDisplayed();
}
@When("I leave the password field empty")
public void i_leave_the_password_field_empty() {
loginScreenForRecruitersPage.leavePasswordFieldEmpty();
}
@Then("the system logs the user in successfully with the subdomain email address")
public void the_system_logs_the_user_in_successfully_with_the_subdomain_email_address() {
loginScreenForRecruitersPage.isLoggedInSuccessfullyWithSubdomainEmail();
}
@When("the user clears the password field")
public void the_user_clears_the_password_field() {
loginScreenForRecruitersPage.clearPasswordField();
}
@Then("the user should be logged in successfully")
public void the_user_should_be_logged_in_successfully() {
loginScreenForRecruitersPage.isLoggedInSuccessfully();
}
@When("the recruiter enters a minimum length valid password {string}")
public void the_recruiter_enters_a_minimum_length_valid_password(String validPassword) {
loginScreenForRecruitersPage.enterMinimumLengthValidPassword(validPassword);
}
@Then("the password should be accepted without errors")
public void the_password_should_be_accepted_without_errors() {
loginScreenForRecruitersPage.isPasswordAccepted();
}
@Then("no account lockout should occur")
public void no_account_lockout_should_occur() {
loginScreenForRecruitersPage.isAccountLocked();
}
@When("the user enters a password that does not meet complexity {string}")
public void the_user_enters_a_password_that_does_not_meet_complexity(String password) {
loginScreenForRecruitersPage.enterPassword(password);
}
@When("I enter {string} in the password field")
public void i_enter_in_the_password_field(String password) {
loginScreenForRecruitersPage.enterPassword(password);
}
@Then("the autofilled password is hidden")
public void the_autofilled_password_is_hidden() {
loginScreenForRecruitersPage.isAutofilledPasswordHidden();
}
@When("I navigate back to the login screen")
public void i_navigate_back_to_the_login_screen() {
loginScreenForRecruitersPage.navigateBackToLoginScreen();
}
@When("the user enters a valid email address in the email id field")
public void the_user_enters_a_valid_email_address_in_the_email_id_field() {
loginScreenForRecruitersPage.enterValidEmailAddress();
}
@When("the user enters a valid password {string}")
public void the_user_enters_a_valid_password(String validPassword) {
loginScreenForRecruitersPage.enterPassword(validPassword);
}
@Then("the password field should be hidden")
public void the_password_field_should_be_hidden() {
loginScreenForRecruitersPage.isPasswordFieldHidden();
}
@When("the user enters a valid password in the password field")
public void the_user_enters_a_valid_password_in_the_password_field() {
loginScreenForRecruitersPage.enterValidPassword();
}
@When("I enter a valid password {string}")
public void i_enter_a_valid_password(String validPassword) {
loginScreenForRecruitersPage.enterPassword(validPassword);
}
@Then("the user should be redirected to the dashboard page")
public void the_user_should_be_redirected_to_the_dashboard_page() {
loginScreenForRecruitersPage.isRedirectedToDashboard();
}
@Then("the user should see an error message indicating unsupported characters in the password")
public void the_user_should_see_an_error_message_indicating_unsupported_characters_in_the_password() {
loginScreenForRecruitersPage.isUnsupportedCharactersInPasswordErrorDisplayed();
}
@Then("the user should remain on the login screen")
public void the_user_should_remain_on_the_login_screen() {
loginScreenForRecruitersPage.isOnLoginScreen();
}
@Then("I observe the system's responsiveness during the login process")
public void i_observe_the_systems_responsiveness_during_the_login_process() {
loginScreenForRecruitersPage.isSystemResponsiveDuringLogin();
}
@Then("the login button should be enabled")
public void the_login_button_should_be_enabled() {
loginScreenForRecruitersPage.isLoginButtonEnabled();
}
@Then("the password field is cleared")
public void the_password_field_is_cleared() {
loginScreenForRecruitersPage.isPasswordFieldCleared();
}
@Then("the login screen should be displayed")
public void the_login_screen_should_be_displayed() {
loginScreenForRecruitersPage.isLoginScreenDisplayed();
}
@Then("the remember me checkbox should remain checked")
public void the_remember_me_checkbox_should_remain_checked() {
loginScreenForRecruitersPage.isRememberMeCheckboxChecked();
}
@Then("the login button should be disabled")
public void the_login_button_should_be_disabled() {
loginScreenForRecruitersPage.isLoginButtonEnabled();
}
@Then("the dashboard should display correctly")
public void the_dashboard_should_display_correctly() {
loginScreenForRecruitersPage.isDashboardDisplayedCorrectly();
}
@Then("the system should display an error message indicating that the email format is invalid")
public void the_system_should_display_an_error_message_indicating_that_the_email_format_is_invalid() {
loginScreenForRecruitersPage.isInvalidEmailFormatErrorDisplayed();
}
@Then("the password should be displayed in plain text")
public void the_password_should_be_displayed_in_plain_text() {
loginScreenForRecruitersPage.isPasswordDisplayedInPlainText();
}
@When("I enter {string} as the password")
public void i_enter_as_the_password(String password) {
loginScreenForRecruitersPage.enterPassword(password);
}
@Then("an error message is displayed indicating invalid email format")
public void an_error_message_is_displayed_indicating_invalid_email_format() {
loginScreenForRecruitersPage.isInvalidEmailFormatErrorDisplayed();
}
@When("the user opens the login screen in {string}")
public void the_user_opens_the_login_screen_in(String url) {
loginScreenForRecruitersPage.openLoginScreen(url);
}
@Then("the email address {string} should be retained in the email id field")
public void the_email_address_should_be_retained_in_the_email_id_field(String email) {
Assert.assertEquals(email, loginScreenForRecruitersPage.getEmailIdFieldValue());
}
@Then("the user enters the correct password {string}")
public void the_user_enters_the_correct_password(String correctPassword) {
loginScreenForRecruitersPage.enterPassword(correctPassword);
}
@Then("the system should display an error message indicating that the email field is required")
public void the_system_should_display_an_error_message_indicating_that_the_email_field_is_required() {
loginScreenForRecruitersPage.isEmailFieldRequiredErrorDisplayed();
}
@When("the user enters a registered email address {string} in the provided field")
public void the_user_enters_a_registered_email_address_in_the_provided_field(String email) {
loginScreenForRecruitersPage.enterEmail(email);
}
@When("the recruiter uses the browser back button to return to the login screen")
public void the_recruiter_uses_the_browser_back_button_to_return_to_the_login_screen() {
loginScreenForRecruitersPage.useBrowserBackButton();
}
@When("the user clicks on the password field to trigger autofill")
public void the_user_clicks_on_the_password_field_to_trigger_autofill() {
loginScreenForRecruitersPage.clickPasswordFieldToTriggerAutofill();
}
@When("the user enters a valid password {string} that includes numbers")
public void the_user_enters_a_valid_password_that_includes_numbers(String validPassword) {
loginScreenForRecruitersPage.enterPassword(validPassword);
}
@Then("the system displays an error message indicating that the password cannot be empty")
public void the_system_displays_an_error_message_indicating_that_the_password_cannot_be_empty() {
loginScreenForRecruitersPage.isPasswordCannotBeEmptyErrorDisplayed();
}
@Then("the email address should be rejected due to invalid characters")
public void the_email_address_should_be_rejected_due_to_invalid_characters() {
loginScreenForRecruitersPage.isEmailRejectedDueToInvalidCharacters();
}
@Then("no account lockout occurs")
public void no_account_lockout_occurs() {
loginScreenForRecruitersPage.isAccountLocked();
}
@Then("the focus remains on the password field")
public void the_focus_remains_on_the_password_field() {
loginScreenForRecruitersPage.isPasswordFieldFocused();
}
@Then("the login button is enabled")
public void the_login_button_is_enabled() {
loginScreenForRecruitersPage.isLoginButtonEnabled();
}
@When("I check the remember me checkbox")
public void i_check_the_remember_me_checkbox() {
loginScreenForRecruitersPage.checkRememberMeCheckbox();
}
@Then("the password field remains empty")
public void the_password_field_remains_empty() {
loginScreenForRecruitersPage.isPasswordFieldEmpty();
}
@When("the user clicks on the email id field to trigger autofill")
public void the_user_clicks_on_the_email_id_field_to_trigger_autofill() {
loginScreenForRecruitersPage.clickEmailIdFieldToTriggerAutofill();
}
@Then("the url changes correctly to the organization signup page")
public void the_url_changes_correctly_to_the_organization_signup_page() {
loginScreenForRecruitersPage.isUrlChangedToOrganizationSignup();
}
@When("the user clicks on the login button again")
public void the_user_clicks_on_the_login_button_again() {
loginScreenForRecruitersPage.clickLoginButton();
}
@Then("the system processes the request without delay")
public void the_system_processes_the_request_without_delay() {
loginScreenForRecruitersPage.isRequestProcessedWithoutDelay();
}
@Then("the dashboard displays the correct user information")
public void the_dashboard_displays_the_correct_user_information() {
loginScreenForRecruitersPage.isUserInformationCorrect();
}
@When("the user clicks the login button")
public void the_user_clicks_the_login_button() {
loginScreenForRecruitersPage.clickLoginButton();
}
@When("the user enters {string} in the password field")
public void the_user_enters_in_the_password_field(String password) {
loginScreenForRecruitersPage.enterPassword(password);
}
@Then("the autofilled password is displayed in plain text")
public void the_autofilled_password_is_displayed_in_plain_text() {
loginScreenForRecruitersPage.isAutofilledPasswordDisplayedInPlainText();
}
@Then("a loading indicator is displayed while waiting for the response")
public void a_loading_indicator_is_displayed_while_waiting_for_the_response() {
loginScreenForRecruitersPage.isLoadingIndicatorDisplayed();
}
@Then("the system may lock the account or display a warning message after multiple attempts")
public void the_system_may_lock_the_account_or_display_a_warning_message_after_multiple_attempts() {
loginScreenForRecruitersPage.isAccountLockedOrWarningDisplayed();
}
@Then("the password field is {string}")
public void the_password_field_is(String passwordFieldState) {
Assert.assertEquals(passwordFieldState, loginScreenForRecruitersPage.getPasswordFieldState());
}
@Then("the user should see an error message indicating the password cannot be empty")
public void the_user_should_see_an_error_message_indicating_the_password_cannot_be_empty() {
loginScreenForRecruitersPage.isPasswordCannotBeEmptyErrorDisplayed();
}
@Then("the dashboard displays the recruiter's name relevant information")
public void the_dashboard_displays_the_recruiters_name_relevant_information() {
loginScreenForRecruitersPage.isRecruiterNameDisplayed();
}
@Then("the email address is populated correctly from autofill")
public void the_email_address_is_populated_correctly_from_autofill() {
loginScreenForRecruitersPage.isEmailAddressAutofilledCorrectly();
}
@Then("the system processes the login request")
public void the_system_processes_the_login_request() {
loginScreenForRecruitersPage.isLoginRequestProcessed();
}
@Then("the login button is disabled")
public void the_login_button_is_disabled() {
loginScreenForRecruitersPage.isLoginButtonEnabled();
}
@Then("the user should see the login page elements")
public void the_user_should_see_the_login_page_elements() {
loginScreenForRecruitersPage.areLoginPageElementsVisible();
}
}