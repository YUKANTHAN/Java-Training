import java.util.LinkedList;
import java.util.Scanner;

public class RemoveConsecutiveDuplicateElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<Integer> List = new LinkedList<>();
        int index = 0;
        while (true) {
            List.add(sc.nextInt());
            if (List.get(index++) == 0) {
                List.remove(index - 1);
                break;
            }
        }
        System.out.println(List);
        boolean[] Visited = new boolean[List.size()];
        for (int i = 0; i < List.size() - 1; i++) {
            // if (Visited[i] == true)
            // continue;
            if (List.get(i) == List.get(i + 1)) {
                Visited[i + 1] = true;
            }
        }
        for (int i = 0; i < List.size(); i++) {
            if (Visited[i] == false) {
                System.out.print(List.get(i) + " ");
            }
        }
    }
}