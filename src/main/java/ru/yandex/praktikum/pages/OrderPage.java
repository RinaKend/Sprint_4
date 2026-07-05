package ru.yandex.praktikum.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrderPage {
    //Локатор для поля "Имя"
    public final By nameField = By.xpath(".//input[@placeholder='* Имя']");
    //Локатор для поля "Фамилия"
    public final By secondNameField = By.xpath(".//input[@placeholder='* Фамилия']");
    //Локатор для поля "Адрес"
    public final By addressField = By.xpath(".//input[@class='Input_Input__1iN_Z Input_Responsible__1jDKN']");
    //Локатор для поля "Станция метро"
    public final By metroField = By.className("select-search__input");
    //Локатор для поля "Телефон"
    public final By phoneField = By.xpath(".//input[@placeholder='* Телефон: на него позвонит курьер']");
    //Локатор для кнопки "Далее"
    public final By nextButton = By.xpath(".//button[@class='Button_Button__ra12g Button_Middle__1CSJM']");

    //Браузер
    private final WebDriver driver;

    //Конструктор
    public OrderPage(WebDriver driver){
        this.driver = driver;
    }

    //Кликнуть кнопку "Далее"
    public RentInfoPage clickNextButton(){
        driver.findElement(nextButton).click();
        return new RentInfoPage(driver);
    }

    //Заполнить форму заказа
    public void fillOrderForm(String userName, String secondName, String address, String metroStation, String phoneNumber ){
        driver.findElement(nameField).sendKeys(userName);
        driver.findElement(secondNameField).sendKeys(secondName);
        driver.findElement(addressField).sendKeys(address);
        driver.findElement(metroField).click();
        driver.findElement(By.xpath(".//*[text()='"+metroStation+"']")).click();
        driver.findElement(phoneField).sendKeys(phoneNumber);
    }
}
