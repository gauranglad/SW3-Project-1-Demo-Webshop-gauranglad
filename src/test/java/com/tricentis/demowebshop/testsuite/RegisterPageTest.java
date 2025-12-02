package com.tricentis.demowebshop.testsuite;

import com.tricentis.demowebshop.pages.HomePage;
import com.tricentis.demowebshop.pages.RegisterPage;
import com.tricentis.demowebshop.testbase.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RegisterPageTest extends BaseTest {
    HomePage homePage;
    RegisterPage registerPage;

    @BeforeMethod(alwaysRun = true)
    public void init() {
        homePage = new HomePage();
        registerPage = new RegisterPage();
    }

    @Test(groups = {"sanity","regression"})
    public void verifyUserShouldNavigateToRegisterPageSuccessfully() {
        homePage.clickRegisterLink();
        String actualHeading = registerPage.getPageTitleText();
        String expectedHeading = "Register";
        Assert.assertEquals(actualHeading, expectedHeading, "Heading not display as per requirement");
    }

    @Test(groups = {"smoke","regression"})
    public void verifyThatFirstNameLastNameEmailPasswordAndConfirmPasswordFieldsAreMandatory() {
        homePage.clickRegisterLink();
        registerPage.clickRegisterButton();
        String[] expectedErrors = {
                "First name is required.",
                "Last name is required.",
                "Email is required.",
                "Password is required.",
                "Password is required."
        };

        for (String expectedError : expectedErrors) {
            Assert.assertTrue(registerPage.getErrorMessage(expectedError),
                    "Error message not displayed: " + expectedError);
        }
    }

    @Test(groups = "regression")
    public void verifyThatUserShouldCreateAccountSuccessfully() {
        homePage.clickRegisterLink();
        registerPage.selectGender("Female");
        registerPage.enterFirstName("Tets123");
        registerPage.enterLastName("Test2");
        registerPage.enterEmail(generateRandomEmail());
        registerPage.enterPassword("Lgaurang@143");
        registerPage.enterConfirmPassword("Lgaurang@143");
        registerPage.clickRegisterButton();
        String actualMessage = registerPage.getRegistrationSuccessMessage();
        String expectedMessage = "Your registration completed";
        Assert.assertEquals(actualMessage, expectedMessage, "Message not display as per requirement");

    }
}
