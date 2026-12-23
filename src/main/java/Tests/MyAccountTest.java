package Tests;

import Base.BaseTests;
import Model.CommonMethods;
import Model.Timout;
import Module.MyAccountPage;
import Module.SignInPart;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MyAccountTest extends BaseTests {


    @Test
    public void myAccount() {
        String accountEmail = TestCredentials.require("SIXPM_ACCOUNT_EMAIL");
        String accountPassword = TestCredentials.require("SIXPM_ACCOUNT_PASSWORD");
        MyAccountPage myAccountPage = new MyAccountPage(driver);
        SignInPart SignPage = new SignInPart(driver);

        Timout.timeout();
        try {
            myAccountPage.clickOnHover();
            Timout.timeout();
            myAccountPage.ClickMyAccount();
            SignPage.Email(accountEmail);
            Timout.timeout();
            SignPage.Password(accountPassword);
            Timout.timeout();
            SignPage.Sign();
            Timout.timeslow();

        } catch (Exception e) {
            CommonMethods commonMethods = new CommonMethods(driver);
            commonMethods.back();
        }
    }


}
