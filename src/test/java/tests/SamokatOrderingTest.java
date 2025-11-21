package tests;

import pageObjects.MainPage;
import pageObjects.OrderPage;
import pageObjects.RentPage;
import org.junit.Test;

import static org.junit.Assert.assertTrue;

public class SamokatOrderingTest extends CommonBaseTest {

    @Test
    public void samokatOrderingByHeaderOrderButton() {
        MainPage mainPage = new MainPage(driver);
        mainPage.openSite()
                .clickCookieButton()
                .clickHeaderOrderButton();

        OrderPage orderPage = new OrderPage(driver);
        orderPage.sendClientFirstName("Изя")
                .sendClientLastName("Шлимансон")
                .sendDeliveryAddress("Москва, Образцова, 11")
                .selectMetroStation("Марьина Роща")
                .sendDeliveryClientPhoneNumber("83223223322");
        orderPage.clickNextButton();

        RentPage rentPage = new RentPage(driver);
        boolean isDisplayed = rentPage.sendRentalDate("28.03.2025")
                .setRentalTime()
                .clickCheckBoxColourBlackPearl()
                .sendComment("Таки не поцарапайте мне аппарат, я вас прошу!")
                .clickOrderButton()
                .clickOrderButtonYes()
                .isModalOrderWindowDisplayed();

        assertTrue("Окно заказа не появилось", isDisplayed);
    }

    @Test
    public void samokatOrderingByMiddleOrderButton() {
        MainPage mainPage = new MainPage(driver);
        mainPage.openSite()
                .clickCookieButton()
                .clickMiddleOrderButton();

        OrderPage orderPage = new OrderPage(driver);
        orderPage.sendClientFirstName("Арарат")
                .sendClientLastName("Мкртчян")
                .sendDeliveryAddress("Москва, Дербеневская, 16")
                .selectMetroStation("Павелецкая")
                .sendDeliveryClientPhoneNumber("87776996969");
        orderPage.clickNextButton();

        RentPage rentPage = new RentPage(driver);
        boolean isDisplayed = rentPage.sendRentalDate("07.01.2023")
                .setRentalTime()
                .clickCheckBoxColourGreyDespair()
                .sendComment("Сэрый мапэд хачу!")
                .clickOrderButton()
                .clickOrderButtonYes()
                .isModalOrderWindowDisplayed();

        assertTrue("Окно заказа не появилось", isDisplayed);
    }
}