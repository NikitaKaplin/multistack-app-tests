import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class RegistrationTests extends TestBase {

    @Test
    @Disabled("todo: add random username generation")
    void successfulRegistrationTest() {
        open("/register");

        $("[data-testid=register-login-input]").setValue("user1");
        $("[data-testid=register-password-input]").setValue("password1");
        $("[data-testid=confirm-password-input]").setValue("password1").pressEnter();

        $("[data-testid=welcome-message]").shouldBe(text("Welcome, user1!"));



    }

    @Test
    void existingUserTest() {
        open("/register");

        $("[data-testid=register-login-input]").setValue("user1");
        $("[data-testid=register-password-input]").setValue("password1");
        $("[data-testid=confirm-password-input]").setValue("password1").pressEnter();

        $("[data-testid=register-error-message]").shouldBe(text("Username already taken"));


    }

    @Test
    void missingLoginTest() {
        open("/register");

        $("[data-testid=register-password-input]").setValue("password1");
        $("[data-testid=confirm-password-input]").setValue("password1").pressEnter();

        $("[data-testid=register-error-message]").shouldBe(text("Login is required (minimum 3 characters)"));
    }

    @Test
    void missingPasswordTest() {
        open("/register");

        $("[data-testid=register-login-input]").setValue("user_new");
        $("[data-testid=confirm-password-input]").setValue("password1").pressEnter();

        $("[data-testid=register-error-message]").shouldBe(text("Password is required (minimum 6 characters)"));
    }
    @Test
    void missingConfirmedPasswordTest() {
        open("/register");

        $("[data-testid=register-login-input]").setValue("user_new");
        $("[data-testid=register-password-input]").setValue("password1").pressEnter();

        $("[data-testid=register-error-message]").shouldBe(text("Passwords do not match"));
    }

    @Test
    void diffrentPasswordTest() {
        open("/register");

        $("[data-testid=register-login-input]").setValue("user1");
        $("[data-testid=register-password-input]").setValue("password1");
        $("[data-testid=confirm-password-input]").setValue("password2").pressEnter();

        $("[data-testid=register-error-message]").shouldBe(text("Passwords do not match"));


    }
    }