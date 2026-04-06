package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import java.time.Duration;

import static org.testng.Assert.*;

public class MainPageTest {
    private WebDriver driver;
    private MainPage mainPage;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        mainPage = new MainPage(driver);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) driver.quit();
    }

    @Test(groups = {"positive"})
    public void testOpenSiteSuccessfully() {
        // Arrange
        final String EXPECTED_URL_PART = "kinomax.ru";
        final String ERROR_MESSAGE = "Сайт должен быть открыт на главной странице";

        // Act
        mainPage.open();
        String currentUrl = driver.getCurrentUrl();

        // Assert
        assertTrue(currentUrl.contains(EXPECTED_URL_PART), ERROR_MESSAGE);
    }

    @Test(groups = {"positive"})
    public void testGetCurrentCityNotEmpty() {
        // Arrange
        final String ERROR_MESSAGE = "Город не должен быть пустым";

        // Act
        mainPage.open();
        String city = mainPage.getCurrentCity();

        // Assert
        assertFalse(city.isEmpty(), ERROR_MESSAGE);
    }

    @Test(groups = {"positive"})
    public void testMoviesCountIsGreaterThanZero() {
        // Arrange
        final int MIN_MOVIES = 1;
        final String ERROR_MESSAGE = "Должен быть хотя бы один фильм на странице";

        // Act
        mainPage.open();
        int moviesCount = mainPage.getMoviesCount();

        // Assert
        assertTrue(moviesCount >= MIN_MOVIES, ERROR_MESSAGE);
    }

    @Test(groups = {"positive"})
    public void testSpecificMovieExists() {
        // Arrange
        final String MOVIE_NAME = "Зверополис";
        final String ERROR_MESSAGE = "Фильм '" + MOVIE_NAME + "' должен быть на странице";

        // Act
        mainPage.open();
        boolean exists = mainPage.isMoviePresent(MOVIE_NAME);

        // Assert
        assertTrue(exists, ERROR_MESSAGE);
    }

    @Test(groups = {"negative"})
    public void testNonExistentMovieNotFound() {
        // Arrange
        final String FAKE_MOVIE = "НесуществующийФильм12345";
        final String ERROR_MESSAGE = "Несуществующий фильм не должен быть найден";

        // Act
        mainPage.open();
        boolean exists = mainPage.isMoviePresent(FAKE_MOVIE);

        // Assert
        assertFalse(exists, ERROR_MESSAGE);
    }

    @Test(groups = {"positive"})
    public void testNavigateToTomorrowTab() {
        // Arrange
        final String ERROR_MESSAGE = "Вкладка 'Завтра' должна быть видна на странице";

        // Act
        mainPage.open();
        boolean containsTomorrow = driver.getPageSource().contains("Завтра");

        // Assert
        assertTrue(containsTomorrow, ERROR_MESSAGE);
    }
}
