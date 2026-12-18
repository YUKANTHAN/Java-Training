import java.util.Scanner;

public class CharCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int count=0;
        char a[] = str.toCharArray();
        for(int i:a){
            count++;
        }
        System.out.println(count);

    }
}
