import java.util.Scanner;
import java.util.Vector;

public class SizeAndCapacity {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Vector<Integer> List = new Vector<>(5);
        System.out.println(List.size());
        System.out.println(List.capacity());
        List.add(10);
        List.add(20);
        List.add(30);
        List.add(40);
        List.add(50);
        List.add(60);
        List.add(70);
        System.out.println(List.size());
        System.out.println(List.capacity());
    }
}
