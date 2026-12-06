import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {

    static Set<Integer> set = new HashSet<>();

    public static void calculate(List<String> list, int depth, int n) {
        if (depth == 0) return;

        for (String s : list) {
            int curr = apply(n, s);
            if (set.contains(curr)) continue;
            set.add(curr);
            calculate(list, depth - 1, curr);
        }
    }


    public static int apply(int n, String action) {
        if (action.equals("oct")) {
            return Integer.parseInt(Integer.toOctalString(n));
        }
        if (action.equals("bksp")) {
            return n / 10;
        }
        if (action.contains("->")) {
            String[] parts = action.split("->");
            int from = Integer.parseInt(parts[0]);
            int to = Integer.parseInt(parts[1]);
            String s = Integer.toString(n);
            s = s.replaceAll(Integer.toString(from), Integer.toString(to));
            return Integer.parseInt(s);
        }
        if (action.contains("*")) {
            String[] parts = action.split("\\*");
            int factor = Integer.parseInt(parts[1]);
            return n * factor;
        }
        if (action.contains("/")) {
            String[] parts = action.split("/");
            int factor = Integer.parseInt(parts[1]);
            return n / factor;
        }
        return n * 10 + Integer.parseInt(action);

    }


    public static void main(String[] args) throws FileNotFoundException {
        Scanner scanner = new Scanner(new File("input.txt"));
        List<String> list = new ArrayList<>();
        String input = scanner.nextLine();
        Pattern pattern = Pattern.compile("\\[([^\\]]+)]");
        Matcher matcher = pattern.matcher(input);

        while (matcher.find()) {
            list.add(matcher.group(1));
        }

        calculate(list, 3, 0);
        System.out.println(set.stream().mapToLong(Integer::longValue).sum());
    }
}
//35332647
//12044888