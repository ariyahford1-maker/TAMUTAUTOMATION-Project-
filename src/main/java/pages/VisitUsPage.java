
package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;

public class VisitUsPage {

    WebDriver driver;

  
    public VisitUsPage(WebDriver driver) {
        this.driver = driver;
    }

 
    public boolean checkUpcomingEvents() {
        return driver.findElement(
                By.linkText("Upcoming Events")).isDisplayed();
    }

   
    public boolean checkCampusTour() {
        return driver.findElement(
                By.linkText("Schedule a Campus Tour")).isDisplayed();
    }

  
    public boolean checkVirtualTour() {
        return driver.findElement(
                By.linkText("Virtual Tour")).isDisplayed();
    }

  
    public String getPageTitle() {
        return driver.getTitle();
    }
}
