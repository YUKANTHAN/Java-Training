import java.io.BufferedInputStream;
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
            FileReader fr = new FileReader("Hello.txt");
            int a=0;
            while(a!=-1){
                a = fr.read();
                System.out.print((char)a);
            }
        }
        catch(IOException e){
            System.out.println("File Not Found");
        }
    }
}
 
