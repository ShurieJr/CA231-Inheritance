package deliveryExample;

public class TruckDelivery extends Delivery{

    TruckDelivery(double distance){
        super(distance);
    }

    double calculateCost(){
        return distance * 2;    
    }

    //main mehthod
    static void main() {
        TruckDelivery t1 = new TruckDelivery(10);
        BikeDelivery b1 = new BikeDelivery(10);
        t1.printCost();
        b1.printCost();
    }
}
