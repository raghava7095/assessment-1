import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class ReadFile {

    public static void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream("/home/raghavendra/Documents/test.txt"), StandardCharsets.UTF_8));
            String line;    
            while ((line = br.readLine()) != null) {
               System.out.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
