package com.demoqa.tests;

import com.codeborne.selenide.Configuration;
import com.demoqa.pages.PracticeFormPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeOptions;

import static com.codeborne.selenide.Selenide.open;
import static org.assertj.core.api.Assertions.assertThat;

public class PracticeFormTest {

    @BeforeAll
    static void beforeAll() {
        WebDriverManager.chromedriver().setup();

        // Настройки Selenide
        Configuration.browser = "chrome";           // использовать Chrome
        Configuration.browserSize = "1920x1080";    // вместо startMaximized
        Configuration.timeout = 10000;
        Configuration.baseUrl = "https://demoqa.com";
        Configuration.pageLoadStrategy = "eager";
        Configuration.headless = false;
        Configuration.holdBrowserOpen = true;

        // Chrome options (часто нужен аргумент remote-allow-origins для новых chromedriver)
        ChromeOptions options = new ChromeOptions();
        options.addArguments(
                "--remote-allow-origins=*",
                "--disable-gpu",
                "--disable-dev-shm-usage",
                "--no-sandbox",
                "--disable-software-rasterizer"
        );
        Configuration.browserCapabilities = options;
    }

    @Test
    void positivePracticeFormTest_minimalFields() {
        PracticeFormPage page = new PracticeFormPage();
        page.openPage();

        String firstName = "Ivan";
        String lastName = "Petrov";
        String gender = "Male";
        String mobile = "9123456789";

        page.setFirstName(firstName);
        page.setLastName(lastName);
        page.setGender(gender);
        page.setMobile(mobile);

        page.submitForm();

        var actual = page.getSubmissionResults();

        assertThat(actual).containsEntry("Student Name", firstName + " " + lastName);
        assertThat(actual).containsEntry("Gender", gender);
        assertThat(actual).containsEntry("Mobile", mobile);
    }
}