package com.NguyenHoangPhiTuyet.tests;

import com.NguyenHoangPhiTuyet.base.BaseTest;
import com.NguyenHoangPhiTuyet.pages.DashboardPage;
import com.NguyenHoangPhiTuyet.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void loginWithValidAccount_shouldLoginSuccessfully() {
        LoginPage loginPage = new LoginPage(driver, wait);
        DashboardPage dashboardPage = new DashboardPage(driver, wait);


        loginPage.open();
        loginPage.login("Admin", "admin123");

        Assert.assertTrue(
                dashboardPage.waitUntilDashboardVisible(),
                "Dashboard should be displayed after login"
        );
    }

    @Test
    public void loginWithInvalidPassword_shouldShowErrorMessage() {
        LoginPage loginPage = new LoginPage(driver, wait);

        loginPage.open();
        loginPage.login("Admin", "wrongpassword");

        Assert.assertTrue(
                loginPage.isErrorMessageDisplayed(),
                "Error message should be displayed when login fails"
        );

        Assert.assertEquals(
                loginPage.getErrorMessageText(),
                "Invalid credentials",
                "Error message text should be correct"
        );
    }
}
