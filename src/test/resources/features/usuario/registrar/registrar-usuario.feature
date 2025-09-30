Feature: Gestión usuario

	Scenario Outline: Registrar usuario
		Given cargo la página tpido web
		And hago click en el hipervínculo registrar usuario
		When ingreso el nombre de usuario <nombre>
		And ingreso el apellido de usuario <apellido>
		And ingreso el correo de usuario <correo>
		And ingreso la clave de usuario <clave>	
		And hago click en el botón guardar
		Then el aplicativo muestra el mensaje <mensajeRespuesta>
		
		
	Examples:
		| nombre | apellido | correo | clave | mensajeRespuesta |
		|"Cristy"|"Loaysa"| "cloaysa@gmail.com" | "clave123" | "Se guardó de manera correcta el Cliente"|
		|"Maura"|"Chavez"| "mc@gmail.com" | "clave456" | "Ya existe un Cliente con el mismo correo"|
		|"Mayra"|"Polo"| "mpolo@gmail.com" | "clave768" | "Se guardó de manera correcta el Cliente"|
		|"Pedro"|"Lopez"| "pl@gma" | "clave0123" | "Formato de correo no valido"|
		|"Martin"|"Luyo"| "mluyo@gmail.com" | "clave0123" | "Se guardó de manera correcta el Cliente"|
