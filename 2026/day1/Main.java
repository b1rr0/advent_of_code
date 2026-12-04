import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Scanner;


public class Main {
    public record Pair(int num, int count) {
    }

    public static int calculate(List<Integer> list) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : list) {
            map.merge(num, 1, Integer::sum);
        }
        Queue<Pair> queue = new PriorityQueue<>((a, b) -> b.count - a.count);
        //Queue<Pair> queue = new PriorityQueue<>((a, b) -> -b.count + a.count);

        for (Integer i : map.keySet()) {
            queue.offer(new Pair(i, map.get(i)));
            if (queue.size() > 3) {
                queue.poll();
            }
        }
        return queue.poll().num * queue.poll().num * queue.poll().num;

    }


    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("input.txt");
        Scanner s = new Scanner(file);
        List<Integer> list = new ArrayList<>();
        while (s.hasNext()) {
            list.add(s.nextInt());
        }
        var result = calculate(list);
        System.out.println(result);
    }

}

