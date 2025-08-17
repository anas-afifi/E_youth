import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class Reset_password {
    ChromeDriver driver;
    WebDriverWait Expwait;
    LanguageSetup_Loc Language_Loc;
    ResetPassword_Loc reset_Loc;

    @BeforeMethod
    void setup() {

        driver = new ChromeDriver();
        driver.get("https://eyouthlearning.com/signin?redirect=/");
        Language_Loc = new LanguageSetup_Loc(driver);
        reset_Loc = new ResetPassword_Loc(driver);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @Test()
    void Reset_01() {
        Expwait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Expwait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("svg[data-testid=\"LanguageIcon\"]")));
        Language_Loc.L_icon();
        Language_Loc.L_type();
        reset_Loc.R_password();
        reset_Loc.Email("anas.kamel.afifi@gmail.com");
        reset_Loc.Get_pass_button();
    }

    @Test()
    void Reset_02() {
        Expwait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Expwait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("svg[data-testid=\"LanguageIcon\"]")));
        Language_Loc.L_icon();
        Language_Loc.L_type();
        reset_Loc.R_password();
        reset_Loc.Email("anas11111@gmail.com");
        reset_Loc.Get_pass_button();

    }

}
