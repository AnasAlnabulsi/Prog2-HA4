package htw.berlin.wi.prog2.data;

import htw.berlin.wi.prog2.domain.Ingredient;
import htw.berlin.wi.prog2.domain.IngredientBuilder;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

class MenuUtilsTest {


// hier musste ich die Ingredient neu implementieren, weil Ingredient interface ist

//    private final Ingredient fleisch = new Ingredient("Rindfleisch", new BigDecimal("0.03"), 3000);

    private final Ingredient fleisch = new Ingredient() {
        @Override
        public String getName() {
            return "Rindfleisch";
        }

        @Override
        public BigDecimal getPrice() {
            return new BigDecimal("0.03");
        }

        @Override
        public int getCalories() {
            return 3000;
        }

        @Override
        public Category getCategory() {
            return Category.BASE;
        }
    };

    //    private final Ingredient kaese = new Ingredient("Cheddar-Käse", new BigDecimal("0.02"), 2000);
    private final Ingredient kaese = new Ingredient() {
        @Override
        public String getName() {
            return "Cheddar-Käse";
        }

        @Override
        public BigDecimal getPrice() {
            return new BigDecimal("0.02");
        }

        @Override
        public int getCalories() {
            return 2000;
        }
        @Override
        public Category getCategory() {
            return Category.TOPPING;
        }

    };

    //    private final Ingredient gurken = new Ingredient("Gurken", new BigDecimal("0.01"), 1000);

    private final Ingredient gurken = new Ingredient() {
        @Override
        public String getName() {
            return "Gurken";
        }

        @Override
        public BigDecimal getPrice() {
            return new BigDecimal("0.01");
        }

        @Override
        public int getCalories() {
            return 1000;
        }

        @Override
        public Category getCategory() {
            return Category.TOPPING;
        }
    };


    private final Map<Long, Ingredient> testMenu = Map.of(42L, gurken, 66L, kaese, 17L, fleisch);

    @Test
    @DisplayName("should extract only the ingredient names from the Menu")
    void focusOnNames() {
        List<String> expected = List.of("Gurken", "Cheddar-Käse", "Rindfleisch");
        List<String> actual = MenuUtils.focusOnNames(testMenu);

        List<String> expectedSorted = expected.stream().sorted().collect(Collectors.toList());
        List<String> actualSorted = actual.stream().sorted().collect(Collectors.toList());

        assertEquals(expectedSorted, actualSorted);
    }

    @Test
    @DisplayName("should select the ingredient name and invert the passed map, i.e. keys become values and values become keys")
    void focusOnNameAndInvert() {
        Map<String, Long> actual = MenuUtils.focusOnNameAndInvert(testMenu);
        Map<String, Long> expected = Map.of("Gurken", 42L, "Cheddar-Käse", 66L, "Rindfleisch", 17L);
        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("should get the ingredients from the passed menu in the stated quantities of the input map")
    void ingredientsFromIdAndCount() {
        Map<Long, Integer> counts = Map.of(66L, 1, 17L, 2);

        List<Ingredient> expected = List.of(kaese, fleisch, fleisch);
        List<Ingredient> actual = MenuUtils.ingredientsFromIdAndCount(counts, testMenu);

        Comparator<Ingredient> byName = Comparator.comparing(Ingredient::getName);
        List<Ingredient> expectedSorted = expected.stream().sorted(byName).collect(Collectors.toList());
        List<Ingredient> actualSorted = actual.stream().sorted(byName).collect(Collectors.toList());

        assertEquals(expectedSorted, actualSorted);
    }


    @Test
    @DisplayName("focusOnNameAndInvert gibt bei leerer Eingabe eine leere Map zurück")
    /*
      Testet, ob die Methode focusOnNameAndInvert eine leere Map zurückgibt,
      wenn die übergebene Map der Zutaten leer ist.
     */
    void focusOnNameAndInvert_empty() {
        Map<String, Long> actual = MenuUtils.focusOnNameAndInvert(Map.of());
        assertTrue(actual.isEmpty());
    }


    @Test
    @DisplayName("ingredientsFromIdAndCount gibt bei leeren Mengen eine leere Liste zurück")
    /*
      Testet, ob die Methode ingredientsFromIdAndCount eine leere Liste zurückgibt,
      wenn die übergebene Map der IDs und Mengen leer ist.
     */
    void ingredientsFromIdAndCount_empty() {
        // hier musste ich die Ingredient neu implementieren, weil Ingredient interface ist.
        Ingredient ing = new Ingredient() {
            @Override
            public String getName() {
                return "x";
            }

            @Override
            public BigDecimal getPrice() {
                return new BigDecimal("0.1");
            }

            @Override
            public int getCalories() {
                return 10;
            }
            @Override
            public Category getCategory() {
                return Category.BASE;
            }
        };
        Map<Long, Ingredient> articles = Map.of(1L, ing);
        List<Ingredient> actual = MenuUtils.ingredientsFromIdAndCount(Map.of(), articles);
        assertTrue(actual.isEmpty());
    }


}