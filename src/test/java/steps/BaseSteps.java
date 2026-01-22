package steps;

import config.ConfigReader;
import driver.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import pages.HomePage;

public class BaseSteps {

    HomePage homePage;

    @Given("abro el navegador en la url configurada")
    public void abro_el_navegador() {
        DriverFactory.getDriver().get(ConfigReader.get("base.url"));
        homePage = new HomePage(DriverFactory.getDriver());
    }

    @After
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}