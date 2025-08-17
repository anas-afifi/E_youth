import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ResetPassword_Loc {
    WebDriver driver;
    private By ResetPassword = By.xpath("(//span[@class=\"text-primary forget text-end mt-1\"])[1]");
    private By Email = By.xpath("(//input[@class=\"MuiInputBase-input MuiInput-input muiltr-mnn31\"])[1]");
    private By GetPasswordButton = By.xpath("(//button[@class=\"btn btn-primary border\"])[1]");

    public ResetPassword_Loc(WebDriver D) {
        this.driver = D;
    }

    void R_password (){
        driver.findElement(ResetPassword).click();
    }
    void Email (String s ){
        driver.findElement(Email).sendKeys(s);
    }
    void Get_pass_button (){
        driver.findElement(GetPasswordButton).click();
    }

}
