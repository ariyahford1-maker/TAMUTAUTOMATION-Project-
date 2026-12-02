
package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import pages.HomePage;
import pages.AlumniPage;
import pages.WomenPage;

public class AlumniTest {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {

        System.setProperty("webdriver.edge.driver",
                "C:\\Users\\0riya\\Downloads\\edgedriver_win64\\msedgedriver.exe");

        driver = new EdgeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void testAlumni() throws InterruptedException {

        HomePage home = new HomePage(driver);
        AlumniPage alumni = new AlumniPage(driver);
        WomenPage women = new WomenPage(driver);

       
        home.openHomePage();
        Thread.sleep(2000);

        
        home.clickAlumni();
        Thread.sleep(3000);

        System.out.println("Current URL: "
                + driver.getCurrentUrl());

        System.out.println("Page Title: "
                + driver.getTitle());

       
        Assert.assertTrue(
                alumni.checkAlumniBrick(),
                "Order Alumni Brick not displayed");

       
        boolean associationFound = alumni.checkJoinAssociation();

        if (associationFound) {

            System.out.println(
                    "Join the Alumni Association link verified");

        } else {

            System.out.println(
                    "WARNING: Join the Alumni Association "
                    + "link not found");
        }

        
        Assert.assertTrue(
                alumni.checkUpdateInformation(),
                "Update Alumni Information not displayed");

    
        Assert.assertTrue(
                alumni.checkWomen(),
                "Women link not displayed");

        System.out.println("Alumni link checks completed");

       
        alumni.clickWomen();
        Thread.sleep(3000);

       
        Assert.assertTrue(
                women.checkScholarshipDonation(),
                "Scholarship Donation not displayed");

       
        Assert.assertTrue(
                women.checkJoinWomen(),
                "Join Women link not displayed");

     
        Assert.assertTrue(
                women.getPageTitle().replace("-", " ").contains(
                        "Women for A&M Texarkana"),
                "Incorrect page title");

        System.out.println("Women links verified");

        Thread.sleep(3000);

     
        Assert.assertTrue(
                associationFound,
                "Join the Alumni Association link not found");

        System.out.println("Test Case 5 Passed!");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}
