package pe.tpidoweb.pagina.pedido;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import pe.tpidoweb.helper.VisorHelper;
import pe.tpidoweb.pagina.base.PaginaBase;

public class PaginaRegistrarPedido extends PaginaBase{

	@FindBy(id = "cboProducto")
	WebElement cboProducto;
		
	@FindBy(id = "spCantidad")
	WebElement spCantidad;
	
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
		seleccionar(spCantidad,producto);
	}
	
	
	public void seleccionarCantidad(int cantidad) {
		clickNVeces(spCantidad,cantidad);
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
