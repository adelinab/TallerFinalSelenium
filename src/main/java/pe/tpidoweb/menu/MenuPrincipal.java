package pe.tpidoweb.menu;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import pe.tpidoweb.pagina.pedido.PaginaRegistrarPedido;

public class MenuPrincipal {

	@FindBy(xpath = "//div[@class='menu']/div")
	WebElement menuHamburguesa;
	
	@FindBy(xpath = "//span[contains(text(),'Pedido')]")
	WebElement menuModuloPedido;
	
	@FindBy(linkText = "Registrar Pedido")
	WebElement menuRegistrarPedido;
	
	WebDriver driver;
	
	public MenuPrincipal(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	public PaginaRegistrarPedido cargarPaginaRegistrarPedido() {
		menuHamburguesa.click();
		menuModuloPedido.click();
		menuRegistrarPedido.click();
		return new PaginaRegistrarPedido(driver);
	}
	
	
}
