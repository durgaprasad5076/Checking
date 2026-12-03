package Hooks;

import io.cucumber.java.After;
import com.codeborne.selenide.Selenide;

public class Hooks {

    @After
    public void tearDown() {
        Selenide.closeWebDriver();
    }
}