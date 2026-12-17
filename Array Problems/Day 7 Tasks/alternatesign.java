import java.util.Scanner;

public class alternatesign {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();
        for (int i = 0; i < n; i++) { 
            if (i % 2 == 0)
                for(int j=0;j<n;j++){
                    if(arr[j]>0){
                    System.out.print(arr[j]+" ");
                    break;
                    }
            
                }
            else
                for(int j=0;j<n;j++){
                    if(arr[j]<0){
                        System.out.print(arr[j]+" ");
                        break;
                    }
                }
            }
        }
    }

