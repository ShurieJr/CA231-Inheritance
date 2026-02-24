package deliveryExample;
public class Delivery {
    double distance;

    Delivery(double distance){
        this.distance = distance;
    }

    double calculateCost(){
        return distance * 1;
    }

    void printCost(){
        System.out.println(" Cost = " + calculateCost());
    }
}
