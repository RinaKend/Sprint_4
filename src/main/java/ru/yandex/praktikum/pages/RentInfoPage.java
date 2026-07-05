package ru.yandex.praktikum.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RentInfoPage {

    //Браузер
    private final WebDriver driver;

    //Локатор для поля "Когда привезти самокат"
    public final By dateField = By.xpath(".//input[@placeholder='* Когда привезти самокат']");
    //Локатор для поля "Срок аренды"
    public final By termField = By.className("Dropdown-placeholder");
    //Локатор для поля "Цвет самоката: чёрный жемчуг"
    public final By blackColourCheckbox = By.xpath(".//input[@id='black']");
    //Локатор для поля "Цвет самоката: серая безысходность"
    public final By grayColourCheckbox = By.xpath(".//input[@id='grey']");
    //Локатор для поля "Комментарий для курьера"
    public final By comment = By.xpath(".//input[@placeholder='Комментарий для курьера']");
    //Локатор для кнопки "Заказать"
    public final By orderButton = By.xpath(".//button[@class='Button_Button__ra12g Button_Middle__1CSJM']");

    //Локатор для модального окна "Заказ оформлен"
    public final By confirmOrderModalWindow = By.className("Order_Modal__YZ-d3");

    //Локатор для кнопки "Да"
    public final By confirmOrderButton = By.xpath(".//button[text()='Да']");

    //Конструктор
    public RentInfoPage(WebDriver driver){
        this.driver = driver;
    }

    //Заполнить форму "Про аренду"
    public void fillOrderForm(String orderDate, String orderDuration, String colour, String comment) {
        driver.findElement(dateField).click();
        driver.findElement(By.xpath("//div[@aria-label='" + orderDate + "']")).click();
        driver.findElement(termField).click();
        driver.findElement(By.xpath(".//div[text()='" + orderDuration + "']")).click();
        if (colour.equals("black")) {
            driver.findElement(blackColourCheckbox).click();
        } else {
            driver.findElement( grayColourCheckbox).click();
        }
        driver.findElement(this.comment).sendKeys(comment);
    }

    //Проверка появления модального окна "Заказ оформлен"
    public boolean modalWindowContainsText() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(confirmOrderModalWindow));
        var order = driver.findElement(confirmOrderModalWindow).getText();
        return order.contains("Заказ оформлен");
    }

    //Кликнуть кпопку "Да"
    public void clickConfirmOrderButton() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(confirmOrderModalWindow));
        driver.findElement(confirmOrderButton).click();
    }

    //Кликнуть кпопку "Заказать"
    public void clickOrderButton() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(orderButton));
        driver.findElement(orderButton).click();
    }
}
