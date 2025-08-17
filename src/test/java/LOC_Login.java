import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LOC_Login {
    WebDriver driver;

    private By usernameLoc = By.name("username");
    private By PasswordLoc = By.id("password");
    private By LoginButtonLoc = By.className("signup--btn");

    public LOC_Login(WebDriver D) {
        this.driver = D;
    }

    void user_name(String s) {
        driver.findElement(usernameLoc).sendKeys(s);
    }

    void Password(String s) {
        driver.findElement(PasswordLoc).sendKeys(s);
    }

    void Button() {
        driver.findElement(LoginButtonLoc).click();
    }

}
