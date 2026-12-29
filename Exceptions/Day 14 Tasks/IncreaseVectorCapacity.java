import java.util.Scanner;
import java.util.Vector;

public class IncreaseVectorCapacity {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Vector<Integer> List = new Vector<>(3);
        List.add(10);
        System.out.println("After Inserting " + 10);
        System.out.println("Size " + List.size());
        System.out.println("Capacity " + List.capacity());
        List.add(20);
        System.out.println("After Inserting " + 20);
        System.out.println("Size " + List.size());
        System.out.println("Capacity " + List.capacity());
        List.add(30);
        System.out.println("After Inserting " + 30);
        System.out.println("Size " + List.size());
        System.out.println("Capacity " + List.capacity());
        List.add(40);
        System.out.println("After Inserting " + 40);
        System.out.println("Size " + List.size());
        System.out.println("Capacity " + List.capacity());
        List.add(50);
        System.out.println("After Inserting " + 50);
        System.out.println("Size " + List.size());
        System.out.println("Capacity " + List.capacity());
        List.add(60);
        System.out.println("After Inserting " + 60);
        System.out.println("Size " + List.size());
        System.out.println("Capacity " + List.capacity());
        List.add(70);
        System.out.println("After Inserting " + 70);
        System.out.println("Size " + List.size());
        System.out.println("Capacity " + List.capacity());
        List.add(80);
        System.out.println("After Inserting " + 80);
        System.out.println("Size " + List.size());
        System.out.println("Capacity " + List.capacity());
        List.add(90);
        System.out.println("After Inserting " + 90);
        System.out.println("Size " + List.size());
        System.out.println("Capacity " + List.capacity());
        List.add(100);
        System.out.println("After Inserting " + 100);
        System.out.println("Size " + List.size());
        System.out.println("Capacity " + List.capacity());

    }
}
