package com.qa.scooter.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

//Класс для работы со страницей главного экрана (Home Page) сайта "Самокат"
public class HomePage {
    private final WebDriver driver; // Экземпляр драйвера

    // URL главной страницы
    public static final String URL = "https://qa-scooter.praktikum-services.ru";

    // Локаторы
    private final By headerOrderButton = By.className("Button_Button__ra12g"); // Кнопка "Заказать" наверху
    private final By middleOrderButton = By.className("Button_Middle__1CSJM"); // Кнопка "Заказать" в центре
    private final By cookieButton = By.id("rcc-confirm-button"); // Кнопка принятия cookie

    // Массивы ID для вопросов и ответов в FAQ-разделе (8 вопросов)
    private static final String[] questionsArray = {
            "accordion__heading-0", "accordion__heading-1", "accordion__heading-2", "accordion__heading-3",
            "accordion__heading-4", "accordion__heading-5", "accordion__heading-6", "accordion__heading-7"
    };

    private static final String[] answersArray = {
            "accordion__panel-0", "accordion__panel-1", "accordion__panel-2", "accordion__panel-3",
            "accordion__panel-4", "accordion__panel-5", "accordion__panel-6", "accordion__panel-7"
    };

    /**
     * Конструктор класса, инициализирует драйвер.
     * @param driver экземпляр WebDriver
     */
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    //Загрузка страницы, проверка Кнопки заказать сверху
    public void waitForLoadOrderButton() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(headerOrderButton));
    }

    //Принятие cookie
    public void clickCookieButton() {
        driver.findElement(cookieButton).click();
    }

    // Нажатие "Заказать" наверху
    public void clickHeaderOrderButton() {
        driver.findElement(headerOrderButton).click();
    }

    // Нажатие "Заказать" по центру
    public void clickMiddleOrderButton() {
        driver.findElement(middleOrderButton).click();
    }

    // Скролл
    public void scrollPageToEndList() {
        WebElement lastQuestionArrow = driver.findElement(By.id(questionsArray[7]));
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", lastQuestionArrow);
    }

    /**
     * Кликает по вопросу по его индексу (0–7).
     * @param questionNumber индекс вопроса (от 0 до 7)
     */
    public void clickQuestion(int questionNumber) {
        driver.findElement(By.id(questionsArray[questionNumber])).click();
    }

    /**
     * Ответ на вопрос по его индексу.
     * @param answerNumber индекс ответа (от 0 до 7)
     * @return текст ответа
     */
    public String getAnswerText(int answerNumber) {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(By.id(answersArray[answerNumber])));
        return driver.findElement(By.id(answersArray[answerNumber])).getText();
    }

    // Открытие сайта
    public void openHomePage() {
        driver.get(URL);
    }
}