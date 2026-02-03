package dockerdemo1;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import io.github.bonigarcia.wdm.WebDriverManager;

public class DocDemo {

    public static WebDriver driver;

    public static void main(String args[]) {

        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        

        driver = new ChromeDriver(options);
        driver.get("https://www.google.com/");
        
        driver.close(); 
    }
}
    
