package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class CitySelectPage {

    private WebDriver driver;

    // ===== ЛОКАТОРЫ =====
    private By modalTitle = By.cssSelector(".M7cooGChpsI87gacjTVn");
    private By cityItems = By.cssSelector(".zEbDBVL7cEe8OT7HrrbX");

    public CitySelectPage(WebDriver driver) {
        this.driver = driver;
    }

    // открыть сайт Киномакс
    public void open() {
        driver.get("https://kinomax.ru");
    }

    public String getTitleText() {
        return driver.findElement(modalTitle).getText();
    }

    // получить список городов
    public List<String> getAllCities() {
        List<WebElement> elements = driver.findElements(cityItems);
        List<String> cities = new ArrayList<>();

        for (WebElement element : elements) {
            cities.add(element.getText().trim());
        }
        return cities;
    }

    // проверить наличие города
    public boolean isCityPresent(String cityName) {
        return getAllCities().contains(cityName);
    }

    // выбрать город
    public void selectCity(String cityName) {
        driver.findElement(
                By.xpath("//a[normalize-space()='" + cityName + "']")
        ).click();
    }

    // получить количество городов
    public int getCityCount() {
        return driver.findElements(cityItems).size();
    }
}
