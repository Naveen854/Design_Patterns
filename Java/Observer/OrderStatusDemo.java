import java.util.*;

interface Observer {
    void update(Order order);
}

class Customer implements Observer {
    private String name;

    public Customer(String name){
        this.name = name;
    }

    public void update(Order order){
        System.out.println("Hello " + name + " Order #" + order.getId() + "; Order Status : " + order.getStatus());
    }
}

class Restaurant implements Observer {
    private String restaurantName;

    public Restaurant(String name){
        this.restaurantName = name;
    }

    public void update(Order order){
        System.out.println("Hello " + restaurantName + " Order #" + order.getId() + "; Order Status : " + order.getStatus());
    }
}

class DeliveryAgent implements Observer {
    private String driverName;

    public DeliveryAgent(String name){
        this.driverName = name;
    }

    public void update(Order order){
        System.out.println("Hello " + driverName + " Order #" + order.getId() + "; Order Status : " + order.getStatus());
    }
}

class CallCenter implements Observer {
    
    public void update(Order order){
        System.out.println("Call Center; Order #" + order.getId() + "; Order Status : " + order.getStatus());
    }
}


class Order {
    private int id;
    private String status;
    private List<Observer> observers = new ArrayList<Observer>();

    public Order(int id){
        this.id = id;
        this.status = "Order placed";
    }

    public int getId(){
        return id;
    }

    public String getStatus(){
        return status;
    }

    public void setStatus(String newStatus){
        status = newStatus;
        notifyObservers();
    }

    public void attach(Observer observer){
        observers.add(observer);
    }

    public void detach(Observer observer){
        observers.remove(observer);
    }

    public void notifyObservers(){
        for(Observer observer: observers){
            observer.update(this);
        }
    }
}

class OrderStatusDemo {
    public static void main(String[] args){
        Order order = new Order(123);

        Customer customer1 = new Customer("Naveen");
        Restaurant restaurant1 = new Restaurant("Family Dhaba");
        DeliveryAgent deliveryAGent1 = new DeliveryAgent("Shinchan");
        CallCenter callcenter1 = new CallCenter();

        order.attach(customer1);
        order.attach(restaurant1);
        order.attach(deliveryAGent1);
        order.attach(callcenter1);

        order.setStatus("Out of delivery");

        order.detach(callcenter1);

        order.setStatus("Delivered");
    }
}