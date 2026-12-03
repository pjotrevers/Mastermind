package basisProgrammeren1;

public class Helper {
	private String[] kleuren = { "blauw", "groen", "geel", "rood", "paars", "oranje" };
	
	public void toonRondeInstructies(int l) {
		System.out.println("==========");
		System.out.println("raad de kleuren 1 voor 1 \nkies uit: " + (kleuren[0] + " " + kleuren[1] + " " + kleuren[2] + " " + kleuren[3] + " " + kleuren[4] + " " + kleuren[5] ));
		System.out.println("klik enter na elke kleur die je raad");
		System.out.println("==========");
		System.out.println("ronde: " + (l  + 1));	
    }
}