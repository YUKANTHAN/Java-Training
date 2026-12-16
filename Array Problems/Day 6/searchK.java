import java.util.Scanner;

public class searchK {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter size: ");
        int n = sc.nextInt();
        int arr[]=new int[n];
        int count=0;
        int k=0;
        for(int i=0; i<n;i++){
            arr[i] = sc.nextInt();
            if(i==2)
                 k = arr[i];
        }
        for(int i=0;i<arr.length;i++){
            if(k==arr[i])
                count++;
        }
        System.out.println(k+","+count);
    }
}
