package htw.berlin.wi.prog2.data;

import htw.berlin.wi.prog2.domain.Ingredient;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MenuUtils {

    public static List<String> focusOnNames(Map<Long, Ingredient> articles) {
        List<String> names = new ArrayList<>();
        for (Ingredient art : articles.values()) names.add(art.getName());
        return names;
    }

    /**
     * Fokussiert auf die Namen der Zutaten
     * @param articles Map mit Zutaten-IDs als Keys und den entsprechenden Ingredient-Objekten als Values
     * @return Map mit Zutaten-Namen als Keys und deren IDs als Values
     */
    // Invertiert die übergebene Map, sodass die Namen der Zutaten die Keys und die IDs die Values sind
    public static Map<String, Long> focusOnNameAndInvert(Map<Long, Ingredient> articles) {

        Map<String, Long> inverted = new HashMap<>(); // neues leeres Map-Objekt erstellen
        for (Map.Entry<Long, Ingredient> e : articles.entrySet()) { // über alle Einträge der übergebenen Map iterieren
            if (e.getValue() != null && e.getValue().getName() != null) { // null-Prüfung
                inverted.put(e.getValue().getName(), e.getKey()); // Name als Key, ID als Value in die neue Map einfügen
            }
        }
        return inverted; // TODO hier implementieren und korrekte Ergebnis-Map zurückgeben
    }

    /**
     * Erstellt eine Liste von Zutaten basierend auf der übergebenen Map von IDs und deren Mengen.
     * @param idsAndCount Map mit Zutaten-IDs als Keys und deren Mengen als Values
     * @param articles Map mit Zutaten-IDs als Keys und den entsprechenden Ingredient-Objekten als Values
     * @return Liste von Zutaten
     */

    // Gibt eine Liste von Zutaten zurück, basierend auf der übergebenen Map von IDs und deren Mengen
    public static List<Ingredient> ingredientsFromIdAndCount(Map<Long, Integer> idsAndCount, Map<Long, Ingredient> articles) {

        // Ergebnis-Liste initialisieren
        List<Ingredient> result = new ArrayList<>(); // neues leeres Listen-Objekt erstellen
        if (idsAndCount == null || articles == null) return result; // null-Prüfung
        for (Map.Entry<Long, Integer> e : idsAndCount.entrySet()) { // über alle Einträge der übergebenen Map iterieren
            Long id = e.getKey(); // ID der Zutat
            Integer count = e.getValue(); // Menge der Zutat
            Ingredient ing = articles.get(id); // Zutat aus der Artikel-Map holen
            if (ing == null || count == null || count <= 0) continue; // null-Prüfung und Menge > 0
            for (int i = 0; i < count; i++) { // Menge der Zutat berücksichtigen
                result.add(ing); // Zutat zur Ergebnis-Liste hinzufügen
            }
        }
        return result; // TODO hier implementieren und korrekte Ergebnis-Liste zurückgeben
    }
}