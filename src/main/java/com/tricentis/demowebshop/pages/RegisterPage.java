package com.tricentis.demowebshop.pages;

import com.tricentis.demowebshop.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class RegisterPage extends Utility {

    @CacheLookup
    @FindBy(xpath = "//h1[normalize-space()='Register']")
    WebElement registerTitle;

    @CacheLookup
    @FindBy(xpath = "//div[contains(@class, 'inputs')]//following-sibling::div[@class='gender']")
    List<WebElement> genderOption;

    @CacheLookup
    @FindBy(id = "FirstName")
    WebElement nameFirst;

    @CacheLookup
    @FindBy(id = "LastName")
    WebElement nameLast;

    @CacheLookup
    @FindBy(id = "Email")
    WebElement emailSend;

    @CacheLookup
    @FindBy(id = "Password")
    WebElement passwordSend;

    @CacheLookup
    @FindBy(id = "ConfirmPassword")
    WebElement confirmPasswordSend;

    @CacheLookup
    @FindBy(id = "register-button")
    WebElement registerButton;

    @FindBy(xpath = "//span[@class='field-validation-error']")
    List<WebElement> errorList;

    @FindBy(xpath = "//div[@class='result']")
    WebElement registrationCompleteMessage;

    @FindBy(xpath = "//input[@value='Continue']")
    WebElement continueButton;

    public String getPageTitleText() {
        return getTextFromElement(registerTitle);
    }

    public void selectGender(String gender) {
        for (WebElement genderSelect : genderOption) {
            if (genderSelect.getText().equalsIgnoreCase(gender)) {
                genderSelect.click();
                break;
            }
        }
    }

    public void enterFirstName(String firstName) {
        sendTextToElement(nameFirst, firstName);
    }

    public void enterLastName(String lastName) {
        sendTextToElement(nameLast, lastName);
    }

    public void enterEmail(String email) {
        sendTextToElement(emailSend, email);
    }

    public void enterPassword(String password) {
        sendTextToElement(passwordSend, password);
    }

    public void enterConfirmPassword(String confPassword) {
        sendTextToElement(confirmPasswordSend, confPassword);
    }

    public void clickRegisterButton() {
        clickOnElement(registerButton);
    }

    public boolean getErrorMessage(String errorMessage) {
        for (WebElement errormessageList : errorList) {
            if (errormessageList.getText().equalsIgnoreCase(errorMessage)) {
                return true;
            }
        }
        return false;
    }

    public String getRegistrationSuccessMessage() {
        return getTextFromElement(registrationCompleteMessage);
    }

    public void clickContinueButton() {
        clickOnElement(continueButton);
    }

}
