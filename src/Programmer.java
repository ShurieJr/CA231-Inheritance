public class Programmer extends Employee{
    double bonus;

    Programmer(){
        bonus = 50;
        super("Warsame" , "KM4" , 700);
    }
    Programmer(String name, String address, double salary , double bonus){
        this.bonus = bonus;
        super(name,address,salary);
    }

    void display(){
        super.display();
        System.out.println("Bonus: " + bonus);
    }

}
