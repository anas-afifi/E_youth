import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class Content_access {
    ChromeDriver driver;
    LOC_Login Loc;
    WebDriverWait Expwait;
    ContentAccess_Loc Cloc;
    LanguageSetup_Loc Language_Loc;

    @BeforeMethod
    void setup() {
        driver = new ChromeDriver();
        Loc = new LOC_Login(driver);
        Cloc = new ContentAccess_Loc(driver);
        Language_Loc = new LanguageSetup_Loc(driver);
        driver.get("https://eyouthlearning.com/signin?redirect=/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test()
    void Content_access_01() {
        Expwait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Expwait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("svg[data-testid=\"LanguageIcon\"]")));
        Language_Loc.L_icon();
        Language_Loc.L_type();
        Loc.user_name("anas.kamel.afifi@gmail.com");
        Loc.Password("12345678");
        Loc.Button();
        Cloc.ListButton();
        Cloc.MyCoursesButton();
        Cloc.ListButton();
        Cloc.MyCoursesButton();
        Cloc.ViewContentButton();
        Cloc.showAllButton();
        driver.findElement(By.xpath("(//button[@class=\"btn btn-outline-primary btn-block\"])[1]")).click();
        boolean x = driver.findElement(By.className("text-break")).isDisplayed();
        Assert.assertTrue(x, "test case is faild ");
    }

    @Test()
    void Content_access_02() {
        Expwait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Expwait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("svg[data-testid=\"LanguageIcon\"]")));
        Language_Loc.L_icon();
        Language_Loc.L_type();
        Loc.user_name("anas.kamel.afifi@gmail.com");
        Loc.Password("12345678");
        Loc.Button();
        Cloc.ListButton();
        Cloc.MyCoursesButton();
        Cloc.ListButton();
        Cloc.MyCoursesButton();
        Cloc.ViewContentButton();
        Cloc.Progress();
        boolean x = driver.findElement(By.className("donut-hole")).isDisplayed();
        Assert.assertTrue(x);
    }

    @Test()
    void Content_access_03() {
        Expwait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Expwait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("svg[data-testid=\"LanguageIcon\"]")));
        Language_Loc.L_icon();
        Language_Loc.L_type();
        Loc.user_name("anas.kamel.afifi@gmail.com");
        Loc.Password("12345678");
        Loc.Button();
        Cloc.ListButton();
        Cloc.MyCoursesButton();
        Cloc.ListButton();
        Cloc.MyCoursesButton();
        Cloc.ViewContentButton();
        Cloc.Progress();
        boolean x = driver.findElement(By.className("pgn__card-header-title-md")).isDisplayed();
        Assert.assertTrue(x);
    }

}
