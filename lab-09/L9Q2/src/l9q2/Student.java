package l9q2;

import java.util.Scanner;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class Student extends PersonProfile{
    
    private String fileName;
    private String[] courseName;
    private String[] courseCode;
    private int[] semester;
    private String[] session;
    private int[] marks;
    private int count;
    
    public Student(String name, String gender, String date, String fileName){
        super(name, gender, date);
        this.fileName = fileName;
        readFile();
    }
    
    private void readFile(){
        try{
            Scanner inputStream = new Scanner(new FileInputStream(fileName));
            int lines = 0;
            while(inputStream.hasNextLine()){
                inputStream.nextLine();
                lines++;
            }
            inputStream.close();
            
            count = lines/5;
            courseName = new String[count];
            courseCode = new String[count];
            semester = new int[count];
            session = new String[count];
            marks = new int[count];
            
            inputStream = new Scanner(new FileInputStream(fileName));
            for(int i = 0; i < count; i++){
                courseCode[i] = inputStream.nextLine().trim();
                courseName[i] = inputStream.nextLine().trim();
                session[i] = inputStream.nextLine().trim();
                semester[i] = Integer.parseInt(inputStream.nextLine().trim());
                marks[i] = Integer.parseInt(inputStream.nextLine().trim());
            }
            inputStream.close();
            
        } catch(FileNotFoundException e){
            System.out.println("File was not found");
            count = 0;
        }
    }
    
    public static String grade(int mark){        
        if(mark >= 85){
            return "A";
        } else if(mark >= 75){
            return "A-";
        } else if(mark >= 70){
            return "B+";
        } else if(mark >= 65){
            return "B";
        } else if(mark >= 60){
            return "B-";
        } else if(mark >= 55){
            return "C+";
        } else if(mark >= 50){
            return "C";
        } else if(mark >= 45){
            return "D";
        } else if(mark >= 35){
            return "E";
        } else {
            return "F";
        }
    }
    
    @Override
    public void display() {
        super.display();      
        System.out.printf("%-9s %-35s %-7s %-4s %-5s %s%n",
                "Code", "Course", "Session", "Sem", "Mark", "Grade");
        for (int i = 0; i < count; i++) {
            System.out.printf("%-9s %-35s %-7s %-4d %-5d %s%n",
                    courseCode[i], courseName[i], session[i], semester[i], marks[i], grade(marks[i]));
        }
    }
}
    
    

