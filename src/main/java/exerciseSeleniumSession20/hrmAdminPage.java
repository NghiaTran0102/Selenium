package exerciseSeleniumSession20;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.HashMap;
import java.util.Map;

public class hrmAdminPage {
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
        driver.get("https://opensource-demo.orangehrmlive.com/");
        Thread.sleep(5000);

        //chay test login
        WebElement txtUsername = driver.findElement(By.name("username"));
        txtUsername.sendKeys("Admin");
        Thread.sleep(3000);
        WebElement txtPassword = driver.findElement(By.name("password"));
        txtPassword.sendKeys("admin123");
        Thread.sleep(3000);
        WebElement btnLogin = driver.findElement(By.xpath("//button[@type='submit']"));
        btnLogin.click();
        Thread.sleep(5000);

        //vị trí Admin
        WebElement lnkAdmin = driver.findElement(By.xpath("//a[contains(@class,'oxd-main-menu-item') and contains(@href,'viewAdminModule')]"));
        lnkAdmin.click();
        Thread.sleep(5000);

        //vị trí username
        WebElement txtUserNam = driver.findElement(By.xpath("//label[normalize-space()='Username']/following::input[1]"));
        txtUserNam.sendKeys("12345");
        Thread.sleep(5000);

        //vị trí Emloyee Name
        WebElement txtEmployeeName = driver.findElement(By.xpath("//label[normalize-space()='Employee Name']/following::input[1]"));
        txtEmployeeName.sendKeys("Trần Văn Nghĩa");
        Thread.sleep(5000);

        //vị trí nút reset
        WebElement btnReset = driver.findElement(By.xpath("//button[@type='button' and contains(@class,'oxd-button') and normalize-space()='Reset']"));
        btnReset.click();
        Thread.sleep(5000);

        //vị trí nút search
        WebElement btnSearch = driver.findElement(By.xpath("//button[@type='submit' and contains(@class,'oxd-button') and normalize-space()='Search']"));
        btnSearch.click();
        Thread.sleep(5000);

        //vị trí của user management
        WebElement lnkUserManagement = driver.findElement(By.xpath("//span[contains(@class,'oxd-topbar-body-nav-tab-item') and normalize-space()='User Management']"));
        lnkUserManagement.click();
        Thread.sleep(5000);

        //vị trí text trong cột username của bảng dữ liệu
/*      WebElement txtInColUserName = driver.findElement(By.xpath("//div[@role='cell' and contains(@class,'oxd-table-cell')][normalize-space()='FMLName']"));
        txtInColUserName.click();
        Thread.sleep(5000);
        */

        //vị trí text trong cột user role của bảng dữ liệu
/*      WebElement txtInColUserRole = driver.findElement(By.xpath("(//div[@role='cell' and contains(@class,'oxd-table-cell')][normalize-space()='ESS'])[1]"));
        txtInColUserRole.click();
        Thread.sleep(5000);
        */

        //vị trí icon xóa trong bảng dữ liệu
        WebElement iconDelete = driver.findElement(By.xpath("//button[contains(@class,'oxd-table-cell-action-space')][.//i[contains(@class,'bi-trash')]]"));
        iconDelete.click();
        WebElement btnConfirmDelete = driver.findElement(By.xpath("//button[@type='button' and contains(@class,'oxd-button') and normalize-space()='No, Cancel']"));
        btnConfirmDelete.click();
        Thread.sleep(5000);

        //vị trí nút edit trong bảng dữ liệu
        WebElement btnEdit = driver.findElement(By.xpath("//i[contains(@class,'oxd-icon bi-pencil-fill')]"));
        btnEdit.click();


        //vị trí PIM
        WebElement lnkPIM = driver.findElement(By.xpath("//a[contains(@class,'oxd-main-menu-item') and contains(@href,'viewPimModule')]"));
        lnkPIM.click();
        Thread.sleep(5000);

        //vị trí Leave
        WebElement lnkLeave = driver.findElement(By.xpath("//a[contains(@class,'oxd-main-menu-item') and contains(@href,'viewLeaveModule')]"));
        lnkLeave.click();
        Thread.sleep(5000);
        driver.quit();

    }
}
