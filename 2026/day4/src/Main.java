import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static int calculate(List<String> list) {
        return list.stream().mapToInt(Main::minPeriod).sum();
    }

    static int minPeriod(String s) {
        int n = s.length();
        char[] pat = new char[n];
        for (int p = 1; p <= n; p++) {
            Arrays.fill(pat, 0, p, '\0');
            boolean ok = true;
            for (int k = 0; k < n; k++) {
                char c = s.charAt(k);
                if (c == '?') continue;
                int r = k % p;
                if (pat[r] == 0) pat[r] = c;
                else if (pat[r] != c) {
                    ok = false;
                    break;
                }
            }
            if (ok) return p;
        }
        return n;
    }

    //roygbv roygbvroygbvroygbvroygbvroygbvroygbvroygbv

    public static void main(String[] args) throws FileNotFoundException {
        Scanner scanner = new Scanner(new File("input.txt"));
        List<String> list = new ArrayList<>();
        while (scanner.hasNext()) {
            list.add(scanner.next());
        }
        System.out.println(calculate(list));
    }
}