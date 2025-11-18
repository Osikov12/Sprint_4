package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class RentPage {
    private final WebDriver driver;

    private final By rentalDateField = By.xpath(".//input[@placeholder='* Когда привезти самокат']");
    private final By rentalTimeField = By.className("Dropdown-placeholder");
    private final By rentalTimeOption = By.xpath(".//div[text()='трое суток']");
    private final By checkBoxColourBlackPearl = By.id("black");
    private final By checkBoxColourGreyDespair = By.id("grey");
    private final By commentField = By.xpath(".//input[@placeholder='Комментарий для курьера']");
    private final By orderButton = By.xpath(".//button[text()='Заказать']");
    private final By orderButtonYes = By.xpath(".//button[text()='Да' and contains(@class, 'Button_Middle')]");
    private final By modalOrderWindow = By.className("Order_ModalHeader__3FGrJ");

    public RentPage(WebDriver driver) {
        this.driver = driver;
    }

    public RentPage sendRentalDate(String date) {
        driver.findElement(rentalDateField).sendKeys(date);
        driver.findElement(rentalDateField).sendKeys(Keys.ENTER);
        return this;
    }

    public RentPage setRentalTime() {
        driver.findElement(rentalTimeField).click();
        driver.findElement(rentalTimeOption).click();
        return this;
    }

    public RentPage clickCheckBoxColourBlackPearl() {
        driver.findElement(checkBoxColourBlackPearl).click();
        return this;
    }

    public RentPage clickCheckBoxColourGreyDespair() {
        driver.findElement(checkBoxColourGreyDespair).click();
        return this;
    }

    public RentPage sendComment(String userComment) {
        driver.findElement(commentField).sendKeys(userComment);
        return this;
    }

    public RentPage clickOrderButton() {
        driver.findElement(orderButton).click();
        return this;
    }

    public RentPage clickOrderButtonYes() {
        driver.findElement(orderButtonYes).click();
        return this;
    }

    public boolean isModalOrderWindowDisplayed() {
        return driver.findElement(modalOrderWindow).isDisplayed();
    }
}