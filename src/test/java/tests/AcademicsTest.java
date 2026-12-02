
package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import pages.HomePage;
import pages.ComputerSciencePage;
import pages.VisitUsPage;

public class AcademicsTest {

    WebDriver driver;

    
    @BeforeMethod
    public void setUp() {

    	System.setProperty("webdriver.edge.driver",
                "C:\\Users\\0riya\\Downloads\\edgedriver_win64\\msedgedriver.exe");
    

        driver = new EdgeDriver();
        driver.manage().window().maximize();
    }

   
    @Test
    public void testAcademics() throws InterruptedException {

        HomePage home = new HomePage(driver);
        ComputerSciencePage computer =
                new ComputerSciencePage(driver);
        VisitUsPage visit = new VisitUsPage(driver);

       
        home.openHomePage();
        Thread.sleep(2000);

      
     home.hoverAcademics();
     Thread.sleep(2000);

   
     home.clickAcademics();
     Thread.sleep(3000);

   
     Assert.assertTrue(home.checkUndergraduate(),
             "Undergraduate Programs not displayed");

     Assert.assertTrue(home.checkGraduate(),
             "Graduate Programs not displayed");

     Assert.assertTrue(home.checkDoctorate(),
             "Doctorate Program not displayed");

     Assert.assertTrue(home.checkOnline(),
             "Online Programs not displayed");

     System.out.println("Academics links verified");


        
        home.clickComputerScienceLearnMore();
        Thread.sleep(3000);
        
        System.out.println("Current URL: " + driver.getCurrentUrl());
        System.out.println("Page Title: " + driver.getTitle());

       
        Assert.assertTrue(computer.checkAccreditation(),
                "Accreditation not displayed");

        Assert.assertTrue(computer.checkFaculty(),
                "Faculty not displayed");

        Assert.assertTrue(computer.checkApplyHere(),
                "Apply Here not displayed");

        Assert.assertTrue(computer.checkVisitUs(),
                "Visit Us not displayed");

        System.out.println("Computer Science links verified");

       
        computer.clickVisitUs();
        Thread.sleep(3000);

      
        Assert.assertTrue(visit.checkUpcomingEvents(),
                "Upcoming Events not displayed");

        Assert.assertTrue(visit.checkCampusTour(),
                "Campus Tour not displayed");

        Assert.assertTrue(visit.checkVirtualTour(),
                "Virtual Tour not displayed");

      
        Assert.assertTrue(
                visit.getPageTitle().contains("Visit Us"),
                "Incorrect page title");

        System.out.println("Visit Us links verified");

        System.out.println("Test Case 3 Passed!");

        Thread.sleep(3000);
    }

   
    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}
