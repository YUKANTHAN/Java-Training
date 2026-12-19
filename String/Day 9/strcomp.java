import java.util.Scanner;

public class strcomp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        StringBuilder res = new StringBuilder();
        int count = 1;
      
        for(int i = 0 ;i<str.length();i++){
            

            if(i<str.length()-1  &&str.charAt(i)==str.charAt(i+1) ) {
                count++;
            }
            else{

                res.append(str.charAt(i));
                res.append(count);
                count = 1;
            }
        }
        System.out.println(res);  
    }
}
// int index = 0;
        // int start = 0 ;
        // int end = 1;
        // while(index!=sb.length()){
        //     if(sb(index)==sb(end))
        //         end++;
        //     else
        //         sb.replace(start+1, end,"end - start");

        // }
        //Syste