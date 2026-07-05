import ru.yandex.praktikum.pages.MainPage;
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

import static org.junit.Assert.assertEquals;

//Проверка: когда нажимаешь на стрелочку, открывается соответствующий текст
@RunWith(Parameterized.class)
public class FAQTest {

    //Драйвер
    private WebDriver driver;

    //Вопрос и ответ
    private final String question;
    private final String answer;

    //Конструктор
    public FAQTest(String question, String answer){
        this.question = question;
        this.answer = answer;
    }

    //Запустить браузер
    @Before
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox", "--disable-dev-shm-usage");
        driver = new ChromeDriver(options);
        //  driver = new FirefoxDriver(); //для запуска тестов в браузере Mozilla
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    //Параметризация теста: вопрос - ответ
    @Parameterized.Parameters
    public static Object[][] getParams() {
        return new Object[][]{
                {"Сколько это стоит? И как оплатить?", "Сутки — 400 рублей. Оплата курьеру — наличными или картой."},
                {"Хочу сразу несколько самокатов! Так можно?", "Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим."},
                {"Как рассчитывается время аренды?", "Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30."},
                {"Можно ли заказать самокат прямо на сегодня?", "Только начиная с завтрашнего дня. Но скоро станем расторопнее."},
                {"Можно ли продлить заказ или вернуть самокат раньше?", "Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010."},
                {"Вы привозите зарядку вместе с самокатом?", "Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится."},
                {"Можно ли отменить заказ?", "Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои."},
                {"Я жизу за МКАДом, привезёте?", "Да, обязательно. Всем самокатов! И Москве, и Московской области."}
        };
    }

    //Тест: вопросу соответствует ответ
    @Test
    public void checkFAQListElement() {
        MainPage mainPade = new MainPage(driver);
        mainPade.openMainPage();
        var actualAnswer = mainPade.getAnswerFaqListElement(question);
        assertEquals(answer, actualAnswer);
    }

    //Закрыть браузер
    @After
    public void tearDown() {
        driver.quit();
    }
}


