package com.NguyenHoangPhiTuyet.tests;

import com.NguyenHoangPhiTuyet.base.BaseTest;
import com.NguyenHoangPhiTuyet.pages.EmployeePage;
import com.NguyenHoangPhiTuyet.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AddEmployeeTest extends BaseTest {

    @Test
    public void addEmployee_shouldCreateEmployeeSuccessfully() {
        LoginPage loginPage = new LoginPage(driver, wait);
        EmployeePage employeePage = new EmployeePage(driver, wait);

        loginPage.open();
        loginPage.login("Admin", "admin123");

        employeePage.goToAddEmployeePage();
        employeePage.addEmployee("Test", "Automation");

        Assert.assertTrue(
                employeePage.isEmployeeCreated(),
                "Employee should be created successfully"
        );
    }
}
