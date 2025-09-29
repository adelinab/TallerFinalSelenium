package pe.tpidoweb.registrarusuario;

import org.assertj.core.api.Assertions;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Managed;
import pe.tpidoweb.pagina.login.PaginaLogin;
import pe.tpidoweb.pagina.usuario.PaginaRegistrarUsuario;

public class RegistrarUsuarioStep {

	@Managed
	WebDriver driver;
	PaginaLogin paginaLogin;
	PaginaRegistrarUsuario paginaRegistrarUsuario;
	
	
	@Before
	public void configurarDriver() {
		paginaLogin = new PaginaLogin(driver);
		paginaRegistrarUsuario = new PaginaRegistrarUsuario(driver);
		
	}
	
	
	@After
	public void cerrarDriver() {
		driver.quit();
	}
	
	@Given("cargo la página tpido web")
	public void cargarPaginaVisor() {
		paginaLogin.cargarPagina();
	}
	
	@And("hago click en el hipervínculo registrar usuario")
	public void clickRegistrarUsuario() {
		paginaLogin.clickRegistrarUsuario();
	}
	
	@When("ingreso el nombre de usuario {string}")
	public void ingresarNombreUsuario(String nombre) {
		paginaRegistrarUsuario.ingresarNombre(nombre);
	}
	
	
	@And("ingreso el apellido de usuario {string}")
	public void ingresarApellidoUsuario(String apellido) {
		paginaRegistrarUsuario.ingresarApellido(apellido);
	}
	
	@And("ingreso el correo de usuario {string}")
	public void ingresarCorreoUsuario(String correo) {
		paginaRegistrarUsuario.ingresarCorreo(correo);
	}
	
	@And("ingreso la clave de usuario {string}")
	public void ingresarClaveoUsuario(String clave) {
		paginaRegistrarUsuario.ingresarClave(clave);
	}
	
	
	@And("hago click en el botón guardar")
	public void clickBotonGuardar() {
		paginaRegistrarUsuario.clickBotonGuardar();
	}
	
	@Then("el aplicativo muestra el mensaje {string}")
	public void validarMsje(String mensaje) {
		Assertions
		.assertThat(paginaRegistrarUsuario.getMensaje())
		.isEqualTo(mensaje);
	}
}
