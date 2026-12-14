package l7q4;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileNotFoundException;
import java.io.IOException;

public class FileStatistic {
    
    public static void main(String[] args) {
        
        String fileName = args.length > 0 ? args[0]: "course.txt";
        int character = 0;
        int word = 0;
        int line = 0;
        
        try{
            BufferedReader inputStream = new BufferedReader(new FileReader(fileName));
            
            String lines;
            
            while((lines = inputStream.readLine()) != null){
                line++;
                character += lines.length();
                
                if(!lines.isEmpty()){
                    word += lines.split(" ").length;
                }
            }
            inputStream.close();
        } catch (FileNotFoundException e){
            System.out.println(fileName + " was not found.");
            return;
        } catch (IOException e){
            System.out.println("Error readinf from file.");
            return;
        }
        
        System.out.println("File: " + fileName);
        System.out.println("Characters: " + character);
        System.out.println("Words: " + word);
        System.out.println("Lines: " + line);
    }
    
}
