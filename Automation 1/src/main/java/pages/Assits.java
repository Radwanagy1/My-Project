package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Assits {

    public static WebDriver browser;
    public static ChromeOptions options;

    public static void openbrowser() {
        options = new ChromeOptions();
        options.addArguments("--incognito");
        browser = new ChromeDriver(options);
        browser.manage().window().maximize();
        browser.get("https://www.saucedemo.com/");
    }

    public static void closebrowser() throws InterruptedException {
        Thread.sleep(100);
        browser.close();
    }
}
