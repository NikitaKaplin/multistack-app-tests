import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;

public class LoginTests {

    @Test
    void successfulLoginTest() {
        open("https://autotests.ai/stack/backend-java-spring/frontend-typescript-react/login");

        $("[data-testid=login-input]").setValue("user1");
        $("[data-testid=password-input]").setValue("password1").pressEnter();

        $("[data-testid=welcome-message]").shouldBe(text("Welcome, user1!"));

        closeWebDriver();

    }

    @Test
    void wrongPasswordTest() {
        open("https://autotests.ai/stack/backend-java-spring/frontend-typescript-react/login");

        $("[data-testid=login-input]").setValue("user1");
        $("[data-testid=password-input]").setValue("WRONGPASSWORD").pressEnter();

        $("[data-testid=error-message]").shouldBe(text("Wrong login or password"));

        closeWebDriver();

    }

    @Test
    void missingPasswordTest() {
        open("https://autotests.ai/stack/backend-java-spring/frontend-typescript-react/login");

        $("[data-testid=login-input]").setValue("user1").pressEnter();

        $("[data-testid=error-message]").shouldBe(text("Password is required (minimum 6 characters)"));

        closeWebDriver();

    }

    @Test
    void smallPasswordTest() {
        open("https://autotests.ai/stack/backend-java-spring/frontend-typescript-react/login");

        $("[data-testid=login-input]").setValue("user1");
        $("[data-testid=password-input]").setValue("small").pressEnter();

        $("[data-testid=error-message]").shouldBe(text("Password must be at least 6 characters"));

        closeWebDriver();

    }

    @Test
    void wrongLoginTest() {
        open("https://autotests.ai/stack/backend-java-spring/frontend-typescript-react/login");

        $("[data-testid=login-input]").setValue("WRONGLOGIN");
        $("[data-testid=password-input]").setValue("password1").pressEnter();

        $("[data-testid=error-message]").shouldBe(text("Wrong login or password"));

        closeWebDriver();

    }

    @Test
    void missingLoginTest() {
        open("https://autotests.ai/stack/backend-java-spring/frontend-typescript-react/login");

        $("[data-testid=password-input]").setValue("password1").pressEnter().pressEnter();

        $("[data-testid=error-message]").shouldBe(text("Login is required (minimum 3 characters)"));

        closeWebDriver();

    }


    @Test
    void smallLoginTest() {
        open("https://autotests.ai/stack/backend-java-spring/frontend-typescript-react/login");

        $("[data-testid=login-input]").setValue("us");
        $("[data-testid=password-input]").setValue("password1").pressEnter();

        $("[data-testid=error-message]").shouldBe(text("Login must be at least 3 characters"));

        closeWebDriver();

    }

    @Test
    void missingLoginAndPasswordTest() {
        open("https://autotests.ai/stack/backend-java-spring/frontend-typescript-react/login");

        $("[data-testid=submit-button]").click();

        $("[data-testid=error-message]").shouldBe(text("Login and password are required (minimum 3 and 6 characters)"));

        closeWebDriver();
    }

    @Test
    void bigLoginTest() {
        open("https://autotests.ai/stack/backend-java-spring/frontend-typescript-react/login");

        $("[data-testid=login-input]").setValue("useruseruseruseruseruseruseruseruseruseruseruseruseruseruseruseruser");
        $("[data-testid=password-input]").setValue("password1").pressEnter();

        $("[data-testid=error-message]").shouldBe(text("username размер должен находиться в диапазоне от 3 до 64"));

        closeWebDriver();
    }

    @Test
    void bigPasswordTest() {
        open("https://autotests.ai/stack/backend-java-spring/frontend-typescript-react/login");

        $("[data-testid=login-input]").setValue("user1");
        $("[data-testid=password-input]").setValue("password1password1password1password1password1password1" +
                "password1password1password1password1password1password1password1password1password1word1password1password1" +
                "password1password1password1password1password1password1password1password1password1password1").pressEnter();

        $("[data-testid=error-message]").shouldBe(text("password размер должен находиться в диапазоне от 6 до 128"));

        closeWebDriver();
    }

    @Test
    void bigLoginAndPasswordTest() {
        open("https://autotests.ai/stack/backend-java-spring/frontend-typescript-react/login");

        $("[data-testid=login-input]").setValue("useruseruseruseruseruseruseruseruseruseruseruseruseruseruseruseruser");
        $("[data-testid=password-input]").setValue("password1password1password1password1password1password1" +
                "password1password1password1password1password1password1password1password1password1word1password1password1" +
                "password1password1password1password1password1password1password1password1password1password1").pressEnter();

        $("[data-testid=error-message]")
                .shouldBe(text("username размер должен находиться в диапазоне от 3 до 64"))
                .shouldBe(text("password размер должен находиться в диапазоне от 6 до 128"));

        closeWebDriver();
    }
    }

