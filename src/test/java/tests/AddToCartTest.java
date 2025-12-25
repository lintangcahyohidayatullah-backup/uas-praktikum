package tests;

import base.BaseTest;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;


import java.time.Duration;

public class AddToCartTest extends BaseTest {

    @Test
    public void addProductToCart() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement product = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.linkText("Samsung galaxy s6")
                )
        );
        product.click();

        WebElement addToCartBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.linkText("Add to cart")
                )
        );
        addToCartBtn.click();

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();
    }

}
