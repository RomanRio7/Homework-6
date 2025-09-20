package com.demoqa.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class PracticeFormPage {

    private final SelenideElement firstName = $("#firstName");
    private final SelenideElement lastName = $("#lastName");
    private final SelenideElement genderMale = $x("//label[text()='Male']");
    private final SelenideElement genderFemale = $x("//label[text()='Female']");
    private final SelenideElement genderOther = $x("//label[text()='Other']");
    private final SelenideElement userNumber = $("#userNumber");
    private final SelenideElement submitButton = $("#submit");

    public void openPage() {
        open("/automation-practice-form");
        executeJavaScript("document.querySelector('#fixedban')?.remove();");
        executeJavaScript("document.querySelector('footer')?.remove();");
        firstName.should(visible);
    }

    public void setFirstName(String value) {
        firstName.should(visible).setValue(value);
    }

    public void setLastName(String value) {
        lastName.should(visible).setValue(value);
    }

    public void setGender(String gender) {
        switch (gender.toLowerCase()) {
            case "male": genderMale.scrollTo().click(); break;
            case "female": genderFemale.scrollTo().click(); break;
            case "other": genderOther.scrollTo().click(); break;
            default: throw new IllegalArgumentException("Unsupported gender: " + gender);
        }
    }

    public void setMobile(String value) {
        userNumber.should(visible).setValue(value);
    }

    private void safeClick(SelenideElement el) {
        el.scrollTo();
        try {
            el.click();
        } catch (Throwable t) {
            executeJavaScript("arguments[0].click();", el);
        }
    }

    public void submitForm() {
        safeClick(submitButton);
        $(".modal-content").should(visible);
    }

    public Map<String, String> getSubmissionResults() {
        $(".modal-content").should(visible);
        ElementsCollection rows = $$(".modal-content tbody tr");
        Map<String, String> result = new LinkedHashMap<>();
        rows.forEach(row -> {
            List<String> cells = row.$$("td").texts();
            if (cells.size() >= 2) {
                result.put(cells.get(0).trim(), cells.get(1).trim());
            }
        });
        return result;
    }
}