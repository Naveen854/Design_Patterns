interface FurnitureItem {
    void display();
}

interface FurnitureItemFactory {
    FurnitureItem createItem();
}

class Chair implements FurnitureItem {
    @Override
    public void display() {
        System.out.println("This is a Chair.");
    }
}

class Table implements FurnitureItem {
    @Override
    public void display() {
        System.out.println("This is a Table.");
    }
}

class Sofa implements FurnitureItem {
    @Override
    public void display() {
        System.out.println("This is a Sofa.");
    }
}

class ChairFactory implements FurnitureItemFactory {
    @Override
    public FurnitureItem createItem() {
        return new Chair();
    }
}

class TableFactory implements FurnitureItemFactory {
    @Override
    public FurnitureItem createItem() {
        return new Table();
    }
}

class SofaFactory implements FurnitureItemFactory {
    @Override
    public FurnitureItem createItem() {
        return new Sofa();
    }
}

public class FurnitureDemo {
    public static void main(String[] args) {
       ChairFactory chairFactory = new ChairFactory();
       FurnitureItem chair = chairFactory.createItem();
       chair.display();

        TableFactory tableFactory = new TableFactory();
        FurnitureItem table = tableFactory.createItem();
        table.display();

        SofaFactory sofaFactory = new SofaFactory();
        FurnitureItem sofa = sofaFactory.createItem();
        sofa.display();
    }
}