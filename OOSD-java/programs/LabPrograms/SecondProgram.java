abstract class Payment {
    abstract void makePayment();
    abstract void cancelPayment();
}

class CreditCardPayment extends Payment{
    void makePayment(){
        System.out.println("Payment made using Credit Card.");
    }

    void cancelPayment(){
        System.out.println("Payment cancelled using Credit Card.");
    }

}

class PaypalPayment extends Payment{
    void makePayment(){
        System.out.println("Payment made using Paypal.");
    }

    void cancelPayment(){
        System.out.println("Payment cancelled using Paypal.");
    }

}

public class SecondProgram{
    public static void main(String[] args){
        Payment p1 = new CreditCardPayment();
        p1.makePayment();
        p1.cancelPayment();

        System.out.println();

        Payment p2 = new PaypalPayment();
        p2.makePayment();
        p2.cancelPayment();


    }
}