package tests;

import org.junit.jupiter.api.Test;
import pages.RegistrationPage;


public class RegistrationFormTests extends TestBase {

    RegistrationPage registrationPage = new RegistrationPage();

    @Test
    void SuccessfulRegistrationFormTest() {
        registrationPage.openPage()
                .removeBanner()
                .setFirstName("Саша")
                .setLastName("Смирнов")
                .setEmail("mailtest@test.test")
                .setGender("Male")
                .setUserNumber("8999999999")
                .setDateOfBirth("29", "March", "1992")
                .setSubjects("Hindi")
                .setSubjects("Arts")
                .setSubjects("Computer Science")
                .setHobbies("Sports")
                .setPicture("images-4.jpeg")
                .setCurrentAddress("New address 1")
                .setStateAndCity("Rajasthan", "Jaipur")
                .submitPracticeForm();

        registrationPage.verifyResultsAppears()
                .checkResult("Student Name", "Саша Смирнов")
                .checkResult("Student Email", "mailtest@test.test")
                .checkResult("Gender", "Male")
                .checkResult("Mobile", "8999999999")
                .checkResult("Date of Birth", "29 March,1992")
                .checkResult("Subjects", "Hindi, Arts, Computer Science")
                .checkResult("Hobbies", "Sports")
                .checkResult("Picture", "images-4.jpeg")
                .checkResult("Address", "New address 1")
                .checkResult("State and City", "Rajasthan Jaipur");

    }

    @Test
    void successMinFormTest() {

        registrationPage.openPage()
                .setFirstName("Cаша")
                .setLastName("Смирнов")
                .setEmail("mailtest@test.test")
                .setGender("Male")
                .setUserNumber("8999999999")
                .submitPracticeForm();

        registrationPage.verifyResultsAppears()
                .checkResult("Student Name", "Cаша Смирнов")
                .checkResult("Student Email", "mailtest@test.test")
                .checkResult("Gender", "Male")
                .checkResult("Mobile", "8999999999");
    }

    @Test
    void negativeMinFormTest() {

        registrationPage.openPage()
                .setFirstName("Саша")
                .setLastName("Смирнов")
                .setGender("Male")
                .setUserNumber("")
                .submitPracticeForm();

        registrationPage.verifyNegativeResultsAppears();




    }
}
