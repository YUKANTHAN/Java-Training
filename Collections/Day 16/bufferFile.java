import java.io.BufferedInputStream;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOError;
import java.io.IOException;

public class bufferFile {
    public static void main(String[] args) {
        try{
            
            FileWriter fw = new FileWriter("Hello.txt");
            BufferedWriter bw = new BufferedWriter(fw);
            System.out.println("File Found");
            bw.write("Helllllllllllllllllllllo");
            bw.newLine();
            bw.append("\nHeeeeeeeeellllllllllllllllllllllllllooooooooooooooooooooooooooooooo");
            bw.close();
        }
        catch(IOException e){
            System.out.println("File Not Found");
        }
    }
}
