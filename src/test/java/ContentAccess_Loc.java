import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ContentAccess_Loc {
    WebDriver driver;
    private By List = By.xpath("(//button[@class=\"MuiButtonBase-root MuiButton-root MuiButton-text MuiButton-textPrimary MuiButton-sizeMedium MuiButton-textSizeMedium navbar_profile_btn__7+NVy bg-light border-button rounded p-1 muiltr-1ujsas3\"])[2]");
    private By myCourses = By.xpath("(//li[@class=\"MuiButtonBase-root MuiMenuItem-root MuiMenuItem-gutters fs-5 muiltr-1km1ehz\"])[1]");
    private By view = By.xpath("(//button[@class=\"btn btn-primary btn-mycourses res-btn mb-3\"])[1]");
    private By progress = By.xpath("(//a[@class=\"nav-item flex-shrink-0 nav-link text-primary align-items-center\"])[1]");
    private By showall = By.xpath("(//button[@class=\"btn btn-outline-primary btn-block\"])[1]");

    public ContentAccess_Loc(WebDriver D) {
        this.driver = D;
    }

    void ListButton() {
        driver.findElement(List).click();
    }

    void MyCoursesButton() {
        driver.findElement(myCourses).click();
    }

    void ViewContentButton() {
        driver.findElement(view).click();
    }

    void Progress() {
        driver.findElement(progress).click();
    }

    void showAllButton() {
        driver.findElements(showall);
    }

}
