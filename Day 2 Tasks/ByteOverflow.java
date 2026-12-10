import java.util.Scanner;

public class ByteOverflow {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        byte res = (byte) ((byte) a + (byte) b);
        System.out.println(res);
    }
}
