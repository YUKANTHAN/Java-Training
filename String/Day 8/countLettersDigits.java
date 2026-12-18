import java.util.*;
public class countLettersDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int count=0;
        char a[] = str.toCharArray();
       
        int charcount = 0;
        int intcount=0;
        for(int i:a){
            if(i>='A'&&  i<='Z' ||  i>='a' &&  i<= 'z'){
                charcount++;
            }
            else if(i >='0' && i<='9')
                intcount++;
        }
        System.out.println(charcount);
        System.out.println(intcount);
    }
}
