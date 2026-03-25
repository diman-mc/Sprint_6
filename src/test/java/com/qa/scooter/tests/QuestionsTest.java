package com.qa.scooter.tests;

import com.qa.scooter.pageobject.HomePage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

//Тестовый класс для проверки выпадашек.

public class QuestionsTest {

    // Экземпляр драйвера
    private WebDriver driver;

    // Имя браузера
    private String driverName;

    // Ожидаемые тексты ответов — соответствуют вопросам 0–7
    public static final String[] EXPECTED_ANSWERS = {
            "Сутки — 400 рублей. Оплата курьеру — наличными или картой.",
            "Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим.",
            "Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30.",
            "Только начиная с завтрашнего дня. Но скоро станем расторопнее.",
            "Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010.",
            "Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится.",
            "Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои.",
            "Да, обязательно. Всем самокатов! И Москве, и Московской области."
    };

    /**
     * Генерирует тестовые данные для параметризованных тестов.
     * @return массив данных: индекс вопроса, имя браузера
     */
    static Object[][] provideTestData() {
        Object[][] data = new Object[EXPECTED_ANSWERS.length * 2][2];
        for (int i = 0; i < EXPECTED_ANSWERS.length; i++) {
            data[i * 2][0] = i; // Индекс вопроса (0–7)
            data[i * 2][1] = "Chrome";
            data[i * 2 + 1][0] = i; // Индекс вопроса (0–7)
            data[i * 2 + 1][1] = "Firefox";
        }
        return data;
    }

    /**
     * Проверяет, что при клике на вопрос отображается правильный ответ.
     * @param questionIndex индекс вопроса (0–7)
     * @param driverNameParam имя браузера (Chrome / Firefox)
     */
    @ParameterizedTest(name = "Тест браузера {1}, Вопрос {0}")
    @MethodSource("provideTestData")
    void checkSingleQuestionTest(int questionIndex, String driverNameParam) {


        driverName = driverNameParam;

        // Инициализируем драйвер
        if ("Chrome".equalsIgnoreCase(driverName)) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        } else if ("Firefox".equalsIgnoreCase(driverName)) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        }

        // Создаём объект страницы
        HomePage homePage = new HomePage(driver);

        // Открываем главную страницу
        homePage.openHomePage();
        // Принятия cookie
        homePage.clickCookieButton();
        // Прокручиваем страницу до конца — чтобы вопросы были видны
        homePage.scrollPageToEndList();
        // Кликаем по вопросу — открываем ответ
        homePage.clickQuestion(questionIndex);

        // Получаем текст ответа
        String actualAnswer = homePage.getAnswerText(questionIndex);

        // Сравниваем с ожидаемым
        assertEquals(EXPECTED_ANSWERS[questionIndex], actualAnswer,
                "Ответ на вопрос не соответствует ожидаемому");
    }

    //Закрываем браузер после каждого теста.

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}