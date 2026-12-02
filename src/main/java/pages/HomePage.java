
package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.interactions.Actions;

public class HomePage {

    WebDriver driver;

 
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

  
    public void openHomePage() {
        driver.get("https://tamut.edu");
    }

   


    public void hoverAbout() {
        Actions actions = new Actions(driver);

        actions.moveToElement(
                driver.findElement(By.linkText("About"))
        ).perform();
    }

    
    public void clickVisitUs() {
        driver.findElement(
                By.linkText("Visit Us")).click();
    }

   

    
    public void searchWebsite(String keyword) {

        WebElement searchBox = driver.findElement(
                By.xpath("//input[@type='search']"));

        searchBox.click();
        searchBox.clear();
        searchBox.sendKeys(keyword);
        searchBox.sendKeys(Keys.ENTER);
    }

 
    public void clickSearchResult(String keyword) {
        driver.findElement(
                By.partialLinkText(keyword)).click();
    }

    

    
    public void hoverAcademics() {

        Actions actions = new Actions(driver);

        actions.moveToElement(
                driver.findElement(By.linkText("Academics"))
        ).perform();
    }

    
    public void clickAcademics() {
        driver.findElement(
                By.linkText("Academics")).click();
    }

   
    public boolean checkUndergraduate() {
        return driver.findElement(
                By.partialLinkText("Undergraduate Programs"))
                .isDisplayed();
    }



 
    public boolean checkGraduate() {
     return driver.findElement(
             By.xpath("//a[contains(normalize-space(.), 'Graduate Programs')]"))
             .isDisplayed();
 }

    

    
    public boolean checkDoctorate() {
        return driver.findElement(
                By.partialLinkText("Doctorate Program"))
                .isDisplayed();
    }

    
    public boolean checkOnline() {
        return driver.findElement(
                By.partialLinkText("Online Programs"))
                .isDisplayed();
    }

    
    public void clickComputerScienceLearnMore() {

        WebElement learnMore = driver.findElement(
                By.xpath("//*[contains(normalize-space(text()),"
                        + "'Computer Science, B.S.')]"
                        + "/following::a[contains(.,'Learn More')][1]"));

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",
                learnMore);

        learnMore.click();
        
    }
        
        

    
     public void clickAlumni() {

         driver.findElement(
                 By.linkText("Alumni & Friends")).click();
     }

}
