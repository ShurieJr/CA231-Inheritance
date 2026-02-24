package deliveryExample;

public class BikeDelivery extends Delivery{

    BikeDelivery(double distance){
        super(distance);
    }

    double calculateCost(){
        return distance * 0.5;
    }
}
