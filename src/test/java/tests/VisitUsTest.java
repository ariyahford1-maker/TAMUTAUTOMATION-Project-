
package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import pages.HomePage;
import pages.VisitUsPage;

public class VisitUsTest {

    WebDriver driver;

    
    @BeforeMethod
    public void setUp() {

    	System.setProperty("webdriver.edge.driver",
                "C:\\Users\\0riya\\Downloads\\edgedriver_win64\\msedgedriver.exe");

        driver = new EdgeDriver();
        driver.manage().window().maximize();
    }

    
    @Test
    public void testVisitUs() throws InterruptedException {

        HomePage home = new HomePage(driver);
        VisitUsPage visit = new VisitUsPage(driver);

       
        home.openHomePage();
        Thread.sleep(2000);

       
        home.hoverAbout();
        Thread.sleep(2000);

        
        home.clickVisitUs();
        Thread.sleep(3000);

        
        Assert.assertTrue(visit.checkUpcomingEvents());
        Assert.assertTrue(visit.checkCampusTour());
        Assert.assertTrue(visit.checkVirtualTour());

      
        Assert.assertTrue(
                visit.getPageTitle().contains("Visit Us"));

        System.out.println("Test Case 1 Passed!");

        Thread.sleep(3000);
    }

   
    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}
