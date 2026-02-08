
type TPaymentGateWayManager = PaymentGateWayManager | null 

class PaymentGateWayManager {
    private static instance: TPaymentGateWayManager = null;

    constructor(){
        console.log("Payment GateWay insn't initialized")
    }

    static getInstance() : TPaymentGateWayManager{
        if(!this.instance){
            this.instance = new PaymentGateWayManager()
        }
        return this.instance;
    }

    public processPayment(amount: number) : void {
        console.log("Processing payment amount ", amount)
    }
}

const paymentGateWay = PaymentGateWayManager.getInstance()
paymentGateWay?.processPayment(20)