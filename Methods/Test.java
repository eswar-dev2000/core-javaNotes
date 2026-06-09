public class Test {
    int a = 10; // instance variable

    void changeValue() {
        a = 30; // changing the value of instance variable
    }

    void printValue() {
        System.out.println("Current value of a: " + a);
    }

    public static void main(String[] args) {
        Test t1 = new Test();   // create object
        t1.changeValue();       // call method to change value
        t1.printValue();        // print current value of 'a'
    }
}
