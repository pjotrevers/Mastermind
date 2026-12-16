package basisProgrammeren1;

import java.util.Scanner;
import java.util.Random;

public class mastermind {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Helper inst = new Helper();
		Randomizer rand = new Randomizer();
//		Pionnen:
		String[] kleuren = { "blauw", "groen", "geel", "rood", "paars", "oranje" };

//		Pinnen:
		String[] pinnen = { "zwart", "wit", "leeg" };

//		Vakken:
		String[] vakken = new String[4];

//		Verborgenvakken:
		String[] verborgenVakken = rand.genereerGeheimeCode(kleuren);

		boolean hasWon = false;

		for (int l = 0; l < 10; l++) {
			inst.toonRondeInstructies(l);

			//user input
			for (int i = 0; i < 4;) {
				System.out.println("-voer in pion nummer " + (i + 1));
				String invoer = sc.next();
				boolean gevonden = false;

				for (int j = 0; j < kleuren.length; j++) {
					if (invoer.equalsIgnoreCase(kleuren[j])) {
						gevonden = true;
					}
				}

				if (gevonden) {
					vakken[i] = invoer;
					i++;
				} else {
					System.out.println("Fout! Kies alleen uit de 6 kleuren.");
				}
			}

			System.out.println("==========");
			for (int i = 0; i < 4; i++) {
				if (vakken[i].equalsIgnoreCase(verborgenVakken[i])) {
					System.out.println(pinnen[0]);
				} else {
					boolean gevonden = false;

					for (int j = 0; j < 4; j++) {
						if (vakken[i].equalsIgnoreCase(verborgenVakken[j])) {
							gevonden = true;
							break;
						}
					}
					
					if (gevonden) {
						System.out.println(pinnen[1]);
					} else {
						System.out.println(pinnen[2]);
					}
				}
			}

// 			winconditie
			if (vakken[0].equalsIgnoreCase(verborgenVakken[0]) && vakken[1].equalsIgnoreCase(verborgenVakken[1])
					&& vakken[2].equalsIgnoreCase(verborgenVakken[2])
					&& vakken[3].equalsIgnoreCase(verborgenVakken[3])) {

				System.out.println("==========");
				System.out.println("Je hebt gewonnen!");
				hasWon = true;

				if (hasWon == true) {
					l = 10;
				}
			}
		}

//		verliesconditie
		if (hasWon == false) {
			System.out.println("==========");
			System.out.println("je hebt al je pogingen gebruikt!");
			System.out.println("je hebt verloren");
		}
	}
}