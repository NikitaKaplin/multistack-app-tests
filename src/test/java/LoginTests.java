import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class LoginTests extends TestBase {

    @Test
    void successfulLoginTest() {
        open("/login");

        $("[data-testid=login-input]").setValue("user1");
        $("[data-testid=password-input]").setValue("password1").pressEnter();

        $("[data-testid=welcome-message]").shouldBe(text("Welcome, user1!"));


    }

    @Test
    void wrongPasswordTest() {
        open("/login");

        $("[data-testid=login-input]").setValue("user1");
        $("[data-testid=password-input]").setValue("WRONGPASSWORD").pressEnter();

        $("[data-testid=error-message]").shouldBe(text("Wrong login or password"));


    }

    @Test
    void missingPasswordTest() {
        open("/login");

        $("[data-testid=login-input]").setValue("user1").pressEnter();

        $("[data-testid=error-message]").shouldBe(text("Password is required (minimum 6 characters)"));


    }

    @Test
    void smallPasswordTest() {
        open("/login");

        $("[data-testid=login-input]").setValue("user1");
        $("[data-testid=password-input]").setValue("small").pressEnter();

        $("[data-testid=error-message]").shouldBe(text("Password must be at least 6 characters"));


    }

    @Test
    void wrongLoginTest() {
        open("/login");

        $("[data-testid=login-input]").setValue("WRONGLOGIN");
        $("[data-testid=password-input]").setValue("password1").pressEnter();

        $("[data-testid=error-message]").shouldBe(text("Wrong login or password"));


    }

    @Test
    void missingLoginTest() {
        open("/login");

        $("[data-testid=password-input]").setValue("password1").pressEnter().pressEnter();

        $("[data-testid=error-message]").shouldBe(text("Login is required (minimum 3 characters)"));


    }


    @Test
    void smallLoginTest() {
        open("/login");

        $("[data-testid=login-input]").setValue("us");
        $("[data-testid=password-input]").setValue("password1").pressEnter();

        $("[data-testid=error-message]").shouldBe(text("Login must be at least 3 characters"));


    }

    @Test
    void missingLoginAndPasswordTest() {
        open("/login");

        $("[data-testid=submit-button]").click();

        $("[data-testid=error-message]").shouldBe(text("Login and password are required (minimum 3 and 6 characters)"));


    }

    @Test
    void bigLoginTest() {
        open("/login");

        $("[data-testid=login-input]").setValue("useruseruseruseruseruseruseruseruseruseruseruseruseruseruseruseruser");
        $("[data-testid=password-input]").setValue("password1").pressEnter();

        $("[data-testid=error-message]").shouldBe(text("username размер должен находиться в диапазоне от 3 до 64"));


    }

    @Test
    void bigPasswordTest() {
        open("/login");

        $("[data-testid=login-input]").setValue("user1");
        $("[data-testid=password-input]").setValue("password1password1password1password1password1password1" +
                "password1password1password1password1password1password1password1password1password1word1password1password1" +
                "password1password1password1password1password1password1password1password1password1password1").pressEnter();

        $("[data-testid=error-message]").shouldBe(text("password размер должен находиться в диапазоне от 6 до 128"));


    }

    @Test
    void bigLoginAndPasswordTest() {
        open("/login");

        $("[data-testid=login-input]").setValue("useruseruseruseruseruseruseruseruseruseruseruseruseruseruseruseruser");
        $("[data-testid=password-input]").setValue("password1password1password1password1password1password1" +
                "password1password1password1password1password1password1password1password1password1word1password1password1" +
                "password1password1password1password1password1password1password1password1password1password1").pressEnter();

        $("[data-testid=error-message]")
                .shouldBe(text("username размер должен находиться в диапазоне от 3 до 64"))
                .shouldBe(text("password размер должен находиться в диапазоне от 6 до 128"));


    }
    }

