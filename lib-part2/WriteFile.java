
import java.io.FileWriter;
import java.io.IOException;

public class WriteFile{
    public static void main(String[] args){
        try {
        FileWriter fw = new FileWriter("/home/raghavendra/Documents/test.txt");
        fw.write("Hey I am testing File Write execution !!! ");
        fw.close();     
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}