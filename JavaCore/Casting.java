class A {
    public void show1 () {
        System.out.println("In A Show");
    } 
}
class B extends A {
    public void show2 () {
        System.out.println("In B Show");
    }
}
public class Casting {
    public static void main(String[] args) {
        // double d = 4.5;
        // int i = (int)d;      -> type Casting

        // System.out.println(d + " " + i);

        A obj = (A) new B(); // Upcasting
        obj.show1();

        B obj1 = (B) obj;
        obj1.show2();       // Downcasting
    }
    
}