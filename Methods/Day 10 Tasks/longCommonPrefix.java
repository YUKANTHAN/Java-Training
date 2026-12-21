import java.util.*;

public class longCommonPrefix {
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    StringBuilder res =new StringBuilder();
    String[] StrArr = new String[n];
    for(int i=0;i<n;i++){
        StrArr[i] = sc.nextLine();
    }

        for(int j=0;j<StrArr[0].length();j++){
            for(int k=0;k<StrArr[1].length();k++){
                if(StrArr[0].charAt(j)== StrArr[1].charAt(k)){

                    res.append(StrArr[0].charAt(j));
                }
            }
        }
    
        for(int i =0;i<StrArr.length;i++)
            System.out.println(StrArr[i]+" ");
        System.out.println(res);
    

}
}