package steps;

import config.ConfigReader;
import driver.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pages.HomePage;

public class BaseSteps {

    HomePage homePage;

    @Given("abro el navegador en la url configurada")
    public void abro_el_navegador() {
        DriverFactory.getDriver().get(ConfigReader.get("base.url"));
        homePage = new HomePage(DriverFactory.getDriver());
        System.out.println(homePage.getTitle());
    }

    @After
    public void tearDown() {
        DriverFactory.quitDriver();
    }

    @And("ingreso texto {string} en el campo de busqueda")
    public void ingresoTextoEnElCampoDeBusqueda(String texto) {
        HomePage.ingresoTextoBusqueda(texto);
    }

    @Then("hago click al boton {string}")
    public void hagoClickAlBoton(String boton) {
        HomePage.seleccionoBoton(boton);
    }
}