package com.tricentis.demowebshop.pages;

import com.tricentis.demowebshop.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class DesktopsPage extends Utility {

    @CacheLookup
    @FindBy(xpath = "//h1[normalize-space()='Desktops']")
    WebElement desktopTitle;

    @CacheLookup
    @FindBy(id = "products-orderby")
    List<WebElement> sortByDropDown;

    @CacheLookup
    @FindBy(id = "products-pagesize")
    List<WebElement> displayDropDown;

    @CacheLookup
    @FindBy(xpath = "//h2[@class='product-title']/a")
    List<WebElement> productList;

    public String getPageTitleText() {
        return getTextFromElement(desktopTitle);
    }

    public void selectSortBy(String position) {
        for (WebElement menu : sortByDropDown) {
            if (menu.getText().equalsIgnoreCase(position)) {
                menu.click();
                break;
            }
        }
    }

    public void selectDisplay(String number) {
        for (WebElement menu : displayDropDown) {
            if (menu.getText().equalsIgnoreCase(number)) {
                menu.click();
                break;
            }
        }
    }

    public void clickOnProduct(String productName) {
        for (WebElement menu : productList) {
            if (menu.getText().equalsIgnoreCase(productName)) {
                menu.click();
                break;
            }
        }
    }


}
