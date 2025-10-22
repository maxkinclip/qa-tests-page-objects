package tests;

import org.junit.jupiter.api.Test;
import pages.TextBoxPage;

public class TextBoxTests extends TestBase {

    TextBoxPage textBoxPage = new TextBoxPage();

    @Test
    void fillFormTest() {
        textBoxPage.openPage()
                .setFullName("Саша Смирнов")
                .setUserEmail("mailtest@test.test")
                .setCurrentAddress("New street 1")
                .setPermanentAddress("New street 2")
                .submitTextBoxPage();

        textBoxPage.verifyResults("Саша Смирнов",
                "mailtest@test.test",
                "New street 1",
                "New street 2");

    }
}