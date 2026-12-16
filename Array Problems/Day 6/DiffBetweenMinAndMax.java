import java.util.Scanner;

public class DiffBetweenMinAndMax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        System.out.println(min);
   
        int arr[] = new int[n];
        for(int i=0;i<n;i++)
            arr[i] = sc.nextInt();
        for(int i = 0;i<arr.length;i++)
            System.out.print(arr[i]+" ");
        // min=arr[i];
        // max=arr[i];
        System.out.println();
        for(int i = 0;i<arr.length;i++){
            if(min>arr[i])
                min=arr[i];
            if(max<arr[i])
                max=arr[i];
        }
        System.out.println("Smallest number: "+min);
        System.out.println("Largest number: "+max);
        System.out.println("Difference: "+Math.abs(max-min));
    }
}