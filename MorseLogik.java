package morse;

import java.util.HashMap;
import java.util.Map;

public class MorseLogik {

    private final Map<String, String> engToMorse = new HashMap<>();
    private final Map<String, String> morseToEng = new HashMap<>();

    public MorseLogik() {
        String[][] koder = {
                {"A",".-"},  {"B","-..."}, {"C","-.-."}, {"D","-.."}, {"E","."},
                {"F","..-."}, {"G","--."}, {"H","...."}, {"I",".."},  {"J",".---"},
                {"K","-.-"}, {"L",".-.."}, {"M","--"},  {"N","-."},  {"O","---"},
                {"P",".--."}, {"Q","--.-"}, {"R",".-."}, {"S","..."}, {"T","-"},
                {"U","..-"}, {"V","...-"}, {"W",".--"}, {"X","-..-"}, {"Y","-.--"},
                {"Z","--.."}
        };

        for (String[] par : koder) {
            engToMorse.put(par[0], par[1]);
            morseToEng.put(par[1], par[0]);
        }
    }

    public String tillMorse(String text) {
        if (text == null || text.trim().isEmpty()) {
            throw new IllegalArgumentException("Fel: Du måste skriva något.");
        }

        String stor = text.toUpperCase();
        StringBuilder resultat = new StringBuilder();

        for (char c : stor.toCharArray()) {
            if (c == ' ') {
                resultat.append("/ ");
            } else {
                String bokstav = String.valueOf(c);
                if (!engToMorse.containsKey(bokstav)) {
                    throw new IllegalArgumentException("Fel: Tecknet '" + c + "' stöds inte. Använd bara A-Z.");
                }
                resultat.append(engToMorse.get(bokstav)).append(" ");
            }
        }

        return resultat.toString().trim();
    }

    public String tillEngelska(String morse) {
        if (morse == null || morse.trim().isEmpty()) {
            throw new IllegalArgumentException("Fel: Du måste skriva något.");
        }

        String[] signaler = morse.trim().split(" ");
        StringBuilder resultat = new StringBuilder();

        for (String signal : signaler) {
            if (signal.equals("/")) {
                resultat.append(" ");
            } else if (!signal.isEmpty()) {
                if (!morseToEng.containsKey(signal)) {
                    throw new IllegalArgumentException("Fel: '" + signal + "' är ingen giltig morsekod.");
                }
                resultat.append(morseToEng.get(signal));
            }
        }

        return resultat.toString();
    }
}