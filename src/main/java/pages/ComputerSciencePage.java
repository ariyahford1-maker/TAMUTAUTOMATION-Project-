
package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;

public class ComputerSciencePage {

    WebDriver driver;

   
    public ComputerSciencePage(WebDriver driver) {
        this.driver = driver;
    }

   
    public boolean checkAccreditation() {
        return driver.findElement(
                By.linkText("Accreditation")).isDisplayed();
    }

   
    public boolean checkFaculty() {
        return driver.findElement(
                By.linkText("Faculty")).isDisplayed();
    }

   
    public boolean checkApplyHere() {
    	return driver.findElement(
                By.xpath("//a[normalize-space()='Apply Here' or "
                        + "normalize-space()='Apply to A&M Texarkana Today']"))
                .isDisplayed();
        
    }

 

 
 public boolean checkVisitUs() {

     for (org.openqa.selenium.WebElement link :
             driver.findElements(By.linkText("Visit Us"))) {

         if (link.isDisplayed()) {
             return true;
         }
     }

     return false;
 }

 
 public void clickVisitUs() {

     for (org.openqa.selenium.WebElement link :
             driver.findElements(By.linkText("Visit Us"))) {

         if (link.isDisplayed()) {
             link.click();
             return;
         }
     }

     throw new org.openqa.selenium.NoSuchElementException(
             "No visible Visit Us link found");
 
 }
}

