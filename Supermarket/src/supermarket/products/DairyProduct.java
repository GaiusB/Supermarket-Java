package supermarket.products;

public class DairyProduct  extends GroceryProduct{
    private Fat fat;
    private SugarLevel sugarLevel;


    //This is the constructor
public DairyProduct( String name, double price, double discount, Fat fat, SugarLevel sugarLevel ){
    super(name, price, discount);
    this.fat = fat;
    this.sugarLevel = sugarLevel;

}

public String display() {
    return (super.display() +
            "\n Fat Level : " + fat  +
            "\n Sugar Level: " + sugarLevel);
}

    public Fat getFat() {
        return fat;
    }

    public void setFat(Fat fat) {
        this.fat = fat;
    }

    public void setSugarLevel(SugarLevel sugarLevel) {
        this.sugarLevel = sugarLevel;
    }

    public SugarLevel getSugarLevel() {
        return sugarLevel;
    }
}
