import java.util.*;

public class IterationHashSet {
    public static void main(String[] args) {
        HashSet<String> cities = new HashSet<>();

        cities.add("Kolkata");
        cities.add("Mumbay");
        cities.add("Delhi");

        Iterator it = cities.iterator();
        while(it.hasNext()) {
            System.out.println(it.next());
        }
    }
}