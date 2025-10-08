class Bag {
    Item[] items;
    int count;

    Bag() {
        items = new Item[3];
        count = 0;
    }

    void putInBag(Item item) {
        if (count < 3) {
            items[count] = item;
            count++;
            System.out.println("Put " + item.getName() + " in the bag");
        }
    }

    void showBag() {
        System.out.print("Bag contains: ");
        for (int i = 0; i < count; i++) {
            items[i].display();
        }
    }


}
