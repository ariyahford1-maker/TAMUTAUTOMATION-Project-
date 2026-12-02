
package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class BrowserTest {

    @Test
    public void openWebsite() throws Exception {

        WebDriver driver = null;

        try {
            System.out.println("Step 1: Setting driver location");

            System.setProperty("webdriver.edge.driver",
                    "C:\\Users\\0riya\\Downloads\\edgedriver_win64\\msedgedriver.exe");

            System.out.println("Step 2: Opening Edge");

            driver = new EdgeDriver();

            System.out.println("Step 3: Maximizing window");

            driver.manage().window().maximize();

            System.out.println("Step 4: Opening TAMUT website");

            driver.get("https://tamut.edu");

            System.out.println(driver.getTitle());

            Thread.sleep(5000);

        } catch (Exception e) {

            
            System.out.println("ERROR: " + e.getMessage());
            e.printStackTrace();
            throw e;

        } finally {

            
            if (driver != null) {
                driver.quit();
            }
        }
    }
}
