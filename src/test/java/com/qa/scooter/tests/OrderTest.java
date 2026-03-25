package com.qa.scooter.tests;

import com.qa.scooter.pageobject.HomePage;
import com.qa.scooter.pageobject.OrderPage;
import com.qa.scooter.pageobject.RentPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

//Тестовый класс для проверки оформления заказа через две кнопки "Заказать".

public class OrderTest {

    // Экземпляр драйвера
    private WebDriver driver;

    // Имя браузера
    private String driverName;

    public static final String[] NAMES = {"Дима", "Юля", "Василиса", "Вадим"};
    public static final String[] SURNAMES = {"Иванов", "Петров", "Сидоров", "Попов"};
    public static final String[] ADDRESSES = {"Адрес", "Танкистов 77", "Адрес", "Техническая 3А"};
    public static final String[] METRO_STATIONS = {"Сокольники", "Маяковская", "Сокол", "Тверская"};
    public static final String[] PHONE_NUMBERS = {"79998887766", "+79009998877", "79991112233", "+79001115577"};
    public static final String[] RENTAL_DATES = {"25.03.2026", "25032026", "25.03.2026", "25032026"};
    public static final String[] COMMENTS = {"Самокат класс", "Самокат Супер", "Нет самоката", "Четкий самокат"};
    public static final String[] DRIVER_NAMES = {"Chrome", "Chrome", "Firefox", "Firefox"};

    /**
     * Генерирует тестовые данные для параметризованных тестов.
     * @return массив данных для 4 тестов
     */
    static Object[][] provideTestData() {
        Object[][] data = new Object[4][8];
        for (int i = 0; i < 4; i++) {
            data[i] = new Object[]{
                    NAMES[i], SURNAMES[i], ADDRESSES[i], METRO_STATIONS[i],
                    PHONE_NUMBERS[i], RENTAL_DATES[i], COMMENTS[i], DRIVER_NAMES[i]
            };
        }
        return data;
    }

    /**
     * Проверяет оформление заказа через кнопку "Заказать" в шапке сайта.
     * @param name имя клиента
     * @param surname фамилия клиента
     * @param address адрес доставки
     * @param metroStationFromOrder станция метро
     * @param phoneNumber телефон клиента
     * @param rentalDate дата начала аренды
     * @param comment комментарий для курьера
     * @param driverNameParam имя браузера (Chrome / Firefox)
     */
    @ParameterizedTest(name = "Тестовые данные для оформления заказа: {0}, {1}, {2}, {3}, {4}, {5}, {6}, {7}")
    @MethodSource("provideTestData")
    void createOrderWithHeaderOrderButtonTest(String name, String surname, String address, String metroStationFromOrder,
                                              String phoneNumber, String rentalDate, String comment, String driverNameParam) {


        driverName = driverNameParam;

        // Инициализируем драйвер
        if ("Chrome".equalsIgnoreCase(driverName)) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        } else if ("Firefox".equalsIgnoreCase(driverName)) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        }

        // Создаём объекты страниц
        HomePage homePage = new HomePage(driver);
        OrderPage orderPage = new OrderPage(driver);
        RentPage rentPage = new RentPage(driver);

        // Открываем главную страницу
        homePage.openHomePage();
        // Ожидаем загрузки кнопки "Заказать" в шапке
        homePage.waitForLoadOrderButton();
        // Кликаем по кнопке — переходим на страницу оформления заказа
        homePage.clickHeaderOrderButton();

        // Заполняем форму заказа
        orderPage.makingOrder(name, surname, address, metroStationFromOrder, phoneNumber);
        // Нажимаем "Далее"
        orderPage.clickNextButton();

        // Заполняем форму аренды
        rentPage.makingRentPageScooter(rentalDate, comment);

        // Проверяем, что заказ оформлен — по тексту уведомления
        String successText = rentPage.getSuccessAlert();
        assertEquals(true, successText.contains("Заказ оформлен"), "Не удалось оформить заказ");
    }

    /**
     * Проверяет оформление заказа через кнопку "Заказать" в центре страницы.
     * @param name имя клиента
     * @param surname фамилия клиента
     * @param address адрес доставки
     * @param metroStationFromOrder станция метро
     * @param phoneNumber телефон клиента
     * @param rentalDate дата начала аренды
     * @param comment комментарий для курьера
     * @param driverNameParam имя браузера (Chrome / Firefox)
     */
    @ParameterizedTest(name = "Тестовые данные для оформления заказа: {0}, {1}, {2}, {3}, {4}, {5}, {6}, {7}")
    @MethodSource("provideTestData")
    void createOrderMiddleOrderButtonTest(String name, String surname, String address, String metroStationFromOrder,
                                          String phoneNumber, String rentalDate, String comment, String driverNameParam) {

        // Имя браузера
        driverName = driverNameParam;

        // Инициализируем драйвер
        if ("Chrome".equalsIgnoreCase(driverName)) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        } else if ("Firefox".equalsIgnoreCase(driverName)) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        }

        // Создаём объекты страниц
        HomePage homePage = new HomePage(driver);
        OrderPage orderPage = new OrderPage(driver);
        RentPage rentPage = new RentPage(driver);

        // Открываем главную страницу
        homePage.openHomePage();
        // Принятия cookie
        homePage.clickCookieButton();
        // Ожидаем загрузки кнопки "Заказать"
        homePage.waitForLoadOrderButton();
        // Кликаем по кнопке в центре — переходим на страницу оформления заказа
        homePage.clickMiddleOrderButton();

        // Заполняем форму заказа
        orderPage.makingOrder(name, surname, address, metroStationFromOrder, phoneNumber);
        // Нажимаем "Далее"
        orderPage.clickNextButton();

        // Заполняем форму аренды
        rentPage.makingRentPageScooter(rentalDate, comment);

        // Проверяем, что заказ оформлен
        String successText = rentPage.getSuccessAlert();
        assertEquals(true, successText.contains("Заказ оформлен"), "Не удалось оформить заказ");
    }

    //Закрываем браузер после каждого теста.

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}