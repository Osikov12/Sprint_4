package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class OrderPage {
    private final WebDriver driver;

    // Локаторы
    private final By clientFirstName = By.xpath(".//input[@placeholder='* Имя']");
    private final By clientLastName = By.xpath(".//input[@placeholder='* Фамилия']");
    private final By deliveryAddress = By.xpath(".//input[@placeholder='* Адрес: куда привезти заказ']");
    private final By deliveryMetroStation = By.xpath(".//input[@placeholder='* Станция метро']");
    private final By deliveryClientPhoneNumber = By.xpath(".//input[@placeholder='* Телефон: на него позвонит курьер']");
    private final By nextButton = By.xpath(".//button[text()='Далее']");

    public OrderPage(WebDriver driver) {
        this.driver = driver;
    }

    public OrderPage sendClientFirstName(String firstName) {
        driver.findElement(clientFirstName).sendKeys(firstName);
        return this;
    }

    public OrderPage sendClientLastName(String lastName) {
        driver.findElement(clientLastName).sendKeys(lastName);
        return this;
    }

    public OrderPage sendDeliveryAddress(String address) {
        driver.findElement(deliveryAddress).sendKeys(address);
        return this;
    }

    public OrderPage selectMetroStation(String metroStation) {
        driver.findElement(deliveryMetroStation).click();
        driver.findElement(deliveryMetroStation).sendKeys(metroStation);
        driver.findElement(deliveryMetroStation).sendKeys(Keys.DOWN, Keys.ENTER);
        return this;
    }

    public OrderPage sendDeliveryClientPhoneNumber(String phoneNumber) {
        driver.findElement(deliveryClientPhoneNumber).sendKeys(phoneNumber);
        return this;
    }

    public OrderPage clickNextButton() {
        driver.findElement(nextButton).click();
        return this;
    }
}