package com.automation.blogspot.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import actions.FormActions;
import pages.FormPage;
import utils.ScreenshotUtility;

public class FormTest {
    WebDriver driver;
    FormPage formPage;
    ExtentReports extent;
    ExtentTest test;

    @BeforeTest
    public void setUp() {
        // Setup Extent Report
        ExtentSparkReporter reporter = new ExtentSparkReporter("FormTestReport.html");
        extent = new ExtentReports();
        extent.attachReporter(reporter);

        // Launch Browser
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");

        // Initialize Page
        formPage = new FormPage(driver);
    }

    @Test
    public void fillCompleteForm() {
        test = extent.createTest("Complete Form Test");

        FormActions actions = new FormActions(formPage);

        actions.fillBasicDetails("Lata Jain", "lata@example.com", "9876543210", "India");
        actions.selectGender("Female");
        actions.selectDays("Monday", "Friday");
        actions.selectCountry("India");
        actions.selectColors("Red", "Blue");
        actions.selectAnimal("Dog");
        actions.enterDates("09/03/2025", "03/09/2025", "01/08/2025", "08/09/2025");
        actions.uploadSingleFile("C:\\Users\\saksh\\Downloads\\image (4).png");
        actions.uploadMultipleFiles(
            "C:\\Users\\saksh\\Downloads\\image (5).png",
            "C:\\Users\\saksh\\Downloads\\image (2).png"
        );

        String screenshotPath = ScreenshotUtility.takeScreenshot(driver, "FilledForm");
        test.addScreenCaptureFromPath(screenshotPath);

        actions.submitForm();
        test.pass("Form submitted successfully!");
    }


    @AfterTest
    public void tearDown() {
        //driver.quit();
        extent.flush();
    }
}
