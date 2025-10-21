import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;

public class RegistrationFormTest {

    @BeforeAll
    static void setUp() {
        Configuration.browserSize = "1920x1080";
        Configuration.baseUrl = "https://demoqa.com";
        Configuration.pageLoadStrategy = "eager";

    }

    @AfterAll
    static void tearDown() {
        closeWebDriver();

    }

    @Test
    void RegistrationFormTest() {
        open("/automation-practice-form");

        executeJavaScript("$('#fixedban').remove()");
        executeJavaScript("$('footer').remove()");

        $("#firstName").setValue("Саша");
        $("#lastName").setValue("Смирнов");
        $("#userEmail").setValue("mailtest@test.test");

        $("label[for='gender-radio-1']").click();

        $("#userNumber").setValue("8999999999");


        $("#dateOfBirthInput").click();
        $(".react-datepicker__year-select").selectOption("1992");
        $(".react-datepicker__month-select").selectOption("March");
        $(".react-datepicker__day--029").click();


        $("#subjectsInput").setValue("Hindi").pressEnter();
        $("#subjectsInput").setValue("Arts").pressEnter();
        $("#subjectsInput").setValue("Computer Science").pressEnter();

        $("label[for='hobbies-checkbox-1']").click();
        $("label[for='hobbies-checkbox-3']").click();

        $("#uploadPicture").uploadFromClasspath("images-4.jpeg");

        $("#currentAddress").setValue("Нижний Тагил, Улица Вязовская 14");


        $("#state").click();
        $("#react-select-3-input").setValue("Rajasthan").pressEnter();
        $("#city").click();
        $("#react-select-4-input").setValue("Jaipur").pressEnter();

        $("#submit").click();


        $("#example-modal-sizes-title-lg").shouldHave(text("Thanks for submitting the form"));

        $(".table-responsive").
                shouldHave(
                        text("Саша Смирнов"),
                        text("mailtest@test.test"),
                        text("Male"),
                        text("8999999999"),
                        text("29 March,1992"),
                        text("Hindi, Arts, Computer Science"),
                        text("Sports, Music"),
                        text("images-4.jpeg"),
                        text("Нижний Тагил, Улица Вязовская 14"),
                        text("Rajasthan Jaipur"));


    }
}