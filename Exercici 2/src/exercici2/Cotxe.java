package exercici2;

public class Cotxe {
	
	private static final String marca = "";
	private static String model = "";
	private final int potencia = 0;
	
	public Cotxe(String marca, String model, int potencia) {		
		Cotxe.model = model;		
	}
	
	public static String frenar() {
		return "El vehicle està frenant";
	}
	
	public String accelerar() {
		return "El vehicle està accelerant";
	}
	
	public String getMarca() {
		return Cotxe.marca;
	}
	
	public String getModel() {
		return Cotxe.model;
	}
	
	public int getPotencia() {
		return this.potencia;
	}

}
