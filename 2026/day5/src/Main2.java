import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Scanner;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main2 {


    public static long calculate(List<String> list) {
        Set<Integer> visited = new HashSet<>();
        Queue<Integer> queue = new PriorityQueue<>();
        queue.offer(0);
        visited.add(0);

        while (!queue.isEmpty()) {
            var c = queue.poll();

            for (String s : list) {
                int curr = apply(c, s);
                if (curr >= 10_000) continue;
                if (visited.contains(curr)) continue;
                visited.add(curr);
                queue.offer(curr);
            }
        }
        return visited.stream().mapToLong(Integer::longValue).sum();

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


        System.out.println(calculate(list));
    }
}
//35332647
//12044888