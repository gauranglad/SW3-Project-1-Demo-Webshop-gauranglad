package com.tricentis.demowebshop.testsuite;

import com.tricentis.demowebshop.pages.HomePage;
import com.tricentis.demowebshop.pages.LoginPage;
import com.tricentis.demowebshop.testbase.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginPageTest extends BaseTest {
    HomePage homePage;
    LoginPage loginPage;
    WebDriverWait wait;

    @BeforeMethod(alwaysRun = true)
    public void init() {
        homePage = new HomePage();
        loginPage = new LoginPage();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }

    @Test(groups = {"sanity","regression"})
    public void verifyUserShouldNavigateToLoginPageSuccessfully() {
        homePage.clickLoginLink();
        String expectedText = "Welcome, Please Sign In!";
        String actualText = loginPage.getWelcomeText();
        Assert.assertEquals(actualText, expectedText, "Login page not displayed");
    }

    @Test(groups = {"smoke","regression"})
    public void verifyErrorMessageWithInvalidCredentials() {
        homePage.clickLoginLink();
        loginPage.enterEmail("prime123456@gmail.com");
        loginPage.enterPassword("Prime123");
        loginPage.clickLoginButton();
        String expectedMessage = "Login was unsuccessful. Please correct the errors and try again.\n" +
                "No customer account found";
        String actualMessage = loginPage.getErrorMessage();
        Assert.assertEquals(actualMessage, expectedMessage, "Error message not displayed");
    }

    @Test(groups = "regression")
    public void verifyThatUserShouldLogInSuccessfullyWithValidCredentials() {
        homePage.clickLoginLink();
        loginPage.enterEmail("user1764534017419@test.com");
        loginPage.enterPassword("Lgaurang@143");
        loginPage.clickLoginButton();
        homePage.clickLogout();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Log in")));
        String expectedLink = "Log in";
        String actualLink = homePage.loginLinkText();
        Assert.assertEquals(actualLink, expectedLink, "Error message not displayed");
    }
}
