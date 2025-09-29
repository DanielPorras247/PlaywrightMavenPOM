package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;
import utilities.BasePage;
import utilities.Logs;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;

public class LoginPage extends BasePage {

    private final Locator title;
    private final Locator userNameInput;
    private final Locator passwordInput;
    private final Locator loginButton;
    private final Locator lockUserMessage;

    public LoginPage(Page page) {
        super(page);
        title = page.getByText("Swag Labs");
        userNameInput = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Username"));
        passwordInput = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password"));
        loginButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login"));
        lockUserMessage = page.getByTestId("error");
    }

    @Override
    @Step("Verificando pagina de login")
    public void verifyPage() {
        Logs.info("Verificando pagina de Login");
        assertAll(
                () -> assertThat(title).isVisible(),
                () -> assertThat(userNameInput).isVisible(),
                () -> assertThat(passwordInput).isVisible(),
                () -> assertThat(loginButton).isVisible()
        );
    }

    @Step("Haciendo login")
    public void fillTheLoginForm(String username, String password){
        Logs.info("Escribiento usuario, password y haciendo clic en el boton login");
        userNameInput.fill(username);
        passwordInput.fill(password);
        loginButton.click();
    }

    @Step("Mensaje de error")
    public void vefifyErrorMessage(String text){
        Logs.info("Verificando mensaje de error");
        assertAll(
                () -> assertThat(lockUserMessage).isVisible(),
                () -> assertThat(lockUserMessage).hasText(text)
        );
    }
}



