import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class FreqUsingHashMap {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        HashMap<Integer , Integer> List = new HashMap<>();
        for(int i=0 ; i<n;i++){
            List.put(arr[i],List.getOrDefault(arr[i],0)+1);
        }
        System.out.println(List);
    }
}
