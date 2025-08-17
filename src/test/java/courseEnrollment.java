import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class courseEnrollment {
    ChromeDriver driver;
    LOC_Login Loc;
    WebDriverWait Expwait;
    C_enrollmentLoc CEloc;
    LanguageSetup_Loc Language_Loc ;
    @BeforeMethod
    void setup() {

        driver = new ChromeDriver();
        Language_Loc = new LanguageSetup_Loc(driver);
        Loc = new LOC_Login(driver);
        CEloc = new C_enrollmentLoc(driver);


        driver.get("https://eyouthlearning.com/signin?redirect=/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }


    @Test()
    void Course_enroll_01() {
        Expwait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Expwait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("svg[data-testid=\"LanguageIcon\"]")));
        Language_Loc.L_icon();
        Language_Loc.L_type();

        Loc.user_name("anas.kamel.afifi@gmail.com");
        Loc.Password("12345678");
        Loc.Button();
        Expwait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//button[@class=\"btn test2 d-flex justify-content-center align-items-center gap-1 btn-primary  \"])[1]")));

        CEloc.course_button();
        CEloc.free_button();
        CEloc.Enroll_Button();

        boolean x = driver.findElement(By.xpath("(//button[@class=\"btn btn-success my-2\"])")).isDisplayed();
        Assert.assertTrue(x);

    }

    @Test()
    void Course_enroll_02() {
        Expwait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Expwait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("svg[data-testid=\"LanguageIcon\"]")));
        Language_Loc.L_icon();
        Language_Loc.L_type();

        Loc.user_name("anas.kamel.afifi@gmail.com");
        Loc.Password("12345678");
        Loc.Button();
        Expwait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("(//button[@class=\"btn test2 d-flex justify-content-center align-items-center gap-1 btn-primary  \"])[1]")));

        CEloc.course_button();
        CEloc.En_B_paid();
        CEloc.process_Button();

        boolean x = driver.findElement(By.className("fawryCodeLogo")).isDisplayed();
        Assert.assertTrue(x);


    }

}
