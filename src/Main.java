//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws IOException{

    FileReader fr = new FileReader("data.txt");


    try {
        Programmer pr = null;
        //System.out.println(pr.toString()); //exception
        int num1=2 , num2 =2;
        System.out.println(num1 / num2); // /by zero
    }
    catch (NullPointerException e) {
        System.out.println("null pointer exception!");
    }
    catch (ArithmeticException e) {
        System.out.println("Arithmetic exception!");
    }
    finally {
        System.out.println("Finally Block!");
    }


    System.out.println("Welcome to Programming!");
    System.out.println("advanced java!");

}

void setAge(int age)  {
    if(age > 0)
        System.out.println("Age is greater than zero!");
    else
        System.out.println("Age must be greater than zero!");
}
