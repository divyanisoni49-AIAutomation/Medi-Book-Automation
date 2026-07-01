package org.example;

import Pages.AppointmentPage;
import Pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Main {
    public static void main(String[] args) {
        // Set up WebDriver
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            // Navigate to the application
            driver.get("https://katalon-demo-cura.herokuapp.com/");

            // Perform login actions
            LoginPage loginPage = new LoginPage(driver);
            loginPage.GoTo();
            loginPage.LoginApplication("John Doe", "ThisIsNotAPassword");

            // Perform appointment actions
            AppointmentPage appointmentPage = new AppointmentPage(driver);
            appointmentPage.BookAppointment("Facility Name", true, "Medicaid", "2026-07-01", "Follow-up appointment");
        } finally {
            // Close the browser
            driver.quit();
        }
    }
}
