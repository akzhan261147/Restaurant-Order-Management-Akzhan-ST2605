import java.util.Objects;
public class DrinkItem extends MenuItem{
    private int volumeMl;
    public DrinkItem(String name, double price,
                      String category, boolean available,
                      int volumeMl) {
        super(name, price, category, available);
        this.volumeMl = volumeMl;
    }
    public int getVolumeMl() {
        return volumeMl;
    }
    public void setVolumeMl(int volumeMl) {
        this.volumeMl = volumeMl;
    }
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Volume:"+ volumeMl + " ml");
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o==null || getClass() != o.getClass()) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        DrinkItem drinkItem = (DrinkItem) o;
        return volumeMl==drinkItem.volumeMl;
    }
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), volumeMl);
    }
}

