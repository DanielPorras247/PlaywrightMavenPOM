package tests;

import com.microsoft.playwright.Page;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pages.LoginPage;
import utilities.BaseTest;
import utilities.Logs;

public class LoginTest extends BaseTest {
    @BeforeEach
    public void setUp(Page page) {
        Logs.info("Navegando a la pagina");
        page.navigate("https://www.saucedemo.com/");
    }

    @Test
    public void verifyLoginPage(Page page){
        final var loginPage = new LoginPage(page);
        loginPage.verifyPage();

    }

    @Test
    public void errorMessage(Page page){
        final var loginPage = new LoginPage(page);
        loginPage.fillTheLoginForm("locked_out_user", "secret_sauce");
        loginPage.vefifyErrorMessage("Epic sadface: Sorry, this user has been locked out.");
    }


}
