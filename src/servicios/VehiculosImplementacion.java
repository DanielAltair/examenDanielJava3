package servicios;

import controladores.Inicio;
import entidades.Vehiculos;

/**
 * Clase que controla las acciones para hacer con los vehiculos, como dar de alta, listar vehiculos  y baja del vehículo.
 * @author Daniel
 */
public class VehiculosImplementacion {
	
	/**
	 * Método que controla el alta del vehículo.
	 * @author Daniel
	 */
	public void altaVehiculo() {
		Vehiculos nuevoVehiculo = new Vehiculos();
		
		System.out.println("----ALTA VEHÍCULO-----");
		
		Inicio.sc.nextLine();
		
		System.out.println("Introduce la marca del vehículo: ");
		nuevoVehiculo.setMarcaVehiculo(Inicio.sc.next());
		
		System.out.println("Introduce el modelo del vehículo: ");
		nuevoVehiculo.setModeloVehiculo(Inicio.sc.next());
		
		System.out.println("Introduce el tipo de vehículo: ");
		nuevoVehiculo.setTipoVehiculo(Inicio.sc.next());
		
		
		String matricula;
		boolean matriculaValida;
		
		
		do {
			System.out.println("Introduce la matrícula: ");
			matricula = Inicio.sc.next();
		
			if(matriculaExiste(matricula)) {
			System.out.println("La matrícula ya existe, repita el alta del vehículo.");
			matriculaValida = false;
			break;
			}else {
			matriculaValida = true;
			nuevoVehiculo.setMatriculaVehiculo(matricula);
			
			System.out.println("Se ha registrado correctamente el vehículo.");
			Inicio.listaVehiculos.add(nuevoVehiculo);
				}
			
		}while(!matriculaValida);
		
	}
	
	
	/**
	 * Método que controla el listar los vehículos guardados en la lista.
	 * @author Daniel
	 */
	public void listarVehiculos() {
		
		for(Vehiculos v : Inicio.listaVehiculos) {
			System.out.println(v);
		}
		
	}
	
	/**
	 * Método que controla la baja del vehículo que elija por la matrícula que introduzca.
	 * @author Daniel
	 */
	public void bajaVehiculoXMatricula() {
		
		String matriculaBaja;
		boolean matriculaValida = false;
		
		do {	
		
		System.out.println("Introduce la matrícula a eliminar: ");
		matriculaBaja = Inicio.sc.next();
		
		for(Vehiculos v : Inicio.listaVehiculos) {
			if(v.getMatriculaVehiculo().equals(matriculaBaja)) {
				Inicio.listaVehiculos.remove(v);
				System.out.println("Vehículo dado de baja correctamente. ");
				matriculaValida = true;
				break;
			}else {
				System.out.println("Vehículo no registrado, para darse de baja primero tiene que darse de alta. ");
				matriculaValida = false;
				break;
			}

		}
	}while(!matriculaValida);
		
	}
	
	
	
	/**
	 * Método que controla si la matrícula existe o no en la lista de vehículos.
	 * @author Daniel
	 * @param matricula
	 * @return
	 */
	public boolean matriculaExiste(String matricula) {
		
		
		for(Vehiculos v : Inicio.listaVehiculos){
			if(v.getMatriculaVehiculo().equals(matricula)) {
				return true;
			}
			
		}
		
		return false;
		
	}
	

}
