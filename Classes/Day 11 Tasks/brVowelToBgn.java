<<<<<<< ours
import java.util.*;
public class brVowelToBgn{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String st = sc.nextLine();
        StringBuilder str = new StringBuilder(st);
        StringBuilder vowels = new StringBuilder();
        StringBuilder consonants = new StringBuilder();
        char ch = 'a';
        for(int i=0;i<str.length();i++){
            ch = str.charAt(i);
            if(ch == 'a'|| ch == 'e' || ch =='i' || ch =='o'|| ch == 'u'){
                vowels.append(ch);
            }
            else 
                consonants.append(ch);            
        }
        
        System.out.println(vowels.append(consonants));
        // System.out.print(consonants);
        }
    }
=======
import java.util.*;
public class brVowelToBgn{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String st = sc.nextLine();
        StringBuilder str = new StringBuilder(st);
        StringBuilder vowels = new StringBuilder();
        StringBuilder consonants = new StringBuilder();
        char ch = 'a';
        for(int i=0;i<str.length();i++){
            ch = str.charAt(i);
            if(ch == 'a'|| ch == 'e' || ch =='i' || ch =='o'|| ch == 'u'){
                vowels.append(ch);
            }
            else 
                consonants.append(ch);            
        }
        
        System.out.println(vowels.append(consonants));
        // System.out.print(consonants);
        }
    }
>>>>>>> theirs
