package exercici1;

public class Percussio extends Instrument {
	
	public Percussio(String nom, int preu) {
		super(nom, preu);
	}
	
	public String tocar() {
		return "Està sonant un instrument de percussió";
	}

}
