@FunctionalInterface
interface A {
    void show(int i);
}

public class LambdaExp {
    public static void main(String[] args) {
        // A obj = new A() {
        //     public void show(int i) {
        //         System.out.println("In show" + i);
        //     }
        // };

        A obj = (int i) -> {
            System.out.println("In Show");
        };

        // A obj = i -> System.out.println("In Show");

        obj.show(5);

        
    }
    
}