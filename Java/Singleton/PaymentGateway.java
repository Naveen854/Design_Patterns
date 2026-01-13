import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/*
    PaymentGatewayManager class implementing Singleton pattern
    private constructor
    static instance 
    static getter;
-----------------------------------------------------------------------------
    Not thread safe version
        -> Early Intelialization
        -> Lazy Initialization
            -> Locks are expensive
            -> Double Checked Locking
-----------------------------------------------------------------------------
*/


class PaymentGatewayManager {
    private PaymentGatewayManager() {

        // Private constructor to prevent instantiation
        System.out.println("PaymentGatewayManager instance initialized.");
    }
    private static volatile PaymentGatewayManager instance;

    private static Lock mtx = new ReentrantLock();

    public static PaymentGatewayManager getInstance(){
        if(instance == null){
            try{
                mtx.lock();
                if(instance == null){
                    instance = new PaymentGatewayManager();
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                mtx.unlock();
            }
        }
        return instance;
    }

    public void processPayment(double amount){
        System.out.println("Processing payment of amount: " + amount);
    }
}


public class PaymentGateway {
    public static void main(String[] args) {

        PaymentGatewayManager paymentGateway = PaymentGatewayManager.getInstance();

        paymentGateway.processPayment(100.0);

        // Attempt to create another instance (should return the existing instance)
        PaymentGatewayManager anotherPaymentGateway = PaymentGatewayManager.getInstance();

        // Check if both instances are the same.
        if (paymentGateway == anotherPaymentGateway) {
            System.out.println("Both instances are the same. Singleton pattern is working.");
        } else {
            System.out.println("Singleton pattern is not working correctly.");
        }
    }
}
