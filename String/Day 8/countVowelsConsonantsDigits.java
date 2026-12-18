import java.util.Scanner;

public class countVowelsConsonantsDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int count=0;
        char a[] = str.toCharArray();
       
        int vc = 0 ;
        int cc=0;
        int dc = 0;
        for(int i:a){
            if(i=='a'||i=='e'||i=='i'||i=='o'||i=='u')
                vc++;
            else if(i>='a' && i<='z' || i>='A' && i>='Z')
                cc++;
            else if(i>='0' && i<='9')
                dc++;
        }
        System.out.println(vc);
        System.out.println(cc);
        System.out.println(dc);
    }
}
