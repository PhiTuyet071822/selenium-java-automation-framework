package com.NguyenHoangPhiTuyet.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class EmployeePage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Menu
    private By pimMenu = By.xpath("//span[text()='PIM']");
    private By addEmployeeMenu = By.xpath("//a[text()='Add Employee']");

    // Form
    private By firstNameInput = By.name("firstName");
    private By lastNameInput = By.name("lastName");
    private By saveButton = By.xpath("//button[@type='submit']");

    // Verify
    private By personalDetailsHeader = By.xpath("//h6[text()='Personal Details']");

    public EmployeePage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void goToAddEmployeePage() {
        wait.until(ExpectedConditions.elementToBeClickable(pimMenu)).click();
        wait.until(ExpectedConditions.elementToBeClickable(addEmployeeMenu)).click();
    }

    public void addEmployee(String firstName, String lastName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameInput)).sendKeys(firstName);
        driver.findElement(lastNameInput).sendKeys(lastName);
        driver.findElement(saveButton).click();
    }

    public boolean isEmployeeCreated() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(personalDetailsHeader));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
