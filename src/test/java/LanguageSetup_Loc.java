import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LanguageSetup_Loc {
    WebDriver driver;

    private By Language_Icon = By.cssSelector("svg[data-testid=\"LanguageIcon\"]");
    private By Language_Type = By.xpath("//div[.=\"English\"]");

    public LanguageSetup_Loc(WebDriver D) {
        this.driver = D;
    }

    void L_icon() {
        driver.findElement(Language_Icon).click();
    }

    void L_type() {
        driver.findElement(Language_Type).click();
    }
}
