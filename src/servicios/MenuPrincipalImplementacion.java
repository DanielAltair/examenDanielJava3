package servicios;

import controladores.Inicio;

/**
 * Clase que controla el menú principal.
 * @author Daniel
 */
public class MenuPrincipalImplementacion implements MenuInterfaz {

	@Override
	public void mostrarMenu() {
		
		System.out.println("----MENÚ PRINCIPAL----");
		System.out.println("0. Cerrar aplicación");
		System.out.println("1. Alta vehículo");
		System.out.println("2. Listar vehículos");
		System.out.println("3. Acceso administración");
		System.out.println("----------------------");


	}

	@Override
	public byte solicitarOpcion() {
		byte opcionUsuario;
		
		System.out.println("Elija una opción:");
		opcionUsuario = Inicio.sc.nextByte();
		
		return opcionUsuario;
	}

}
