package com.tricentis.demowebshop.pages;

import com.tricentis.demowebshop.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class HomePage extends Utility {
    //@CacheLookup
    @FindBy(linkText = "Log in")
    WebElement loginLink;

    // @CacheLookup
    @FindBy(linkText = "Register")
    WebElement registerLink;

    // @CacheLookup
    @FindBy(xpath = "//div[@class='header-menu']/ul[1]/li/a")
    List<WebElement> topMenuList;

    // @CacheLookup
    @FindBy(xpath = "//img[@alt='Tricentis Demo Web Shop']")
    WebElement image;

    //@CacheLookup
    @FindBy(xpath = "//a[@class='account']")
    WebElement myAccountLink;

    //   @CacheLookup
    @FindBy(xpath = "//a[@class='ico-logout']")
    WebElement logOutLink;

    public void clickLoginLink() {
        clickOnElement(loginLink);

    }

    public void clickRegisterLink() {
        clickOnElement(registerLink);
    }

    public void clickMenu(String menuName) {
        for (WebElement menu : topMenuList) {
            waitForClickable(menu);
            if (menu.getText().equalsIgnoreCase(menuName)) {
                menu.click();
                break;
            }
        }
    }

    public void clickLogout() {
        clickOnElement(logOutLink);

    }

    public String verifyMyAccountLinkDisplayed() {
        return getTextFromElement(myAccountLink);
    }

    public String loginLinkText() {
        return getTextFromElement(loginLink);
    }

}
