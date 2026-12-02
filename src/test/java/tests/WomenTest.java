
package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import pages.HomePage;
import pages.WomenPage;

public class WomenTest {

    WebDriver driver;


    @BeforeMethod
    public void setUp() {

    	System.setProperty("webdriver.edge.driver",
                "C:\\Users\\0riya\\Downloads\\edgedriver_win64\\msedgedriver.exe");

        driver = new EdgeDriver();
        driver.manage().window().maximize();
    }

 
    @Test
    public void testWomen() throws InterruptedException {

        HomePage home = new HomePage(driver);
        WomenPage women = new WomenPage(driver);

     
        home.openHomePage();
        Thread.sleep(2000);

    
        home.searchWebsite("Women");
        Thread.sleep(3000);

        System.out.println("Search completed");

      
        home.clickSearchResult("Women");
        Thread.sleep(3000);

       
        System.out.println("Current URL: "
                + driver.getCurrentUrl());

        System.out.println("Page Title: "
                + driver.getTitle());

       
        Assert.assertTrue(
                women.checkScholarshipDonation(),
                "Scholarship Donation link not displayed");

       
        Assert.assertTrue(
                women.checkJoinWomen(),
                "Join Women link not displayed");

        
        Assert.assertTrue(
                women.getPageTitle().replace("-", " ").contains(
                        "Women for A&M Texarkana"),
                "Incorrect page title");
        
        System.out.println("Women links verified");
        System.out.println("Test Case 4 Passed!");

        Thread.sleep(3000);
    }

  
    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}
