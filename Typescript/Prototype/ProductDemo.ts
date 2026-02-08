abstract class ProductPrototype {
    public abstract clone(): ProductPrototype;
    public abstract display(): void;
}

class Product extends ProductPrototype {
    private name: string;
    private price: number;

    constructor(name: string, price:number){
        super();
        this.name = name;
        this.price = price;
    }

    public override clone() : ProductPrototype{
        return new Product(this.name, this.price)
    }

    public display(): void {
        console.log(`Product Name: ${this.name}, Product Price: ${this.price}`)
    }
}


(function(){
    let product1 = new Product('Laptop', 99999.99);
    let product2 = new Product('Monitor', 2353465.99);

    console.log("ORGINAL PRODUCT");
    product1.display();
    product2.display();

    let newProduct1 = product1.clone();
    let newProduct2 = product2.clone();

    console.log("CLONED PRODUCT");
    newProduct1.display();
    newProduct2.display();
})()