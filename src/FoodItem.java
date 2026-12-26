import java.util.Objects;
public class FoodItem extends MenuItem {
    private boolean vegetarian;

    public FoodItem(String name, double price,
                    String category, boolean available,
                    boolean vegetarian) {
        super(name, price, category, available);
        this.vegetarian = vegetarian;
    }

    public boolean isVegetarian() {
        return vegetarian;
    }

    public void setVegetarian(boolean vegetarian) {
        this.vegetarian = vegetarian;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Vegetarian:" + vegetarian);
    }
    @Override
    public boolean equals(Object o) {
        if (this==o) {
            return true;
        }
        if (o==null || getClass() != o.getClass()) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        FoodItem foodItem = (FoodItem) o;
        return vegetarian == foodItem.vegetarian;
    }
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), vegetarian);
    }
}


