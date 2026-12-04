import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Map;
import java.util.Scanner;

public class Main2 {

    private static final int PENALTY = 6;

    private static final Map<Character, Integer> SORT_ORDER =
            Map.of('r', 7, 'o', 2, 'y', 3, 'g', 4, 'b', 5, 'v', 6);

    private static final Map<Character, Integer> VALUES =
            Map.of('r', 1, 'o', 2, 'y', 3, 'g', 4, 'b', 5, 'v', 6);

    public static int calculate(String s) {
        Character[] arr = s.chars()
                .mapToObj(c -> (char) c)
                .toArray(Character[]::new);
        Arrays.sort(arr, (a, b) -> SORT_ORDER.get(b) - SORT_ORDER.get(a));

        int curr = 1;
        int res = 0;
        for (char c : arr) {
            int v = VALUES.get(c);
            if (v <= curr) {
                res += PENALTY;
            }
            res += v - curr;
            curr = v;
        }
        return res;
    }

    //roygbv roygbvroygbvroygbvroygbvroygbvroygbvroygbv

    public static void main(String[] args) throws FileNotFoundException {
        try (Scanner scanner = new Scanner(new File("input.txt"))) {
            System.out.println(calculate(scanner.next()));
        }
    }
}