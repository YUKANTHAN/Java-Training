import java.util.Scanner;

public class stugrade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n>=90 && n<=100){
            System.out.println("A+");
        }
        if(n>=80 && n<90){
            System.out.println("A");
        }
        if(n>=60 && n<80){
            System.out.println("B");
        }
        if(n>=40 && n<60){
            System.out.println("C");
        }
        if(n<40){
            System.out.println("D");
        }
    }
}
