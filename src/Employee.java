public class Employee {
    String name , address;
    double salary;
    //
    Employee(){
        name = "Ali";
        address = "Howlwadaag.";
        salary = 300;
        System.out.println("Employee Constructor");
    }
    Employee(String name, String address, double salary) {
        this.name = name;
        this.address = address;
        this.salary = salary;
        System.out.println("Employee Constructor with arguments");
    }
    //methods
    void display(){
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
        System.out.println("Salary: " + salary);
    }
    void printInfo(){}
}
