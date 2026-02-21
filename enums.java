

enum Laptop{
    Macbook(2000),XPS(2200),Surface(),Thinkpad(1500);

    private int price;

    private Laptop() {
        price=500;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    private Laptop(int price) {
        this.price = price;
        System.out.println("in laptop "+this.name());
    }
}
public class  enums {
    public static void main(String args[]){
        
    for(Laptop lap: Laptop.values()){
        System.out.println(lap+ " : " +lap.getPrice());
    }
    }
}
