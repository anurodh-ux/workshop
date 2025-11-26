import java.util.Scanner;

/**
 * Write a description of class Grade here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Grade
{
   public static void main(String args[]){
Scanner Scan= new Scanner(System.in);

System.out.println("Enter your grade;\n");
int grade=Scan.nextInt();
if(grade>=40){
    if(grade>=40 && grade <60){
        System.out.println("your result is 2nd division");
    }
    if(grade>=60 && grade <80){
        System.out.println("your result is 1st division");
    }
    if(grade>=80){
        System.out.println("your result is distinction");
    }
}
else 
{
    System.out.println("you have failed");
    
}
        
}
}