import java.util.*;

public class anagram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str1= sc.nextLine();
        String str2 = sc.nextLine();
        char str1arr[] = str1.toCharArray();
        char str2arr[] = str2.toCharArray();
        Arrays.sort(str1arr);
        Arrays.sort(str2arr);
        boolean flag = true;        
        System.out.println(str1arr);
        System.out.println(str2arr);
        if(str1arr.length != str2arr.length)
            flag = false;
        for(int i =0;i<str1arr.length-1;i++){
            if(flag==false)
                    break;
        
            
                
            if(str1arr[i]!=str2arr[i]){
                    flag= false;
                    break;
                }
            
        }
        if(flag == true)
            System.out.println("Anagrams");
        else
            System.out.println("Not Anagrams");
    }
}
