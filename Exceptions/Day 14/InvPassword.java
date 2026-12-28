import java.util.Scanner;
import java.util.Locale.IsoCountryCode;

class InvalidPassword extends Exception{
    InvalidPassword(String message){
        super(message);
    }
}
public class InvPassword {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String pass = sc.nextLine();
        try{
        if(pass.equals("Password")){
            System.out.println("Valid Password");
        }
        else
            throw new InvalidPassword("Invalid Password");
    }
        catch(InvalidPassword e){
            System.out.println(e.getMessage());
        }
    
    }
}
