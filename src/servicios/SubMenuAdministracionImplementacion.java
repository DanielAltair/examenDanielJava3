package servicios;

import controladores.Inicio;
/**
 * Clase que controla el submenú.
 * @author Daniel
 */
public class SubMenuAdministracionImplementacion implements MenuInterfaz {

	@Override
	public void mostrarMenu() {
		System.out.println("----MENÚ ADMINISTRACIÓN----");
		System.out.println("0. Volver al menú principal");
		System.out.println("1. Baja de vehículo");
		System.out.println("---------------------------");

	}

	@Override
	public byte solicitarOpcion() {
byte opcionUsuario;
		
		System.out.println("Elija una opción:");
		opcionUsuario = Inicio.sc.nextByte();
		
		return opcionUsuario;
	}
	
	/**
	 * Método que acciona el submenú de la aplicación.
	 * @author Daniel
	 */
	public void accionarSubMenu() {
		VehiculosImplementacion vi = new VehiculosImplementacion();
		
		boolean esCerrado = false;
		byte opcionUsuario;
		
		do {
			
			mostrarMenu();
			opcionUsuario = solicitarOpcion();
			
			switch(opcionUsuario) {
				case 0:
					
					System.out.println("Has elegido volver al menú principal.");
					esCerrado = true;
					break;
					
				case 1:
					vi.bajaVehiculoXMatricula();
					break;
					
				default:
					
					System.out.println("Opción inválida.");

			}
			
		}while(!esCerrado);
		
	}

}
