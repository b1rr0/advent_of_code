import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("input.txt");
        Scanner s = new Scanner(file);
        List<String> list = new ArrayList<>();
        while (s.hasNext()) {
            list.add(s.nextLine());
        }
        char[][] arr = new char[list.size()][list.getFirst().length()];
        for (int i = 0; i < list.size(); i++) {
            for (int j = 0; j < list.get(i).length(); j++) {
                arr[i][j] = list.get(i).charAt(j);
            }
        }
        System.out.println(calculate(arr));
    }

    private static int calculate(char[][] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] == '#') {
                    for (int i1 = i + 1; i1 < arr.length; i1++) {
                        if (arr[i1][j] == '#') {
                            int diff = i1 - i;
                            int j1 = j + diff;
                            if (j1 >= arr[i].length) break;
                            if (arr[i][j1] == '#' && arr[i1][j1] == '#') {
                                count++;
                            }
                        }
                    }
                }
            }
        }
        return count;
    }
}
