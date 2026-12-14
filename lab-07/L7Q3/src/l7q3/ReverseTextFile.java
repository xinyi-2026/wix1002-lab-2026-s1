package l7q3;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.PrintWriter;
import java.io.FileOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ReverseTextFile{
    
    public static String reverse(String line){
        String result = "";
        
        for(int i = line.length()-1; i >= 0; i--){
            result += line.charAt(i);
        }
        
        return result;
    }
    
    public static void main(String[] args) {
        
        String fileName = args.length > 0 ? args[0]: "course.txt";
       
        try{
            BufferedReader inputStream = new BufferedReader(new FileReader(fileName));
            PrintWriter outputStream = new PrintWriter(new FileOutputStream("reverse.file"));
            
            String line;
            int count = 0;
            
            while((line = inputStream.readLine()) != null){
                outputStream.println(reverse(line));
                count++;
            }
            
            inputStream.close();
            outputStream.close();
            System.out.println(count + " lines of " + fileName + " reversed into reverse.txt");
        } catch (FileNotFoundException e){
            System.out.println(fileName + " was not found.");
        } catch (IOException e){
            System.out.println("Error reading from file.");
        }
        
    }
    
}
