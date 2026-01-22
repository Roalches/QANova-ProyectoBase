package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    @FindBy(xpath = "//div/textarea[@title='Buscar']")
    private static WebElement campoBusqueda;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public static void ingresoTextoBusqueda(String Texto){
        sendText(campoBusqueda, Texto);
    }

    public static void seleccionoBoton(String boton){
        String xpath = "//div/center/input[@value='"+boton+"'][1]";
        WebElement element = findElementByXpath(xpath, 5);
        click(element);
    }



}