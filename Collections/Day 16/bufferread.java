import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOError;
import java.io.IOException;

public class ReadFile {
    public static void main(String[] args) {
        try{
            
            FileWriter fw = new FileWriter("Hello.txt");
            BufferedWriter bw = new BufferedWriter(fw);
            System.out.println("File Found");
            bw.write("Helllllllllllllllllllllo");
            bw.newLine();
            bw.append("\nHeeeeeeeeellllllllllllllllllllllllllooooooooooooooooooooooooooooooo");
            bw.close();
            BufferedReader fr = new BufferedReader(new FileReader("Hello.txt"));
            String a="";
            while(a!=null){
                a = fr.readLine();
                System.out.print(a);
            }
        }
        catch(IOException e){
            System.out.println("File Not Found");
        }
    }
}
 
