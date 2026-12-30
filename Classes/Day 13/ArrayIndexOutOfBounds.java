<<<<<<< ours
import java.util.Scanner;

public class ArrayIndexOutOfBounds {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = {1,2,3,4};
        try{
            System.out.println(arr[5]);
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Array Index Out Of Bounds "+e.getMessage());
        }
    }
}
=======
import java.util.Scanner;

public class ArrayIndexOutOfBounds {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = {1,2,3,4};
        try{
            System.out.println(arr[5]);
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Array Index Out Of Bounds "+e.getMessage());
        }
    }
}
>>>>>>> theirs
