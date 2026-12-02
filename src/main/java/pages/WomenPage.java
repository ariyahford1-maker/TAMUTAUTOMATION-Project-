
package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;

public class WomenPage {

    WebDriver driver;


    public WomenPage(WebDriver driver) {
        this.driver = driver;
    }


    public boolean checkScholarshipDonation() {

        return driver.findElement(
                By.partialLinkText("Make a Scholarship Donation"))
                .isDisplayed();
    }

    
    public boolean checkJoinWomen() {

        return driver.findElement(
                By.partialLinkText("Join Women for"))
                .isDisplayed();
    }

    
    public String getPageTitle() {
        return driver.getTitle();
    }
}
