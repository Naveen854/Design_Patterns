interface FurnitureItem {
    display(): void;
}

interface FurnitureFactory {
    createFurniture(): FurnitureItem;
}

class Chair implements FurnitureItem {
    display(): void {
        console.log("This is a Chair.");
    }
}

class Sofa implements FurnitureItem {
    display(): void {
        console.log("This is a Sofa.");
    }
}

class Table implements FurnitureItem {
    display(): void {
        console.log("This is a Table.");
    }
}

class ChairFactory implements FurnitureFactory {
    createFurniture(): FurnitureItem {
        return new Chair();
    }
}

class SofaFactory implements FurnitureFactory {
    createFurniture(): FurnitureItem {
        return new Sofa();
    }
}

class TableFactory implements FurnitureFactory {
    createFurniture(): FurnitureItem {
        return new Table();
    }
}

// Client code
function furnitureDemo(factory: FurnitureFactory) {
    const furniture: FurnitureItem = factory.createFurniture();
    furniture.display();
}

// Usage
const chairFactory = new ChairFactory();
furnitureDemo(chairFactory);

const sofaFactory = new SofaFactory();
furnitureDemo(sofaFactory);

const tableFactory = new TableFactory();
furnitureDemo(tableFactory);