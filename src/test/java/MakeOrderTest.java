import ru.yandex.praktikum.pages.MainPage;
import ru.yandex.praktikum.pages.OrderPage;
import ru.yandex.praktikum.pages.RentInfoPage;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;

import static org.junit.Assert.assertTrue;

@RunWith(Parameterized.class)
public class MakeOrderTest {

    //Драйвер
    private WebDriver driver;

    //Данные для заполнения форм заказа
    private final String userName;
    private final String secondName;
    private final String address;
    private final String phoneNumber;
    private final String metroStation;
    private final String orderDate;
    private final String orderDuration;
    private final String colour;
    private final String comment;

    //Конструктор
    public MakeOrderTest(String userName, String secondName, String address, String metroStation, String phoneNumber,
                            String orderDate, String orderDuration, String colour, String comment){
        this.userName = userName;
        this.secondName = secondName;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.metroStation = metroStation;
        this.orderDate = orderDate;
        this.orderDuration = orderDuration;
        this.colour = colour;
        this.comment = comment;
    }

    //Запустить браузер
    @Before
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox", "--disable-dev-shm-usage");
        driver = new ChromeDriver(options);
       //driver = new FirefoxDriver(); //для запуска тестов в браузере Mozilla
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    //Параметризация теста: Имя, Фамилия, Адрес доставки самоката, Стания метро, Телефон, Дата, Срок аренды, Цвет самоката, Комментарий
    @Parameterized.Parameters
    public static Object[][] getParams() {
        return new Object[][]{
                {"Василиса", "Петрова", "Хамовнический вал, 45" ,"Лихоборы", "89999999999", "Choose понедельник, 6-е июля 2026 г.", "сутки", "black","Позвонить заранее"},
                {"Ян", "Пак", "Мясницкая, 37", "Медведково" ,"89123456789", "Choose понедельник, 6-е июля 2026 г.", "четверо суток", "black","Не звонить"},
                {"Иван", "Иванов", "Красная площадь" , "Бульвар Рокоссовского", "89000000000",  "Choose пятница, 31-е июля 2026 г.", "семеро суток", "grey", ""}

        };
    }

    //Тест: успешный заказ по кнопке "Заказать" ввверху страницы
    @Test
    public void checkHeaderOrderButtonSucessfullOrder() {
        MainPage mainPade = new MainPage(driver);
        mainPade.openMainPage();
        mainPade.clickCookieButton();
        OrderPage orderPage = mainPade.clickHeaderOrderButton();

        orderPage.fillOrderForm(userName, secondName, address, metroStation, phoneNumber );
        RentInfoPage rentInfoPage = orderPage.clickNextButton();

        rentInfoPage.fillOrderForm(orderDate, orderDuration, colour, comment);
        rentInfoPage.clickOrderButton();

        rentInfoPage.clickConfirmOrderButton();
        assertTrue(rentInfoPage.modalWindowContainsText());
    }

    //Тест: успешный заказ по кнопке "Заказать" внизу страницы
    @Test
    public void checkLowerOrderButtonSucessfullOrder() {
        MainPage mainPade = new MainPage(driver);
        mainPade.openMainPage();
        mainPade.clickCookieButton();
        OrderPage orderPage = mainPade.clickLowerOrderButton();

        orderPage.fillOrderForm(userName, secondName, address, metroStation, phoneNumber );
        RentInfoPage rentInfoPage = orderPage.clickNextButton();

        rentInfoPage.fillOrderForm(orderDate, orderDuration, colour, comment);
        rentInfoPage.clickOrderButton();

        rentInfoPage.clickConfirmOrderButton();
        assertTrue(rentInfoPage.modalWindowContainsText());
    }

    //Закрыть браузер
    @After
    public void tearDown() {
        driver.quit();
    }
}
