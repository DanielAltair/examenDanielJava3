package controladores;

import java.util.ArrayList;
import java.util.Scanner;

import entidades.Vehiculos;
import servicios.MenuPrincipalImplementacion;
import servicios.SubMenuAdministracionImplementacion;
import servicios.VehiculosImplementacion;
/**
 * Clase controladora de la aplicación.
 * @author Daniel
 */
public class Inicio {
	public static Scanner sc = new Scanner(System.in);
	public static ArrayList <Vehiculos> listaVehiculos = new ArrayList <>();
	public static int idVehiculoAutonumerico = 0;
/**
 * Método main que controla la aplicación.
 * @author Daniel
 * @param args
 */
	public static void main(String[] args) {
		MenuPrincipalImplementacion mpi = new MenuPrincipalImplementacion();
		SubMenuAdministracionImplementacion smai = new SubMenuAdministracionImplementacion();
		VehiculosImplementacion vi = new VehiculosImplementacion();
		
		boolean esCerrado = false;
		byte opcionUsuario;
		
		
		do {
			mpi.mostrarMenu();
			opcionUsuario = mpi.solicitarOpcion();
			
			switch(opcionUsuario) {
				case 0:
					System.out.println("Has elegido cerrar la aplicación. ");
					esCerrado = true;
					break;
				case 1:
					System.out.println("Has elegido dar de alta un vehículo. ");
					vi.altaVehiculo();
					break;
				case 2:
					System.out.println("Has elegido listar los vehículos. ");
					vi.listarVehiculos();
					break;
				case 3: 
					System.out.println("Has elegido acceder a la administración. ");
					smai.accionarSubMenu();
					break;
				default:
					System.out.println("Opción inválida.");
			
			}
			
		}while(!esCerrado);
		

	}

}
