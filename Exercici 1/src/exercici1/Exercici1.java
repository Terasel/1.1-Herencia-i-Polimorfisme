package exercici1;

public class Exercici1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Vent instrument1 = new Vent("Clarinet", 150, "fusta");
		Corda instrument2 = new Corda("Violí", 500);
		Percussio instrument3 = new Percussio("Tambor", 75);
		
		System.out.println(instrument1.tocar());
		System.out.println(instrument2.tocar());
		System.out.println(instrument3.tocar());
		System.out.println(new Vent("Oboè", 250, "fusta"));
		System.out.println(instrument1.getMaterial());

	}

}
