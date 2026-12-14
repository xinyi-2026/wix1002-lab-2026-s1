package l7q2;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.util.Scanner;

public class WebPageToFile {
    public static void main(String[] args) {
       
        try{
            URL u = URI.create("https://fsktm.um.edu.my").toURL();
            URLConnection cnn = u.openConnection();
            cnn.setConnectTimeout(10000);
            cnn.setReadTimeout(10000);
            
            InputStream stream = cnn.getInputStream();
            Scanner sc = new Scanner(stream);
            PrintWriter writer = new PrintWriter(new FileOutputStream("index.htm"));
            
            int lines = 0;
            while(sc.hasNextLine()){
                writer.println(sc.nextLine());
                lines++;
            }
            
            sc.close();
            writer.close();
            System.out.println(lines + " lines written to index.htm");
        } catch (IOException e){
            System.out.println("IO Error: " + e.getMessage());
        }
    }
    
}
