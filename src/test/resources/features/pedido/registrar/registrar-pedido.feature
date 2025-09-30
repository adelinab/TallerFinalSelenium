Feature: Gestión pedido

	Scenario Outline: Registrar pedido
		Given cargo la página tpido web
		And inicio sesión con el usuario <usuario> y clave <clave>
		When cargo la página registrar pedido
		And selecciono el producto <producto1> 
		And selecciono la cantidad a solicitar <cantidadsolicitar1>
		And hago click en el botón más
		And selecciono el producto <producto2> 
		And selecciono la cantidad a solicitar <cantidadsolicitar2>
		And hago click en el botón más
		And hago click en el botón guardar
		Then el aplicativo muestra el mensaje <mensajeEsperado>
		
		
	Examples:
		| usuario | clave | producto1 | cantidadsolicitar1 | producto2 | cantidadsolicitar2 | mensajeEsperado |
		|"cperez@gmail.com"|"clave123"| "INCA COLA" | 2 | "PRINCESA"| 3 | "Se guardó de manera correcta el Pedido con ID" | 
		|"mc@gmail.com"|"clave456"| "SUBLIME" | 1 | "LIMON ARCOR"| 2 | "Se guardó de manera correcta el Pedido con ID" | 
		|"rc@gmail.com"|"clave768"| "FRESA AMBROSOLI" | 3 | "COCA COLA"| 5 | "Se guardó de manera correcta el Pedido con ID" | 
		
