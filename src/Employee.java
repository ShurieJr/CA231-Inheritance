public class Employee {
    String name , address;
    double salary;
    //
    Employee(){
        name = "Ali";
        address = "Howlwadaag.";
        salary = 300;
    }
    Employee(String name, String address, double salary) {
        this.name = name;
        this.address = address;
        this.salary = salary;
    }
    //methods
    void display(){
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
        System.out.println("Salary: " + salary);
    }
}
