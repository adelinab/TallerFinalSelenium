package pe.tpidoweb.pedido.registrar;

import java.util.Map;

import org.assertj.core.api.Assertions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Managed;
import pe.tpidoweb.menu.MenuPrincipal;
import pe.tpidoweb.pagina.login.PaginaLogin;
import pe.tpidoweb.pagina.pedido.PaginaRegistrarPedido;
import pe.tpidoweb.driver.VisorDriver;
import pe.tpidoweb.driver.VisorDriver.Navegador;

public class RegistrarPedidoStep {

	
	WebDriver driver;
	PaginaLogin paginaLogin;
	PaginaRegistrarPedido paginaRegistrarPedido;
	MenuPrincipal paginaMenuPrincipal;
	
	@Before
	public void configurarDriver() {
	
		driver = VisorDriver.getDriver(Navegador.CHROME);
		paginaLogin = new PaginaLogin(driver);
		paginaRegistrarPedido = new PaginaRegistrarPedido(driver);
		paginaMenuPrincipal = new MenuPrincipal(driver);
	}
	
	
	@After
	public void cerrarDriver() {
		driver.quit();
	}
	
	@Given("cargo la página tpido web")
	public void cargarPaginaVisor() {
		paginaLogin.cargarPagina();
	}
	
	@And("inicio sesión con el usuario {string} y clave {string}") 	
	public void iniciarSesion(String usuario, String clave) {
		paginaLogin.iniciarSesion(usuario, clave);
	}
	
	@When("cargo la página registrar pedido")
	public void cargarPaginaRegistrarPedido() {
		paginaMenuPrincipal.cargarPaginaRegistrarPedido();
	}
	
	
	@And("selecciono el producto {string}")
	public void seleccionarProducto(String producto) {
		paginaRegistrarPedido.seleccionarProducto(producto);
	}
	
	@And("selecciono la cantidad a solicitar {int}")
	public void seleccionarMasCantidad(int cantidad) {
		paginaRegistrarPedido.seleccionarMasCantidad(cantidad);
	}
	
	@And("hago click en el botón más")
	public void clickBotonMas() {
		paginaRegistrarPedido.clickBotonMas();
	}
	
	
	@And("hago click en el botón guardar")
	public void clickBotonGuardar() {
		paginaRegistrarPedido.clickBotonGuardar();
	}
	
	@Then("el aplicativo muestra el mensaje {string}")
	public void verificarRegistro(String mensaje) {
		Assertions
			.assertThat(paginaRegistrarPedido.getMensaje())
			.contains(mensaje);
	}
}
