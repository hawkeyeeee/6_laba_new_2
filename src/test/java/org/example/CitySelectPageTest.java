package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
import java.time.Duration;
import java.util.List;
import static org.testng.Assert.*;

public class CitySelectPageTest {

    private WebDriver driver;
    private CitySelectPage citySelectPage;

    // ================= НАСТРОЙКА =================
    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        // Автоматическая настройка chromedriver
//        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        citySelectPage = new CitySelectPage(driver);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // ================= POSITIVE =================
    @Test(groups = {"positive"})
    public void testPageTitleIsCorrect() {
        final String EXPECTED_TITLE = "Ваш город:";
        final String ERROR_MESSAGE = "Заголовок модального окна неверный";

        citySelectPage.open();
        String actualTitle = citySelectPage.getTitleText();

        assertEquals(actualTitle, EXPECTED_TITLE, ERROR_MESSAGE);
    }

    @Test(groups = {"positive"})
    public void testCitiesListIsNotEmpty() {
        final String ERROR_MESSAGE = "Список городов не должен быть пустым";

        citySelectPage.open();
        List<String> cities = citySelectPage.getAllCities();

        assertFalse(cities.isEmpty(), ERROR_MESSAGE);
    }

    @Test(groups = {"positive"})
    public void testSpecificCitiesExist() {
        final String[] TEST_CITIES = {
                "Москва", "Санкт-Петербург", "Пермь", "Казань", "Екатеринбург"
        };

        citySelectPage.open();

        for (String city : TEST_CITIES) {
            assertTrue(citySelectPage.isCityPresent(city),
                    "Город отсутствует в списке: " + city);
        }
    }

    @Test(groups = {"positive"})
    public void testCityCountIsCorrect() {
        final String ERROR_MESSAGE = "Количество городов должно быть больше нуля";

        citySelectPage.open();
        int actualCount = citySelectPage.getCityCount();

        assertTrue(actualCount > 0, ERROR_MESSAGE);
    }

    @Test(groups = {"positive"})
    public void testCitySelectionChangesURL() {
        final String CITY = "Пермь";
        final String EXPECTED_URL_PART = "/perm";
        final String ERROR_MESSAGE = "URL не изменился после выбора города";

        citySelectPage.open();
        citySelectPage.selectCity(CITY);
        String actualUrl = driver.getCurrentUrl();

        assertTrue(actualUrl.contains(EXPECTED_URL_PART), ERROR_MESSAGE);
    }

    // ================= NEGATIVE =================
    @Test(groups = {"negative"})
    public void testNonExistentCityNotFound() {
        final String FAKE_CITY = "Город123";
        final String ERROR_MESSAGE = "Несуществующий город найден";

        citySelectPage.open();
        boolean exists = citySelectPage.isCityPresent(FAKE_CITY);

        assertFalse(exists, ERROR_MESSAGE);
    }

    @Test(groups = {"negative"})
    public void testCityCaseSensitivity() {
        final String LOWER = "москва";
        final String UPPER = "МОСКВА";

        citySelectPage.open();
        boolean lowerExists = citySelectPage.isCityPresent(LOWER);
        boolean upperExists = citySelectPage.isCityPresent(UPPER);

        assertFalse(lowerExists, "Город найден в нижнем регистре");
        assertFalse(upperExists, "Город найден в верхнем регистре");
    }
}
