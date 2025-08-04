package exercici1;

public class Vent extends Instrument {
	
	private static String material;
	
	public Vent(String nom, int preu, String material) {
		super(nom, preu);
		Vent.material = material;
	}
	
	public String tocar() {
		return "Està sonant un instrument de vent";
	}
	
	public String getMaterial() {
		return "Aquest instrument està fet de " + material;
	}

}
