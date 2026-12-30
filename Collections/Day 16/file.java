import java.io.FileWriter;
import java.io.IOError;
import java.io.IOException;

public class file {
    public static void main(String[] args) {
        try{
            
            FileWriter fw = new FileWriter("Hello.txt");
            System.out.println("File Found");
            fw.write("Helllllllllllllllllllllo");
            
            fw.append("\nHeeeeeeeeellllllllllllllllllllllllllooooooooooooooooooooooooooooooo");
            fw.close();
        }
        catch(IOException e){
            System.out.println("File Not Found");
        }
    }
}
