package basisProgrammeren1;

import java.util.Random;

public class Randomizer {

    public String[] genereerGeheimeCode(String[] kleuren) {
        Random rand = new Random();
        String[] geheimeCode = new String[4];
        
        for (int i = 0; i < 4; i++) {
            int randomIndex = rand.nextInt(kleuren.length);
            geheimeCode[i] = kleuren[randomIndex];
        }
        return geheimeCode;
    }
}