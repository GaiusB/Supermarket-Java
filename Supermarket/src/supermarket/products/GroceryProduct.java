package supermarket.products;

public class GroceryProduct {
   private String name;
   private double price;
    private double discount;

    //Here comes the constructor

    public GroceryProduct(String name, double price, double discount ){
        //now we define each instance of the var
        this.name = name;
        this.price = price;
        this.discount = discount;

    }


///here comes the methode

 public double getActualPrice(){
        return price - (price*discount/100);
 }

 public String display() {
     return (
             "Name: " + name + "\n" +
                     "Price: " + price + "\n" +
                     "Discount: " + discount + "%"
     );
 }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public double getDiscount() {
        return discount;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }
}
