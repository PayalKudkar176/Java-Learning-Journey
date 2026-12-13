
package DAY5;
import java.io.FileReader;

public class FileNotFound {
    public static void main(String args[]){
        try{
            try (FileReader fr = new FileReader("wex.txt")) {
                int ch;
                while ((ch = fr.read()) != -1) {
                    System.out.print((char) ch);
                }
            }
            System.out.println("\nFile opened successfully.");
        }catch(Exception e){
            System.out.println("File not found.");
        }
    } 
}
