import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Main2 {
    record Pair(int x, int y) {
    }

    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("input.txt");
        Scanner s = new Scanner(file);
        List<String> list = new ArrayList<>();
        while (s.hasNext()) {
            list.add(s.nextLine());
        }
        Set<Pair> set = new HashSet<>();
        for (int i = 0; i < list.size(); i++) {
            for (int j = 0; j < list.get(i).length(); j++) {
                if (list.get(i).charAt(j) == '#') {
                    set.add(new Pair(i, j));
                }
            }
        }

        System.out.println(calculate(set));
    }

    private static int calculate(Set<Pair> set) {
        int count = 0;
        for (Pair pair : set) {
            for (Pair pair1 : set) {
                if (pair == pair1) continue;
                if (set.containsAll(List.of(getOtherPoints(pair, pair1)))) {
                    count++;
                }
            }
        }
        return count / 4;
    }

    public static Pair[] getOtherPoints(Pair a, Pair b) {
        int dx = b.x() - a.x();
        int dy = b.y() - a.y();

        return new Pair[]{new Pair(b.x() - dy, b.y() + dx), new Pair(a.x() - dy, a.y() + dx)};
    }
}
