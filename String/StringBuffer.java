import java.util.*;
public class StringBuffer {
    public static void main(String[] args) {
        java.lang.StringBuffer sb = new java.lang.StringBuffer("Kumaresh");
        // System.out.println(sb.length());
        // System.out.println(sb.capacity());
        sb.ensureCapacity(5);
        sb.append( " Jana :)");
        System.out.println(sb);

        String name = sb.toString();
    }
}
