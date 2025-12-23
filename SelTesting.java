import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.List;
public class SelTesting {
    static WebDriver driver;
    public static void main(String[] args) throws InterruptedException {
        driver = new ChromeDriver();
        driver.get("https://www.yatra.com/");
        driver.manage().window().maximize();
        click("//span[contains(@class,'style_cross')]/img");
        Thread.sleep(2000);
        click("//p[@title='New Delhi']");
        sendKeys("//input[contains(@class,'MuiInputBase-input')]", "Chennai");
        selectCity("Chennai");
        Thread.sleep(2000);
        click("//p[@title='Mumbai']");
        sendKeys("//input[contains(@class,'MuiInputBase-input')]", "Hyderabad");
        selectCity("Hyderabad");
        Thread.sleep(2000);
        click("//div[contains(@class,'css-13lub7m')]");
        click("(//span[text()='26'])[2]");
        click("//button[text()='Search']");
        Thread.sleep(30000);
        List<WebElement> flights = driver.findElements(By.xpath("//div[contains(@class,'flight-det')]"));
        System.out.println("Available Flights: " + flights.size());
        WebElement bookNow = driver.findElement(By.xpath("(//button[text()='Book Now'])[2]/.."));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", bookNow);
        Thread.sleep(2000);
        js.executeScript("arguments[0].click();", bookNow);
        Thread.sleep(3000);
        driver.quit();
    }
    static void click(String xpath) {
        driver.findElement(By.xpath(xpath)).click();
    }
    static void sendKeys(String xpath, String value) {
        driver.findElement(By.xpath(xpath)).clear();
        driver.findElement(By.xpath(xpath)).sendKeys(value);
    }
    static void selectCity(String cityName) {
        driver.findElement(By.xpath("//div[@class='fw-600 mb-0']/span[text()='" + cityName + "']")).click();
    }
}
