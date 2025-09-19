package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class FormPage {
    WebDriver driver;

    public FormPage(WebDriver driver) {
        this.driver = driver;
    }

    // Text Fields 
    public WebElement nameField() { 
        WebElement name = driver.findElement(By.id("name")); 
        return name; 
    }

    public WebElement emailField() { 
        WebElement email = driver.findElement(By.id("email")); 
        return email; 
    }

    public WebElement phoneField() { 
        WebElement phone = driver.findElement(By.id("phone")); 
        return phone; 
    }

    public WebElement addressField() { 
        WebElement address = driver.findElement(By.id("textarea")); 
        return address; 
    }

    // Gender 
    public WebElement genderMale() { 
        WebElement male = driver.findElement(By.id("male")); 
        return male; 
    }

    public WebElement genderFemale() { 
        WebElement female = driver.findElement(By.id("female")); 
        return female; 
    }

    //  Days --
    public WebElement daySunday() { 
        WebElement sunday = driver.findElement(By.id("sunday")); 
        return sunday; 
    }

    public WebElement dayMonday() { 
        WebElement monday = driver.findElement(By.id("monday")); 
        return monday; 
    }

    public WebElement dayTuesday() { 
        WebElement tuesday = driver.findElement(By.id("tuesday")); 
        return tuesday; 
    }

    public WebElement dayWednesday() { 
        WebElement wednesday = driver.findElement(By.id("wednesday")); 
        return wednesday; 
    }

    public WebElement dayThursday() { 
        WebElement thursday = driver.findElement(By.id("thursday")); 
        return thursday; 
    }

    public WebElement dayFriday() { 
        WebElement friday = driver.findElement(By.id("friday")); 
        return friday; 
    }

    public WebElement daySaturday() { 
        WebElement saturday = driver.findElement(By.id("saturday")); 
        return saturday; 
    }

    //  Country 
    public Select countryDropdown() {
        Select country = new Select(driver.findElement(By.id("country"))); 
        return country; 
    }

    //Colors (Multi-Select) 
    public Select colorsMultiSelect() { 
        Select colors = new Select(driver.findElement(By.id("colors"))); 
        return colors; 
    }

    // Sorted List 
    public Select sortedListDropdown() { 
        Select animals = new Select(driver.findElement(By.id("animals"))); 
        return animals; 
    }

    // Date Pickers 
    public WebElement datePicker1() { 
        WebElement dp1 = driver.findElement(By.id("datepicker")); 
        return dp1; 
    }

    public WebElement datePicker2() { 
        WebElement dp2 = driver.findElement(By.id("txtDate")); 
        return dp2; 
    }

    public WebElement datePicker3Start() { 
        WebElement dp3Start = driver.findElement(By.id("start-date")); 
        return dp3Start; 
    }

    public WebElement datePicker3End() { 
        WebElement dp3End = driver.findElement(By.id("end-date")); 
        return dp3End; 
    }
    
    //  File Upload 
    public WebElement uploadSingleFile() { 
        WebElement file1 = driver.findElement(By.id("singleFileInput")); 
        return file1; 
    }

    public WebElement uploadMultipleFiles() { 
        WebElement file2 = driver.findElement(By.id("multipleFilesInput")); 
        return file2; 
    }

    //  Submit 
    public WebElement submitButton() { 
        WebElement submit = driver.findElement(By.className("submit-btn")); 
        return submit; 
    }
}

