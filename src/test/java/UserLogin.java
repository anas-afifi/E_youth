import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class UserLogin {
    ChromeDriver driver;
    LOC_Login Loc;

    @BeforeMethod
    void setup() {
        driver = new ChromeDriver();
        Loc = new LOC_Login(driver);
        driver.get("https://eyouthlearning.com/signin?redirect=/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    //    Valid Login
    @Test()
    void Login_01() {
        Loc.user_name("anas.kamel.afifi@gmail.com");
        Loc.Password("12345678");
        Loc.Button();
        boolean x = driver.findElement(By.className("introduction_p_intro_font__3F47Z")).isDisplayed();
        Assert.assertTrue(x, "test case is faild ");

    }

    //    invalid login
    @Test()
    void Login_02() {
        Loc.user_name("anas.afifi@gmail.com");
        Loc.Password("87456132");
        Loc.Button();
        boolean x = driver.findElement(By.className("muirtl-1xsto0d")).isDisplayed();
        Assert.assertTrue(x, "test case is faild");
    }


}