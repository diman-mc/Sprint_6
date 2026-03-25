package com.qa.scooter.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

// Класс для работы со страницей аренды (Rent Page).

public class RentPage {
    private final WebDriver driver; // Экземпляр драйвера

    // Локаторы элементов формы аренды
    private final By header = By.className("Order_Header__BZXOb"); // Заголовок страницы
    private final By rentalDateField = By.xpath("//*[@id='root']/div/div[2]/div[2]/div[1]/div[1]/div/input"); // Поле даты
    private final By rentalTimeField = By.className("Dropdown-placeholder"); // Поле срока аренды
    private final By rentalTime = By.xpath(".//*[(@role ='option' and text()='сутки')]"); // Выбор "сутки"
    private final By checkBoxColourBlack = By.xpath(".//input[@id='black']"); // Чекбокс "Черный жемчуг"
    private final By checkBoxColourGrey = By.xpath(".//input[@id='grey']"); // Чекбокс "Серая безысходность"
    private final By commentField = By.xpath(".//input[@placeholder='Комментарий для курьера']"); // Поле комментария
    private final By orderButton = By.xpath(".//button[@class='Button_Button__ra12g Button_Middle__1CSJM' and text()='Заказать']"); // Кнопка "Заказать"
    private final By orderButtonYes = By.xpath(".//*[@id='root']/div/div[2]/div[5]/div[2]/button[2]"); // Кнопка "Да" при подтверждении
    private final By successAlert = By.className("Order_ModalHeader__3FDaJ"); // Уведомление "Заказ оформлен"

    /**
     * Конструктор класса, инициализирует драйвер.
     * @param driver экземпляр WebDriver
     */
    public RentPage(WebDriver driver) {
        this.driver = driver;
    }

    //Ожидание появления заголовка страницы аренды.

    public void waitForLoadHeader() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(header));
    }

    /**
     * Ввод даты начала аренды и подтверждение её нажатием ENTER.
     * @param rentalDate дата в формате "дд.мм.гггг"
     */
    public void setRentalDateField(String rentalDate) {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(rentalDateField));
        driver.findElement(rentalDateField).sendKeys(rentalDate);
        driver.findElement(rentalDateField).sendKeys(Keys.ENTER);
    }

    //Выбор срок аренды (в данном случае — "сутки").
    public void setRentalTimeField() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(rentalTimeField));
        driver.findElement(rentalTimeField).click();
        driver.findElement(rentalTime).click();
    }

    //Чек-бокс "Черный жемчуг"

    public void clickCheckBoxColourBlackPearl() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(checkBoxColourBlack));
        driver.findElement(checkBoxColourBlack).click();
    }

    //Чек-бокс "Серая безысходность"

    public void clickCheckBoxColourGreyDespair() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(checkBoxColourGrey));
        driver.findElement(checkBoxColourGrey).click();
    }

    /**
     * Ввод комментария
     * @param comment текст комментария
     */
    public void setCommentField(String comment) {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(commentField));
        driver.findElement(commentField).sendKeys(comment);
    }

    //Клик по кнопке "Заказать"

    public void clickOrderButton() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(orderButton));
        driver.findElement(orderButton).click();
    }

    //Клик по кнопке "Да" для подтверждения заказа

    public void clickOrderButtonYes() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(orderButtonYes));
        driver.findElement(orderButtonYes).click();
    }

    /**
     * Заполнение формы аренды: дата, срок, цвета, комментарий, подтверждение.
     * @param rentalDate дата начала аренды
     * @param comment комментарий для курьера
     */
    public void makingRentPageScooter(String rentalDate, String comment) {
        waitForLoadHeader();
        setRentalDateField(rentalDate);
        setRentalTimeField();
        clickCheckBoxColourBlackPearl();
        clickCheckBoxColourGreyDespair();
        setCommentField(comment);
        clickOrderButton();
        clickOrderButtonYes();
    }

    /**
     * Текст уведомления
     * @return текст уведомления (например, "Заказ оформлен")
     */
    public String getSuccessAlert() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(successAlert));
        return driver.findElement(successAlert).getText();
    }
}