package pe.tpidoweb.pagina.usuario;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import pe.tpidoweb.helper.VisorHelper;
import pe.tpidoweb.pagina.base.PaginaBase;

public class PaginaRegistrarUsuario extends PaginaBase {

	@FindBy(id="txtNombre")
	WebElement txtNombre;
	
	@FindBy(id="txtApellido")
	WebElement txtApellido;
	
	@FindBy(id="txtCorreo")
	WebElement txtCorreo;
	
	@FindBy(id="txtClave")
	WebElement txtClave;
	
	@FindBy(id="btnGuardar")
	WebElement btnGuardar;
	
	@FindBy(xpath="//span[@class='ui-messages-info-summary'] | //span[@class='ui-messages-error-summary'] | //span[@class='ui-messages-warn-summary']")
	WebElement lblMensaje;
	
	public PaginaRegistrarUsuario(WebDriver driver) {
		super(driver); 
	}
	
	public void ingresarNombre(String nombre) {
		escribir(txtNombre,nombre);
		
	}
	
	public void ingresarApellido(String apellido) {
		escribir(txtApellido,apellido);
		
	}
	
	public void ingresarCorreo(String correo) {
		escribir(txtCorreo,correo);
		
	}
	
	public void ingresarClave(String clave) {
		escribir(txtClave,clave);
		
	}
	
	public void clickBotonGuardar() {
		click(btnGuardar);
		
	}
	
	public String getMensaje()
	{
		VisorHelper.pausar();
		return lblMensaje.getText();
	}
}
