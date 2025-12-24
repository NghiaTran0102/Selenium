package bussomni;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.HashMap;
import java.util.Map;

public class login {
    static void main(String[] args) throws InterruptedException {
        ChromeOptions options = new ChromeOptions();

        //disable automation bar
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.setExperimentalOption("useAutomationExtension", false);

        // Disable password save dialog
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", prefs);

        //khởi tao WebDriver
        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://bussomni.voip24h.vn/");
        Thread.sleep(5000);

        //chay test login o day
        WebElement txtUsername = driver.findElement(By.name("email"));
        txtUsername.sendKeys("admin.bussomni@voip24h.vn");
        Thread.sleep(3000);
        WebElement txtPassword = driver.findElement(By.name("password"));
        txtPassword.sendKeys("admin.bussomni@voip24h.vn");
        Thread.sleep(3000);
        WebElement btnLogin = driver.findElement(By.xpath("//button[@type='submit']"));
        btnLogin.click();
        Thread.sleep(5000);


        driver.quit();
    }
}
