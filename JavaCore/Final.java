public class Final {
    final class Calculator { // Stop inheritance 
        public final void show() {
            System.out.println("In calculator show."); // Stop Over riding.
        }
        public void add (int a, int b) {
            System.out.println(a+b);
        }
    }
    // class AdvCalc extends Calc {

    // }
    public static void main(String[] args) {
        final int num = 10; // Final Variable 
        Calculator obj = new Calculator();
        obj.show();
        obj.add(4, 5);
    }
}
