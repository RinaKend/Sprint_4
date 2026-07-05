package ru.yandex.praktikum.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class MainPage {
    //Локатор для кнопки "Заказать" вверху страницы
    public final By headerOrderButton = By.className("Button_Button__ra12g");
    //Локатор для кнопки "Заказать" внизу страницы
    public final By lowerOrderButton = By.xpath(".//button[@class='Button_Button__ra12g Button_Middle__1CSJM']");
    //Локатор для блока Вопросов о важном
    private final By faqList = By.className("accordion__button");
    //Локатор для кнопки куков
    private final By cookieButton = By.className("App_CookieButton__3cvqF");

    //Браузер
    private final WebDriver driver;

    //Конструктор
    public MainPage(WebDriver driver){
        this.driver = driver;
    }

    //Прокрутить страницу до элемента
    public void scrollToElement(WebElement element) {
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", element);
    }

    //Кликнуть на кнопку "Заказать" вверху страницы
    public OrderPage clickHeaderOrderButton(){
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(headerOrderButton));
        driver.findElement(headerOrderButton).click();
        return new OrderPage(driver);
    }

    //Кликнуть на кнопку "Заказать" внизу страницы
    public OrderPage clickLowerOrderButton(){
        WebElement element=driver.findElement(lowerOrderButton);
        scrollToElement(element);
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(element));
        element.click();
        return new OrderPage(driver);
    }

    //Открыть главную страницу сервиса
    public void openMainPage() {
        driver.get("https://qa-scooter.praktikum-services.ru/");
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(faqList));
    }

    //Принять куки
    public void clickCookieButton(){
        driver.findElement(cookieButton).click();
    }

    //Проверить вопрос и ответ на него
    public String getAnswerFaqListElement(String question) {
        List<WebElement> elements = driver.findElements(faqList);
        for (WebElement element : elements) {
            if (element.getText().equals(question)) {
                scrollToElement(element);
                new WebDriverWait(driver, Duration.ofSeconds(5))
                        .until(ExpectedConditions.elementToBeClickable(element));
                element.click();
                WebElement answer = driver.findElement(By.xpath(".//div[@aria-labelledby='"+element.getAttribute("id")+"']"));
                new WebDriverWait(driver, Duration.ofSeconds(5))
                        .until(ExpectedConditions.visibilityOf(answer));
                return answer.getText();
            }
            }
        return "No such a question";
        }
    }




