import java.util.*;

class checkDig extends Exception{
    checkDig(String message){
        super(message);
    }
}
public class invalidDig {

    void checkDigits(String str){
        boolean flag = true;
        try{
        for(int i=0;i<str.length();i++){
            if(str.charAt(i) >='0' && str.charAt(i) <='9'){
                flag = true;
            }
            else
                throw new checkDig("Not Digits");
        }}
        catch(checkDig e){
            System.out.println(e.getMessage());
        }
        if(flag==true){
            System.out.println("All chars are digits");
        }
    }
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String str1 = sc.nextLine();
        
        invalidDig obj = new invalidDig();
        obj.checkDigits(str1);    
        }
    }
