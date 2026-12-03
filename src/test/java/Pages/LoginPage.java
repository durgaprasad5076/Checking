package Pages;

import com.codeborne.selenide.Selenide;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$;

public class LoginPage {

    public static void open() {
        Selenide.open("https://github.com/login");
    }

    public static String getTitle() {
        return Selenide.title();
    }

    public static boolean isUsernameFieldDisplayed() {
        return $(By.xpath("//*[@id='login_field']")).isDisplayed();
    }

    public static boolean isPasswordFieldDisplayed() {
        return $(By.xpath("//*[@id='password']")).isDisplayed();
    }

    public static boolean isSignInButtonDisplayed() {
        return $(By.xpath("//*[@name='commit']")).isDisplayed();
    }
}
