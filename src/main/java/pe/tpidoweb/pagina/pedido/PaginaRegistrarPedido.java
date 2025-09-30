package pe.tpidoweb.pagina.pedido;



import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import pe.tpidoweb.helper.VisorHelper;
import pe.tpidoweb.pagina.base.PaginaBase;

public class PaginaRegistrarPedido extends PaginaBase{

	@FindBy(id = "cboProducto_label")
	WebElement cboProducto;
	
	@FindBy(id = "cboProducto_input")
	WebElement cboProductoLista;
		

	
	//@FindBy(xpath = "//span[@id='spCantidad']/input")
	@FindBy(id = "spCantidad_input")
	WebElement cantidadInput;
	
	@FindBy(id = "j_idt25")
	WebElement btnMas;
	
	@FindBy(id = "j_idt41")
	WebElement btnGuardar;	
	
	
	@FindBy(xpath="//span[@class='ui-messages-warn-summary'] | //span[@class='ui-messages-info-summary']")
	WebElement lblMensaje;
		
	
	
	public PaginaRegistrarPedido(WebDriver driver) {
		super(driver);
	}
	
	public void seleccionarProducto(String producto) {
		click(cboProducto);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement optionToSelect = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//li[@data-label='" + producto + "']")
			));

			click(optionToSelect);
	}
	
	
	public void seleccionarMasCantidad(int cantidad) {
		VisorHelper.pausar();
		escribir(cantidadInput, String.valueOf(cantidad));
		
	}
	
	public void clickBotonMas() {
		click(btnMas);
	}
	
	public void clickBotonGuardar() {
		click(btnGuardar);
	}
	
	public String getMensaje() {
		VisorHelper.pausar();
		return lblMensaje.getText();
	}
	
	
}
