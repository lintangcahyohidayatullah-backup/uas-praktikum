package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    WebDriver driver;

    By firstProduct = By.cssSelector(".hrefch");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void openFirstProduct() {
        driver.findElement(firstProduct).click();
    }
}
