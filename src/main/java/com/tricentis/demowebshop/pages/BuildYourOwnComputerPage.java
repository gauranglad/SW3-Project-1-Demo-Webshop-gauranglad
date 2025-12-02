package com.tricentis.demowebshop.pages;

import com.tricentis.demowebshop.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class BuildYourOwnComputerPage extends Utility {

    @CacheLookup
    @FindBy(xpath = "//a[normalize-space()='Build your own computer']")
    WebElement productTitle;

    @FindBy(id = "product_attribute_16_5_4")
    WebElement processorDropDown;

    @FindBy(id = "product_attribute_16_6_5")
    WebElement ramDropDown;

    @FindBy(xpath = "//dt[contains(., 'HDD')]/following-sibling::dd[1]/ul/li/label")
    List<WebElement> hddOptions;

    @FindBy(xpath = "//dt[contains(., 'OS')]/following-sibling::dd[1]/ul/li/label")
    List<WebElement> osOptions;

    @FindBy(xpath = "//dt[contains(., 'Software')]/following-sibling::dd[1]/ul/li/label")
    List<WebElement> softwareOptions;


    @CacheLookup
    @FindBy(id = "add-to-cart-button-16")
    WebElement addToCartButton;

    @CacheLookup
    @FindBy(xpath = "//p[@class='content' and contains(text(),'The product has been added to your')]")
    WebElement productAddMessage;

    public void getPageTitleText() {
        getTextFromElement(productTitle);
    }

    public void selectProcessor(String processorName) {
        Select select = new Select(processorDropDown);
        select.selectByVisibleText(processorName);
    }

    public void selectRam(String ramGB) {
        Select select = new Select(ramDropDown);
        select.selectByVisibleText(ramGB);
    }

    public void selectHdd(String hddName) {
        for (WebElement option : hddOptions) {
            if (option.getText().trim().equalsIgnoreCase(hddName)) {
                option.click();
                break;
            }
        }
    }

    public void selectOs(String osName) {
        for (WebElement option : osOptions) {
            if (option.getText().trim().equalsIgnoreCase(osName)) {
                option.click();
                break;
            }
        }
    }

    public void selectSoftware(String softwareName) {
        for (WebElement option : softwareOptions) {
            if (option.getText().trim().equalsIgnoreCase(softwareName)) {
                if (!option.isSelected()) {
                    option.click();
                }
                break;
            }
        }
    }

    public void clickAddToCart() {
        clickOnElement(addToCartButton);
    }

    public String getSuccessMessage() {
        return getTextFromElement(productAddMessage);
    }
}
