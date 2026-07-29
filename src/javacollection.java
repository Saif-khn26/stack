import java.util.*;

public class javacollection {

    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
        s.push(3);
        s.push(7);
        s.push(5);
        s.push(9);
        while (!s.isEmpty()) {
            System.out.println(s.peek());
            s.pop();

        }
    }
}
