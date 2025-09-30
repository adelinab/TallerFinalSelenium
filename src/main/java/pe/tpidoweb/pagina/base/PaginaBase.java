package pe.tpidoweb.pagina.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import pe.tpidoweb.menu.MenuPrincipal;

import pe.tpidoweb.helper.VisorHelper;

public class PaginaBase {

	protected WebDriver driver;
	
	protected MenuPrincipal menuPrincipal;
	
	public PaginaBase(WebDriver driver) {
		this.driver = driver;
		this.menuPrincipal = new MenuPrincipal(driver);
		PageFactory.initElements(driver, this);
	}
	
	protected void escribir(WebElement elemento, String texto) {
		elemento.clear();
		elemento.sendKeys(texto);
	}
	
	
	
	protected void seleccionar(WebElement elemento, String texto) {
		Select combo = new Select(elemento);
		combo.selectByVisibleText(texto.toUpperCase());
	}
	
	protected void click(WebElement elemento) {
		elemento.click();
	}
	
	protected void clickNVeces(WebElement elemento, int veces) {
		for (int i = 0; i < veces; i++) {
			elemento.click();

			VisorHelper.pausar();
		}
	}
}
