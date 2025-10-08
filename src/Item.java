public class Item {
    private String name;
    private int price;

    Item (String name, int price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }
    public int getPrice() {
        return price;
    }

    public void display() {
        System.out.println("Item name: " + name);
        System.out.println("Item price: " +price);

    }
}
