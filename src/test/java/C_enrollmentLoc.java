import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class C_enrollmentLoc {
    WebDriver driver;
    private By CourseButton = By.xpath("(//div[@class=\"navbar_navigation__7dcCY\"])[1]");
    private By Free = By.id("Free");
    private By EnrollButton = By.xpath("(//button[@class=\"btn test2 d-flex justify-content-center align-items-center gap-1 btn-primary  \"])[2]");
    private By En_B_paid = By.xpath("(//button[@class=\"btn test2 d-flex justify-content-center align-items-center gap-1 btn-primary  \"])[2]");
    private By Process_Button = By.className("process-btn");

    public C_enrollmentLoc(WebDriver D) {
        this.driver = D;
    }

    void course_button() {
        driver.findElement(CourseButton).click();
    }

    void free_button() {
        driver.findElement(Free).click();
    }

    void Enroll_Button() {
        driver.findElement(EnrollButton).click();
    }

    void En_B_paid() {
        driver.findElement(En_B_paid).click();
    }

    void process_Button() {
        driver.findElement(Process_Button).click();
    }

}
