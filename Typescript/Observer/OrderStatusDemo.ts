interface Observer {
    update(order: Order): void;
}

class Customer implements Observer {
    private name: string;

    constructor(name: string){
        this.name = name;
    }

    public update(order: Order){
        console.log("Hello, ", this.name, "Your Order#",order.getId() ," status is :", order.getStatus());
    }
}

class Restaurant implements Observer {
    private name : string;

    constructor(name: string){
        this.name = name;
    }

    public update(order: Order){
        console.log("Restatuant ", this.name,"; Order #", order.getId(), " Order Status : ", order.getStatus())
    }
}

class DeliveryAgent implements Observer{
    private driverName: string;

    constructor(name: string){
        this.driverName = name;
    }

    public update(order: Order){
        console.log("Driver ", this.driverName, " Order #", order.getId(), " Order Status : ", order.getStatus());
    }
}

class CallCenter implements Observer {

    public update(order: Order) : void {
        console.log("Call center ", "Order Id#", order.getId(), "Order Status : ", order.getStatus())
    }
}


class Order {
    private id: string;
    private status: string | undefined;
    private observers : Observer[] = []
    constructor(id: string, status = undefined){
        this.id = id;
        this.status = status;
    }

    public getId(): string {
        return this.id;
    }

    public getStatus(): string | undefined {
        return this.status;
    }

    public setStatus(newStatus: string) : void{
        this.status = newStatus;
        this.notifyObservers()
    }

    public attach(observer: Observer): void{
        this.observers.push(observer)
    }

    public detach(observer: Observer): void{
        this.observers = this.observers.filter(ob=> ob !== observer);
    }

    public notifyObservers() : void{
        for(let observer of this.observers){
            observer.update(this)
        }
    }

}



(function(){
    const order: Order = new Order("123")

    const customer1 = new Customer("naveen")
    const restuarnat1 = new Restaurant("Family Dhaba")
    const delveryAgent1 = new DeliveryAgent("Mike")
    const callcenter = new CallCenter()

    order.attach(customer1)
    order.attach(restuarnat1)
    order.attach(delveryAgent1)
    order.attach(callcenter)
    
    order.setStatus("Out of delivery")

    order.detach(callcenter)

    order.setStatus("Delivered")
})()