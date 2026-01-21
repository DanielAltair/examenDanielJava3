package entidades;

import java.time.LocalDateTime;

import controladores.Inicio;

/**
 * Clase que tiene los getters y los setters de los vehiculos.
 * @author Daniel
 */
public class Vehiculos {
	/**
	 * Método que tiene el id autonumérico.
	 * @author Daniel
	 */
	public Vehiculos(){
		super();
		this.idVehiculo = Inicio.idVehiculoAutonumerico + 1;
		Inicio.idVehiculoAutonumerico = this.idVehiculo;
		
	}
	
	private int idVehiculo;
	private String marcaVehiculo;
	private String modeloVehiculo;
	private String matriculaVehiculo;
	private String tipoVehiculo;
	private LocalDateTime fechaAlta = LocalDateTime.now();
	
	
	public int getIdVehiculo() {
		return idVehiculo;
	}
	public void setIdVehiculo(int idVehiculo) {
		this.idVehiculo = idVehiculo;
	}
	public String getMarcaVehiculo() {
		return marcaVehiculo;
	}
	public void setMarcaVehiculo(String marcaVehiculo) {
		this.marcaVehiculo = marcaVehiculo;
	}
	public String getModeloVehiculo() {
		return modeloVehiculo;
	}
	public void setModeloVehiculo(String modeloVehiculo) {
		this.modeloVehiculo = modeloVehiculo;
	}
	public String getMatriculaVehiculo() {
		return matriculaVehiculo;
	}
	public void setMatriculaVehiculo(String matriculaVehiculo) {
		this.matriculaVehiculo = matriculaVehiculo;
	}
	public String getTipoVehiculo() {
		return tipoVehiculo;
	}
	public void setTipoVehiculo(String tipoVehiculo) {
		this.tipoVehiculo = tipoVehiculo;
	}
	public LocalDateTime getFechaAlta() {
		return fechaAlta;
	}
	public void setFechaAlta(LocalDateTime fechaAlta) {
		this.fechaAlta = fechaAlta;
	}
	
	
	/**
	 * Método toString creado con los getters y setters.
	 * @author Daniel
	 */
	
	@Override
	public String toString() {
		return "Vehiculos [idVehiculo=" + idVehiculo + ", marcaVehiculo=" + marcaVehiculo + ", modeloVehiculo="
				+ modeloVehiculo + ", matriculaVehiculo=" + matriculaVehiculo + ", tipoVehiculo=" + tipoVehiculo
				+ ", fechaAlta=" + fechaAlta + "]";
	}

}
