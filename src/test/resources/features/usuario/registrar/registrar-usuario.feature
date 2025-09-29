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
		|"Vane"|"Suarez"| "vsuarez@gmail.com" | "vsuarez123" | "Se guardó de manera correcta el Cliente"|
		|"Maura"|"Chavez"| "vsuarez@gmail.com" | "mchavez123" | "Ya existe un Cliente con el mismo correo"|
		|"Raysa"|"Canales"| "rcanales@gmail.com" | "rcanales123" | "Se guardó de manera correcta el Cliente"|
		|"Pedro"|"Lopez"| "plopez@gmai" | "plopez123" | "Formato de correo no valido"|
		|"Martin"|"Lulo"| "mlulo@gmail.com" | "mlulo123" | "Se guardó de manera correcta el Cliente"|
