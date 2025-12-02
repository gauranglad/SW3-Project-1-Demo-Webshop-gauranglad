package com.tricentis.demowebshop.testsuite;

import com.tricentis.demowebshop.pages.BuildYourOwnComputerPage;
import com.tricentis.demowebshop.pages.ComputerPage;
import com.tricentis.demowebshop.pages.DesktopsPage;
import com.tricentis.demowebshop.pages.HomePage;
import com.tricentis.demowebshop.testbase.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import resources.testdata.ComputerData;

public class ComputerPageTest extends BaseTest {

    HomePage homePage;
    ComputerPage computerPage;
    DesktopsPage desktopsPage;
    BuildYourOwnComputerPage buildYourOwnComputerPage;

    @BeforeMethod(alwaysRun = true)
    public void init() {
        homePage = new HomePage();
        computerPage = new ComputerPage();
        desktopsPage = new DesktopsPage();
        buildYourOwnComputerPage = new BuildYourOwnComputerPage();
    }

    @Test(groups = {"sanity","regression"})
    public void verifyUserShouldNavigateToComputerPageSuccessfully() {
        homePage.clickMenu("Computers");
        Assert.assertEquals(computerPage.getPageTitleText(), "Computers", "Message not display as per requirement");
    }

    @Test(groups = {"smoke","regression"})
    public void verifyUserShouldNavigateToDesktopsPageSuccessfully() {
        homePage.clickMenu("Computers");
        computerPage.desktopLinkClick();
        Assert.assertEquals(desktopsPage.getPageTitleText(), "Desktops", "Page title not display as per requirement");
    }

    @Test(dataProvider = "computerData",dataProviderClass = ComputerData.class,groups = "regression")
    public void verifyThatUserShouldBuildYourOwnComputerAndAddThemToCartSuccessfully(String processor, String ram, String hdd, String os, String software) {
        homePage.clickMenu("Computers");
        computerPage.desktopLinkClick();
        desktopsPage.clickOnProduct("Build your own computer");
        buildYourOwnComputerPage.selectHdd(hdd);
        buildYourOwnComputerPage.selectOs(os);
        buildYourOwnComputerPage.selectProcessor(processor);
        buildYourOwnComputerPage.selectRam(ram);
        buildYourOwnComputerPage.selectSoftware(software);
        buildYourOwnComputerPage.clickAddToCart();
    }
}
