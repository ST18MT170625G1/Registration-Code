package org.example;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.*;
import java.util.Properties;


public class UtilityClass {

    public static WebDriver driver;
    public Properties fs = new Properties();

    public String username;
    public String lastname;
    public String url;
    public String address;
    public String email;
    public String phone;
    public String password;
    public String confirm_password;


    public UtilityClass(WebDriver driver) {

        this.driver = driver;
    }

    public void read_data() {
        try (InputStream input = new FileInputStream("C:\\Users\\Moolya\\IdeaProjects\\Flipkart\\src\\main\\resources\\config.properties")) {

            fs.load(input);
           // url = fs.getProperty("url");
            username = fs.getProperty("org.username");
            lastname = fs.getProperty("org.lastname");
            address= fs.getProperty("org.address");
            email = fs.getProperty("org.email");
            phone= fs.getProperty("org.phone");
            password= fs.getProperty("org.password");
            confirm_password = fs.getProperty("org.confirm");

        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
    public static FileInputStream getscreenshot() throws FileNotFoundException {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        return new FileInputStream(src);
    }


}




