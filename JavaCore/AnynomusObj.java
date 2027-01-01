public class AnynomusObj {
    static class A {
        public A () {
            System.out.println("Object Created");
        }
        public void show() {
            System.out.println("In a Show");
        }
    }
    public static void main(String[] args) {
        // A obj = new A(); // Normal Object
        // obj.show();

        new A().show(); // As there are no name of object so, this is known as Anynomus Object. Cant Use the same object again..

    }
}
