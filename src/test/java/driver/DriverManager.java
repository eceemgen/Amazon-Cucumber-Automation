package driver;

import config.ConfigReader;
import org.openqa.selenium.WebDriver;

public abstract class DriverManager {
    static WebDriver driver;
    public abstract void setup();
    public abstract void loadProps();
    public abstract void navigateTo(String url);
    String defaultProfile="";
    String browser = "";
    String url="";
    static String email="";
    static String mobile="";
    public static WebDriver getDriver() {
        return driver;
    }

    public String getUrl() {
        return url;
    }

    public static void quitBrowser(){
        driver.quit();
    }

    public static String getEmail() {
        email = ConfigReader.props.getProperty("email");
        return email;
    }

    public static String getMobile() {
        mobile = ConfigReader.props.getProperty("mobile");
        return mobile;
    }
}
