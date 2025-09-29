package pe.tpidoweb.pagina.login;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import pe.tpidoweb.pagina.base.PaginaBase;

public class PaginaLogin extends PaginaBase{

	@FindBy(id = "txtUsuario") 
	WebElement txtUsuario;
	
	@FindBy(id = "txtClave")
	WebElement txtClave;
	
	@FindBy(id = "btnIniciarSesion")
	WebElement btnIniciarSesion;
	
	
	@FindBy(linkText = "Registrar nuevo usuario")
	WebElement registrarUsuario;	
	
	@FindBy(className = "ui-messages-warn-summary")
	WebElement lblMensaje;	
	
	public PaginaLogin(WebDriver driver) {
		super(driver);
	}
	
	public void iniciarSesion(String usuario, String clave) {
		txtUsuario.clear();
		txtUsuario.sendKeys(usuario);
		
		txtClave.clear();
		txtClave.sendKeys(clave);
		
		btnIniciarSesion.click();
	}
	
	public void clickRegistrarUsuario () {
		registrarUsuario.click();
	}
	
	public String getMensaje() {
		return lblMensaje.getText();
	}
	
	public void cargarPagina() {
		driver.get("http://localhost:8080/TPidoWeb/index.xhtml");
	}
}
