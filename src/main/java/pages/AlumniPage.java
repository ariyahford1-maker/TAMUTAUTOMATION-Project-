
package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;

public class AlumniPage {

    WebDriver driver;

    public AlumniPage(WebDriver driver) {
        this.driver = driver;
    }

   
    public boolean checkAlumniBrick() {

        return driver.findElement(
                By.partialLinkText("Order Alumni Brick"))
                .isDisplayed();
    }

   
    public boolean checkJoinAssociation() {

        for (WebElement link : driver.findElements(
                By.partialLinkText("Join the Alumni Association"))) {

            if (link.isDisplayed()) {
                return true;
            }
        }

        return false;
    }

   
    public boolean checkUpdateInformation() {

        return driver.findElement(
                By.partialLinkText("Update Alumni Information"))
                .isDisplayed();
    }

 
    public boolean checkWomen() {

        return driver.findElement(
                By.partialLinkText("Women for A&M"))
                .isDisplayed();
    }

   
    public void clickWomen() {

        driver.findElement(
                By.partialLinkText("Women for A&M"))
                .click();
    }
}

