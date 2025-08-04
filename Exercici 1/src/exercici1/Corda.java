package exercici1;

public class Corda extends Instrument {
	
	public Corda(String nom, int preu) {
		super(nom, preu);
	}
	
	public String tocar() {
		return "Està sonant un instrument de corda";
	}

}
