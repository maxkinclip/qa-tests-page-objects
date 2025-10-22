package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Selenide.executeJavaScript;

public class TextBoxPage {
    private final SelenideElement setFullNameInput = $("#userName"),
            setUserEmailInput = $("#userEmail"),
            setCurrentAddressInput = $("#currentAddress"),
            setPermanentAddressInput = $("#permanentAddress"),
            submitTab = $("#submit");


    public TextBoxPage openPage() {
        open("/text-box");
        $(".text-center").shouldHave(text("Text Box"));
        executeJavaScript("$('#fixedban').remove()");
        executeJavaScript("$('footer').remove()");

        return this;
    }

    public TextBoxPage setFullName(String value) {
        setFullNameInput.setValue(value);

        return this;
    }

    public TextBoxPage setUserEmail(String value) {
        setUserEmailInput.setValue(value);

        return this;
    }


    public TextBoxPage setCurrentAddress(String value) {
        setCurrentAddressInput.setValue(value);

        return this;
    }

    public TextBoxPage setPermanentAddress(String value) {
        setPermanentAddressInput.setValue(value);

        return this;
    }

    public void submitTextBoxPage() {
        submitTab.click();

    }

    public void verifyResults(String name, String email, String currentAddress, String permanentAddress) {
        $("#output #name").shouldHave(text(name));
        $("#output #email").shouldHave(text(email));
        $("#output #currentAddress").shouldHave(text(currentAddress));
        $("#output #permanentAddress").shouldHave(text(permanentAddress));
    }

}