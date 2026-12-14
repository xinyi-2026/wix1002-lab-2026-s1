package l7q1;

import java.io.ObjectOutputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Scanner;
import java.io.EOFException;
import java.io.FileNotFoundException;

public class BinaryDemo {
    public static void main(String[] args) {
        
        String[] codes = {"WXES1116", "WXES1115", "WXES1110", "WXES1112"};
        String[] names = {"Programming I", "Data Structure", "Operating System", "Computing Mathematics I"};
        
        try{
            ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream("coursename.dat"));
            
            for(int i = 0; i < codes.length; i++){
                outputStream.writeUTF(codes[i]);
                outputStream.writeUTF(names[i]);
            }
            
            outputStream.close();
        } catch (IOException e){
            System.out.println("Problem with file output.");
            return;
        }
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a course code: ");
        String courseCode = sc.nextLine().trim();
        
        String found = null;
        
        try{
            ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream("coursename.dat"));
            try{
                while(found == null){
                    String code = inputStream.readUTF();
                    String name = inputStream.readUTF();

                    if(code.equalsIgnoreCase(courseCode)){
                        found = name;
                    }
                }
            } catch (EOFException e){
                
            }
            inputStream.close();
        } catch (FileNotFoundException e){
            System.out.println("course.dat was not found");
            return;
        } catch (IOException e){
            System.out.println("Problem with file input");
        }
        
        if(found != null){
            System.out.println("Course name: " + found);
        } else {
            System.out.println("No course with code " + courseCode);
        }
    }
    
}
