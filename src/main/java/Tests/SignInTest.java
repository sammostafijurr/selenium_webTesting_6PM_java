package Tests;

import Base.BaseTests;
import Model.CommonMethods;
import Model.Timout;
import Module.SignInPart;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class SignInTest extends BaseTests {
    CommonMethods commonMethods = new CommonMethods(driver);


    @Test(priority = 1)
    public void CreateAccount() {
        String registrationEmail = TestCredentials.require("SIXPM_REGISTER_EMAIL");
        String registrationPassword = TestCredentials.require("SIXPM_REGISTER_PASSWORD");
        {
            SignInPart SignPage = new SignInPart(driver);
            Timout.timeout();
            // LoginPage loginPage = homePage.clickSignInButton();
            try {
                SignPage.clickOnHover();
                Timout.timeout();
                SignPage.clickLogin();
                //Timout.timeout();
                SignPage.Create();
                Timout.timeout();
                SignPage.CustomerName("Rony Ahmedd");
                Timout.timeout();
                SignPage.CustomerEmail(registrationEmail);
                Timout.timeout();
                SignPage.customerPass(registrationPassword);
                Timout.timeout();
                SignPage.RepassWword(registrationPassword);
                Timout.timeout();
                SignPage.Done();
                System.out.println(commonMethods.getTitle());
            } catch (Exception e) {
                CommonMethods commonMethods = new CommonMethods(driver);
                commonMethods.back();
            }
        }
    }

    @Test(priority = 2)
    public void LoginWithAmazon() {
        String amazonEmail = TestCredentials.require("SIXPM_AMAZON_EMAIL");
        String amazonPassword = TestCredentials.require("SIXPM_AMAZON_PASSWORD");
        {
            SignInPart SignPage = new SignInPart(driver);
            Timout.timeout();
            // LoginPage loginPage = homePage.clickSignInButton();
            try {

                SignPage.Amazon();
                Timout.timeout();
                SignPage.AmaEmail(amazonEmail);
                SignPage.AmaPass(amazonPassword);
                SignPage.AmaSign();
                SignPage.clickOnHover();
                SignPage.LogOut();
                System.out.println(commonMethods.getTitle());
            } catch (Exception e) {
                CommonMethods commonMethods = new CommonMethods(driver);
                commonMethods.back();
            }
        }

    }
}
