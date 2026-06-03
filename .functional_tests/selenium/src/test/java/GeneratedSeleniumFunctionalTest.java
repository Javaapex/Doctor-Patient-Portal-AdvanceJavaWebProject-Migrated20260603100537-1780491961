import java.net.URI;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

class GeneratedSeleniumFunctionalTest {
    @Test
    void Legacy_route__admin_doctorjsp_loads() throws Exception {
        String remoteUrl = System.getenv().getOrDefault("SELENIUM_REMOTE_URL", "http://localhost:4444/wd/hub");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:58720");
        WebDriver driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        try {
            driver.get(baseUrl + "/admin/doctor.jsp");
            assertNotNull(driver.getPageSource());
            assertFalse(driver.getPageSource().isBlank());
        } finally {
            driver.quit();
        }
    }
    @Test
    void Legacy_route__admin_edit_doctorjsp_loads() throws Exception {
        String remoteUrl = System.getenv().getOrDefault("SELENIUM_REMOTE_URL", "http://localhost:4444/wd/hub");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:58720");
        WebDriver driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        try {
            driver.get(baseUrl + "/admin/edit_doctor.jsp");
            assertNotNull(driver.getPageSource());
            assertFalse(driver.getPageSource().isBlank());
        } finally {
            driver.quit();
        }
    }
    @Test
    void Legacy_route__admin_indexjsp_loads() throws Exception {
        String remoteUrl = System.getenv().getOrDefault("SELENIUM_REMOTE_URL", "http://localhost:4444/wd/hub");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:58720");
        WebDriver driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        try {
            driver.get(baseUrl + "/admin/index.jsp");
            assertNotNull(driver.getPageSource());
            assertFalse(driver.getPageSource().isBlank());
        } finally {
            driver.quit();
        }
    }
    @Test
    void Legacy_route__admin_patientjsp_loads() throws Exception {
        String remoteUrl = System.getenv().getOrDefault("SELENIUM_REMOTE_URL", "http://localhost:4444/wd/hub");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:58720");
        WebDriver driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        try {
            driver.get(baseUrl + "/admin/patient.jsp");
            assertNotNull(driver.getPageSource());
            assertFalse(driver.getPageSource().isBlank());
        } finally {
            driver.quit();
        }
    }
    @Test
    void Legacy_route__admin_view_doctorjsp_loads() throws Exception {
        String remoteUrl = System.getenv().getOrDefault("SELENIUM_REMOTE_URL", "http://localhost:4444/wd/hub");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:58720");
        WebDriver driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        try {
            driver.get(baseUrl + "/admin/view_doctor.jsp");
            assertNotNull(driver.getPageSource());
            assertFalse(driver.getPageSource().isBlank());
        } finally {
            driver.quit();
        }
    }
    @Test
    void Legacy_route__admin_loginjsp_loads() throws Exception {
        String remoteUrl = System.getenv().getOrDefault("SELENIUM_REMOTE_URL", "http://localhost:4444/wd/hub");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:58720");
        WebDriver driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        try {
            driver.get(baseUrl + "/admin_login.jsp");
            assertNotNull(driver.getPageSource());
            assertFalse(driver.getPageSource().isBlank());
        } finally {
            driver.quit();
        }
    }
    @Test
    void Legacy_route__change_passwordjsp_loads() throws Exception {
        String remoteUrl = System.getenv().getOrDefault("SELENIUM_REMOTE_URL", "http://localhost:4444/wd/hub");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:58720");
        WebDriver driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        try {
            driver.get(baseUrl + "/change_password.jsp");
            assertNotNull(driver.getPageSource());
            assertFalse(driver.getPageSource().isBlank());
        } finally {
            driver.quit();
        }
    }
    @Test
    void Legacy_route__doctor_commentjsp_loads() throws Exception {
        String remoteUrl = System.getenv().getOrDefault("SELENIUM_REMOTE_URL", "http://localhost:4444/wd/hub");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:58720");
        WebDriver driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        try {
            driver.get(baseUrl + "/doctor/comment.jsp");
            assertNotNull(driver.getPageSource());
            assertFalse(driver.getPageSource().isBlank());
        } finally {
            driver.quit();
        }
    }
    @Test
    void Legacy_route__doctor_edit_profilejsp_loads() throws Exception {
        String remoteUrl = System.getenv().getOrDefault("SELENIUM_REMOTE_URL", "http://localhost:4444/wd/hub");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:58720");
        WebDriver driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        try {
            driver.get(baseUrl + "/doctor/edit_profile.jsp");
            assertNotNull(driver.getPageSource());
            assertFalse(driver.getPageSource().isBlank());
        } finally {
            driver.quit();
        }
    }
    @Test
    void Legacy_route__doctor_indexjsp_loads() throws Exception {
        String remoteUrl = System.getenv().getOrDefault("SELENIUM_REMOTE_URL", "http://localhost:4444/wd/hub");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:58720");
        WebDriver driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        try {
            driver.get(baseUrl + "/doctor/index.jsp");
            assertNotNull(driver.getPageSource());
            assertFalse(driver.getPageSource().isBlank());
        } finally {
            driver.quit();
        }
    }
    @Test
    void Legacy_route__doctor_patientjsp_loads() throws Exception {
        String remoteUrl = System.getenv().getOrDefault("SELENIUM_REMOTE_URL", "http://localhost:4444/wd/hub");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:58720");
        WebDriver driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        try {
            driver.get(baseUrl + "/doctor/patient.jsp");
            assertNotNull(driver.getPageSource());
            assertFalse(driver.getPageSource().isBlank());
        } finally {
            driver.quit();
        }
    }
    @Test
    void Legacy_route__doctor_loginjsp_loads() throws Exception {
        String remoteUrl = System.getenv().getOrDefault("SELENIUM_REMOTE_URL", "http://localhost:4444/wd/hub");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:58720");
        WebDriver driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        try {
            driver.get(baseUrl + "/doctor_login.jsp");
            assertNotNull(driver.getPageSource());
            assertFalse(driver.getPageSource().isBlank());
        } finally {
            driver.quit();
        }
    }
    @Test
    void Legacy_route__indexjsp_loads() throws Exception {
        String remoteUrl = System.getenv().getOrDefault("SELENIUM_REMOTE_URL", "http://localhost:4444/wd/hub");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:58720");
        WebDriver driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        try {
            driver.get(baseUrl + "/index.jsp");
            assertNotNull(driver.getPageSource());
            assertFalse(driver.getPageSource().isBlank());
        } finally {
            driver.quit();
        }
    }
    @Test
    void Legacy_route__signupjsp_loads() throws Exception {
        String remoteUrl = System.getenv().getOrDefault("SELENIUM_REMOTE_URL", "http://localhost:4444/wd/hub");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:58720");
        WebDriver driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        try {
            driver.get(baseUrl + "/signup.jsp");
            assertNotNull(driver.getPageSource());
            assertFalse(driver.getPageSource().isBlank());
        } finally {
            driver.quit();
        }
    }
    @Test
    void Legacy_route__user_appointmentjsp_loads() throws Exception {
        String remoteUrl = System.getenv().getOrDefault("SELENIUM_REMOTE_URL", "http://localhost:4444/wd/hub");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:58720");
        WebDriver driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        try {
            driver.get(baseUrl + "/user_appointment.jsp");
            assertNotNull(driver.getPageSource());
            assertFalse(driver.getPageSource().isBlank());
        } finally {
            driver.quit();
        }
    }
    @Test
    void Legacy_route__user_loginjsp_loads() throws Exception {
        String remoteUrl = System.getenv().getOrDefault("SELENIUM_REMOTE_URL", "http://localhost:4444/wd/hub");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:58720");
        WebDriver driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        try {
            driver.get(baseUrl + "/user_login.jsp");
            assertNotNull(driver.getPageSource());
            assertFalse(driver.getPageSource().isBlank());
        } finally {
            driver.quit();
        }
    }
    @Test
    void Legacy_route__view_appointmentjsp_loads() throws Exception {
        String remoteUrl = System.getenv().getOrDefault("SELENIUM_REMOTE_URL", "http://localhost:4444/wd/hub");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:58720");
        WebDriver driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        try {
            driver.get(baseUrl + "/view_appointment.jsp");
            assertNotNull(driver.getPageSource());
            assertFalse(driver.getPageSource().isBlank());
        } finally {
            driver.quit();
        }
    }
    @Test
    void Session_handling__Logout() throws Exception {
        String remoteUrl = System.getenv().getOrDefault("SELENIUM_REMOTE_URL", "http://localhost:4444/wd/hub");
        String baseUrl = System.getenv().getOrDefault("BASE_URL", "http://localhost:58720");
        WebDriver driver = new RemoteWebDriver(URI.create(remoteUrl).toURL(), new ChromeOptions());
        try {
            driver.get(baseUrl + "/user/index.jsp");
            driver.findElement(By.cssSelector("button[type='submit']")).click();
            assertTrue(driver.getCurrentUrl().contains("/user_login.jsp"));
        } finally {
            driver.quit();
        }
    }
}
