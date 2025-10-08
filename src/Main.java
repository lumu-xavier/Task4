
public class Main {
    public static void main(String[] args) {
        Bag myBag = new Bag();

        Item book = new Item("Book", 5000);
        Item phone = new Item("Phone", 300000);
        Item Shirts = new Item("Shirts", 8000);

        System.out.println("Items alone: ");
        book.display();
        phone.display();

        System.out.println("Putting in the bag: ");
        myBag.putInBag(book);
        myBag.putInBag(Shirts);
        myBag.putInBag(Shirts);

        System.out.println("contents in the bag: ");
        myBag.showBag();

        System.out.println("Items in the bag still existing Alone: ");
        book.display();
        phone.display();
        System.out.println("This is in branch4...");
    }
}