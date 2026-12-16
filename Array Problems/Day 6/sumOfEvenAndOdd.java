import java.util.Scanner;

public class sumOfEvenAndOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Array Size: ");
        int n = sc.nextInt();
        int arr[]= new int[n];
        int oddsum=0;
        int evensum=0;
        for (int i = 0;i<n;i++){
            arr[i]= sc.nextInt();
        }
        for(int i=0;i<n;i++){
            if(i%2==0){
                evensum+=arr[i];
            }
            else{
                oddsum+=arr[i];
            }
        }
        System.out.println("Even Index Sum: "+evensum);
        System.out.println("Odd Index Sum: "+oddsum);
    }
}
