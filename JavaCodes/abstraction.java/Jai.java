abstract class Delivery {
    double orderAmount;
    Delivery(double orderAmount) {
        this.orderAmount = orderAmount;
    }
    abstract double getDeliveryCharge();
    void showCharge() {
        System.out.println("Delivery charge: " + getDeliveryCharge());
    }
}
class StandardDelivery extends Delivery {
    StandardDelivery(double orderAmount) {
        super(orderAmount);
    }
    double getDeliveryCharge() {
        return orderAmount * 0.05;
    }
}
class ExpressDelivery extends Delivery {
    ExpressDelivery(double orderAmount) {
        super(orderAmount);
    }
    double getDeliveryCharge() {
        return orderAmount * 0.10;
    }
}

public class Jai {
    public static void main(String[] args) {
        double amount = 1000;
        Delivery standard = new StandardDelivery(amount);
        Delivery express = new ExpressDelivery(amount);
        standard.showCharge();
        express.showCharge();
    }
}


