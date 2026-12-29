import java.util.HashMap;
import java.util.Scanner;

public class Twosum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n ;i++)
            arr[i]= sc.nextInt();
        int target = sc.nextInt();
        HashMap<Integer,Integer> Map = new HashMap<>();
        int index = 0;
        for(int i=0;i<n;i++){
            Map.put(arr[i] , index++);
        }
        for(int i=0;i<n;i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        for(int i=0;i<n;i++){
            int comp = target - arr[i];
            if(Map.containsKey(comp)){
                System.out.println("("+Map.get(comp) +","+ i+")");
            }
        }
    }
}
