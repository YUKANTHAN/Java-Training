import java.util.Scanner;

public class SubSequenceMyApproach {


    static boolean SubSequence(String a , String b){
        boolean flag = false;
        for(int i=0;i<b.length();i++){
            for(int j=0;j<a.length();j++){
                if(b.charAt(i) != a.charAt(j)){
                    flag = false;
                    break;
                }
                else
                    flag = true;
            }
        }
        return flag;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String  a= sc.nextLine();
        String b = sc.nextLine();
        boolean flag = SubSequence(a,b);
        
        if(flag == true)
            System.out.println("SubSequence");
        else
            System.out.println("Not SubSequence");
    }
}
