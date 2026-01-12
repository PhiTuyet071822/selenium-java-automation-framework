package com.NguyenHoangPhiTuyet.tests;

import com.NguyenHoangPhiTuyet.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SmokeTest extends BaseTest {

    @Test
    public void openSite_shouldHaveTitle() {
        driver.get("https://opensource-demo.orangehrmlive.com/");
        Assert.assertTrue(driver.getTitle() != null && !driver.getTitle().isBlank());
    }
}
