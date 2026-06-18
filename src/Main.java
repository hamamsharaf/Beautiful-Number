import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            String s = scanner.next();
            int sum = 0;
            List<Integer> a = new ArrayList<>();

            for (int i = 0; i < s.length(); i++) {
                int x = s.charAt(i) - '0';
                sum += x;
                a.add(x - (i == 0 ? 1 : 0));
            }

            Collections.sort(a);
            int ans = 0;

            while (sum > 9) {
                sum -= a.get(a.size() - 1);
                a.remove(a.size() - 1);
                ans++;
            }

            System.out.println(ans);
        }

        scanner.close();
    }
}