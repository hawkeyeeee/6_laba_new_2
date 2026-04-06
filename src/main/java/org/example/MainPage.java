package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class MainPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By cityButton = By.cssSelector(".zEbDBVL7cEe8OT7HrrbX"); // кнопка выбора города
    private By movieCards = By.cssSelector(".hgIRyIGHUP4NH9dpbITA");           // карточки фильмов
    private By showTimes = By.cssSelector(".showtime");             // сеансы фильма
    private By searchInput = By.cssSelector("#search-input");       // поле поиска
    private By searchButton = By.cssSelector("#search-button");     // кнопка поиска

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    // Открыть главную страницу Киномакс
    public void open() {
        driver.get("https://kinomax.ru");
        wait.until(ExpectedConditions.visibilityOfElementLocated(cityButton));
    }

    // Получить текущий город
    public String getCurrentCity() {
        WebElement btn = wait.until(ExpectedConditions.visibilityOfElementLocated(cityButton));
        return btn.getText().trim();
    }

    // Получить количество фильмов на странице
    public int getMoviesCount() {
        List<WebElement> movies = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(movieCards));
        return movies.size();
    }

    // Проверить наличие фильма по названию
    public boolean isMoviePresent(String movieName) {
        List<WebElement> movies = driver.findElements(movieCards);
        return movies.stream()
                .anyMatch(m -> m.getText().toLowerCase().contains(movieName.toLowerCase()));
    }

    // Выбрать сеанс фильма по индексу (0-based)
    public void selectShowTime(int showIndex) {
        List<WebElement> shows = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(showTimes));
        if (showIndex >= 0 && showIndex < shows.size()) {
            shows.get(showIndex).click();
        }
    }

    // Поиск фильма по названию
    public void searchMovie(String movieName) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput));
        input.clear();
        input.sendKeys(movieName);
        driver.findElement(searchButton).click();
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(movieCards));
    }
}
