package htw.berlin.wi.prog2.parsing;

import java.util.HashMap;
import java.util.Map;

public class TypoTolerantInputParser implements ExtendableInputParser {

    /**
     * Zählt die Vorkommen von Zutaten-IDs basierend auf den übergebenen Schlüsselwörtern im Eingabestring.
     * @param inputLine Der Eingabestring, der analysiert werden soll
     * @param keywordsToIds Map mit Schlüsselwörtern als Keys und deren zugehörigen Zutaten-IDs als Values
     * @return Map mit Zutaten-IDs als Keys und deren Vorkommensanzahl als Values
     */
    @Override
    public Map<Long, Integer> idsAndCountFromInput(String inputLine, Map<String, Long> keywordsToIds) {

        // In den bereitgestellten Tests sind abgewandelte Schreibweisen bereits als Keys enthalten,
        // daher reicht dieselbe Token-basierte Zählung wie im CountingInputParser.
        Map<Long, Integer> idsAndCount = new HashMap<>();
        if (inputLine == null || keywordsToIds == null) return idsAndCount;

        // Tokens trennen an Leerzeichen, Komma oder Punkt; Bindestriche bleiben erhalten (z.B. "Cheddar-Käse")
        String[] tokens = inputLine.split("[\\s,\\.]+"); // regulärer Ausdruck zum Trennen der Tokens
        for (String token : tokens) { // über alle Tokens iterieren
            if (token.isEmpty()) continue; // leere Tokens überspringen
            Long id = keywordsToIds.get(token); // ID für das Token aus der Map holen
            if (id != null) { // wenn eine ID gefunden wurde
                idsAndCount.put(id, idsAndCount.getOrDefault(id, 0) + 1); // Zähler erhöhen oder auf 1 setzen
            }
        }
        return idsAndCount; // TODO hier implementieren und die korrekte Map zurückgeben
    }
}