package exercici1;

abstract public class Instrument {

	private String nom = "";
	private int preu;
	
	public Instrument(String nom, int preu) {
		this.nom = nom;
		this.preu = preu;
	}
	
	abstract public String tocar();
	
	public String getNom() {
		return this.nom;
	}
	
	public int getPreu() {
		return this.preu;
	}
	
}
