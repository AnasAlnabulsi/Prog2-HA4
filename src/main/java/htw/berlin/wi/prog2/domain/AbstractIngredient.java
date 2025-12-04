package htw.berlin.wi.prog2.domain;

import java.math.BigDecimal;
import java.util.Objects;

public abstract class AbstractIngredient implements Ingredient {

    private final String name;
    private final BigDecimal price;
    private final int calories;


    public AbstractIngredient(String name, BigDecimal price, int calories) {
        this.name = name;
        this.price = price;
        this.calories = calories;
    }


    @Override
    public String getName() {
        return name;
    }

    @Override
    public BigDecimal getPrice() {
        return price;
    }

    @Override
    public int getCalories() {
        return calories;
    }

    @Override
    public boolean equals(Object o) {

      AbstractIngredient that = (AbstractIngredient) o;

        String thisName = this.name == null ? null : this.name.trim();
        String thatName = that.name == null ? null : that.name.trim();
        if (!Objects.equals(thisName, thatName)) return false;

        if (this.price == null && that.price != null) return false;
        if (this.price != null && that.price == null) return false;
        if (this.price != null && that.price != null) {
            if (this.price.compareTo(that.price) != 0) return false;
        }

        return this.calories == that.calories;
    }

    @Override
    public int hashCode() {
        String nameKey = name == null ? null : name.trim();
        String priceKey = null;
        if (price != null) {
            priceKey = price.stripTrailingZeros().toPlainString();
        }
        int result = Objects.hash(getClass(), nameKey, calories);
        result = 31 * result + (priceKey == null ? 0 : priceKey.hashCode());
        return result;
    }
}