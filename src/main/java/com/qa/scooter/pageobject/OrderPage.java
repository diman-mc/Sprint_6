package com.qa.scooter.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

//Класс для работы со страницей оформления заказа (Order Page).

public class OrderPage {
    private final WebDriver driver; // Экземпляр драйвера

    // Локаторы полей формы заказа
    private final By nameInputField = By.xpath(".//input[@placeholder='* Имя']");
    private final By surnameInputField = By.xpath(".//input[@placeholder='* Фамилия']");
    private final By addressInputField = By.xpath(".//input[@placeholder='* Адрес: куда привезти заказ']");
    private final By metroStationField = By.xpath(".//input[@placeholder='* Станция метро']");
    private final By phoneNumberField = By.xpath(".//input[@placeholder='* Телефон: на него позвонит курьер']");
    private final By nextButton = By.cssSelector(".Button_Button__ra12g.Button_Middle__1CSJM"); // Кнопка "Далее"

    /**
     * Конструктор класса, инициализирует драйвер.
     * @param driver экземпляр WebDriver
     */
    public OrderPage(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Выполняет полное заполнение формы заказа и нажимает "Далее".
     * @param name имя
     * @param surname фамилия
     * @param address адрес
     * @param metroStationFromOrder станция метро
     * @param phoneNumber телефон
     */
    public void makingOrder(String name, String surname, String address, String metroStationFromOrder, String phoneNumber) {
        setName(name);
        setSurname(surname);
        setAddress(address);
        setMetroStation(metroStationFromOrder);
        setPhoneNumber(phoneNumber);
    }

    /**
     * Вводит имя
     * @param name имя клиента
     */
    public void setName(String name) {
        driver.findElement(nameInputField).sendKeys(name);
    }

    /**
     * Вводит фамилию
     * @param surname фамилия клиента
     */
    public void setSurname(String surname) {
        driver.findElement(surnameInputField).sendKeys(surname);
    }

    /**
     * Вводит адрес
     * @param address адрес доставки
     */
    public void setAddress(String address) {
        driver.findElement(addressInputField).sendKeys(address);
    }

    /**
     * Вводит станцию метро и выбирает её из выпадающего списка (нажимает DOWN + ENTER).
     * @param metroStationFromOrder название станции
     */
    public void setMetroStation(String metroStationFromOrder) {
        driver.findElement(metroStationField).sendKeys(metroStationFromOrder);
        driver.findElement(metroStationField).sendKeys(Keys.DOWN, Keys.ENTER);
    }

    /**
     * Вводит номер телефона
     * @param phoneNumber номер телефона
     */
    public void setPhoneNumber(String phoneNumber) {
        driver.findElement(phoneNumberField).sendKeys(phoneNumber);
    }

    //Нажимает кнопку "Далее" для перехода на страницу аренды.
    public void clickNextButton() {
        driver.findElement(nextButton).click();
    }
}
