import java.util.Scanner;

public class SubSequence {
    static boolean SubSequence(String a, String b){
        int i=0;
        int j=0;
        while(i<a.length() && j<b.length()){
            if(a.charAt(i) == b.charAt(j)){
                i++;
            }
            j++;
        }
        if(i==a.length())
            return true;
        else 
            return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a= sc.nextLine();
        String b = sc.nextLine();
        boolean flag = SubSequence(a,b);
        if(flag == true)
            System.out.println("Subsequence");
        else
            System.out.println("Not Subsequence");
    }
}
