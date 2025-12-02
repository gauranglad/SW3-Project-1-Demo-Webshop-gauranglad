package com.tricentis.demowebshop.pages;

import com.tricentis.demowebshop.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class ComputerPage extends Utility {

    @CacheLookup
    @FindBy(xpath = "//h1[normalize-space()='Computers']")
    WebElement computerPageTitle;

    @CacheLookup
    @FindBy(xpath = "//ul[@class='top-menu notmobile']//li[a/text()='Computers']/ul/li/a")
    List<WebElement> computerSubMenu;

    @CacheLookup
    @FindBy(xpath = "//a[@title='Show products in category Desktops'][normalize-space()='Desktops']")
    WebElement desktopLink;

    public String getPageTitleText() {
        return getTextFromElement(computerPageTitle);
    }

    public void clickMenu(String menuName) {
        for (WebElement menu : computerSubMenu) {
            if (menu.getText().equalsIgnoreCase(menuName)) {
                menu.click();
                break;
            }
        }
    }
    public void desktopLinkClick() {
        clickOnElement(desktopLink);
    }
}
