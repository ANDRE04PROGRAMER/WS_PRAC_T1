package caso1;

public class taxi {
	private int placa;
	private String marca, modelo;
	private double kilometraje;
	
	public taxi(int placa, String marca, String modelo, double kilometraje) {
		this.placa = placa;
		this.marca = marca;
		this.modelo = modelo;
		this.kilometraje = kilometraje;
	}

	public int getPlaca() {
		return placa;
	}

	public void setPlaca(int placa) {
		this.placa = placa;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public double getKilometraje() {
		return kilometraje;
	}

	public void setKilometraje(double kilometraje) {
		this.kilometraje = kilometraje;
	}
}
