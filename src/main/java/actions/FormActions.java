package actions;

import pages.FormPage;

public class FormActions {
    FormPage formPage;

    public FormActions(FormPage formPage) {
        this.formPage = formPage;
    }

    public void fillBasicDetails(String name, String email, String phone, String address) {
        formPage.nameField().sendKeys(name);
        formPage.emailField().sendKeys(email);
        formPage.phoneField().sendKeys(phone);
        formPage.addressField().sendKeys(address);
    }

    public void selectGender(String gender) {
        if (gender.equalsIgnoreCase("male")) formPage.genderMale().click();
        else formPage.genderFemale().click();
    }

    public void selectDays(String... days) {
        for (String day : days) {
            if (day.equalsIgnoreCase("monday")) formPage.dayMonday().click();
            if (day.equalsIgnoreCase("friday")) formPage.dayFriday().click();
        }
    }

    public void selectCountry(String country) {
        formPage.countryDropdown().selectByVisibleText(country);
    }

    public void selectColors(String... colors) {
        for (String color : colors) {
            formPage.colorsMultiSelect().selectByVisibleText(color);
        }
    }

    public void selectAnimal(String animal) {
        formPage.sortedListDropdown().selectByVisibleText(animal);
    }

    public void enterDates(String dp1, String dp2, String start, String end) {
        formPage.datePicker1().sendKeys(dp1);
        formPage.datePicker2().sendKeys(dp2);
        formPage.datePicker3Start().sendKeys(start);
        formPage.datePicker3End().sendKeys(end);
    }

    public void uploadSingleFile(String path) {
        formPage.uploadSingleFile().sendKeys(path);
    }

    public void uploadMultipleFiles(String... paths) {
        for (String path : paths) {
            formPage.uploadMultipleFiles().sendKeys(path);
        }
    }

    public void submitForm() {
        formPage.submitButton().click();
    }
}

