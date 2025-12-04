package htw.berlin.wi.prog2.domain;

import java.math.BigDecimal;

public class Protein extends AbstractIngredient{


    Protein(String name, BigDecimal price, int calories) {
        super(name, price, calories);
    }

    @Override
    public String toString() {
        return getName();
    }
    @Override
    public Category getCategory() {
        return Category.PROTEIN;
    }
}
