import java.util.*;

public class Main {
    static int solve(String s) {
        var t = new Stack<Integer>();
        t.push(-1);
        int m = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') t.push(i);
            else {
                t.pop();
                if (t.empty()) t.push(i);
                else m = Math.max(m, i - t.peek());
            }
        }
        return m;
    }

    public static void main(String[] args) {
        var in = new Scanner(System.in);
        System.out.println(solve(in.hasNextLine() ? in.nextLine().replaceAll("[^()]", "") : ""));
    }
}
