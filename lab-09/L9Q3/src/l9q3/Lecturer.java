package l9q3;

import java.util.Scanner;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class Lecturer extends PersonProfile{
    
    private String fileName;
    private String[] courseName;
    private String[] courseCode;
    private int[] semester;
    private String[] session;
    private int[] creditHour;
    private int[] studentNum;
    private int count;
    
    public Lecturer(String name, String gender, String date, String fileName){
        super(name, gender, date);
        this.fileName = fileName;
        readFile();
    }
    
    private void readFile(){
        try{
            Scanner inputStream = new Scanner(new FileInputStream(fileName));
            int lines  = 0;
            while(inputStream.hasNextLine()){
                inputStream.nextLine();
                lines++;
            }
            inputStream.close();
            
            count = lines / 6;
            courseName = new String[count];
            courseCode = new String[count];
            semester = new int[count];
            session = new String[count];
            creditHour = new int[count];
            studentNum = new int[count];
            
            inputStream = new Scanner(new FileInputStream(fileName));
            for(int i = 0; i < count; i++){
                courseCode[i] = inputStream.nextLine().trim();
                courseName[i] = inputStream.nextLine().trim();
                session[i] = inputStream.nextLine().trim();
                semester[i] = Integer.parseInt(inputStream.nextLine().trim());
                creditHour[i] = Integer.parseInt(inputStream.nextLine().trim());
                studentNum[i] = Integer.parseInt(inputStream.nextLine().trim());
            }
            inputStream.close();            
        } catch (FileNotFoundException e){
            System.out.println("File was not found");
            count = 0;
        }
    }
    
    public static double compute(int creditHour, int studentNum){
        if(studentNum  >= 150){
            return creditHour * 3;
        } else if(studentNum >= 100){
            return creditHour * 2;
        } else if(studentNum >= 50){
            return creditHour * 1.5;
        } else {
            return creditHour * 1;
        }
    }
    
    @Override
    public void display() {
        super.display();       
        System.out.printf("%-9s %-35s %-7s %-4s %-7s %-8s %s%n",
                "Code", "Course", "Session", "Sem", "Credit", "Student", "Updated");
        for (int i = 0; i < count; i++) {
            System.out.printf("%-9s %-35s %-7s %-4d %-7d %-8d %.1f%n",
                    courseCode[i], courseName[i], session[i], semester[i],  creditHour[i], studentNum[i],compute(creditHour[i],studentNum[i]));
        }
    }
}
