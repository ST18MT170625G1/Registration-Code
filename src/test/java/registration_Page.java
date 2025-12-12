import org.example.LoginPage;
import org.example.UtilityClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.FileNotFoundException;


public class registration_Page {




        public WebDriver driver;

    @BeforeMethod
    public void setup() throws InterruptedException {

        System.setProperty("webdriver.chrome.driver",
                "C:\\Users\\Moolya\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

        driver = new ChromeDriver();

        driver.manage().window().maximize();
        Thread.sleep(2000);

        driver.get("https://demo.automationtesting.in/Register.html");
        Thread.sleep(6000);
    }

    @Test
        public void login() throws InterruptedException, FileNotFoundException {
        UtilityClass util =  new UtilityClass(driver);
            util.read_data();
            LoginPage p1 = new LoginPage(driver, util);
            p1.screenlogin();

        }

        @AfterTest
        public void tearDown() {
            if (driver != null) {
                driver.quit();
            }
        }
    }


