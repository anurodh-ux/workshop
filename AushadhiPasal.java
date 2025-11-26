import java.util.Scanner;

/**
 * Write a description of class AushadhiPasal here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class AushadhiPasal
{
    public static void main(String args[]){
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the name of medicine");
        String Med=scan.nextLine();
        System.out.println("Enter the Price per tablet in NRS");
        Double price=scan.nextDouble();
        System.out.println("Enter the number of boxes");
        int Stock=scan.nextInt();
        scan.nextLine();
        System.out.println("Is prescribtion Required Y/N");
        
        String Pre =scan.nextLine();
       
        
        System.out.println("--------------------------------");
        System.out.println("--------------------------------");
        System.out.println("--------------------------------");
        System.out.println("--------------------------------");
        System.out.println("Medicine name ="+Med);
         System.out.println("--------------------------------");
        System.out.println("Price per tablet= Nrs "+price);
         System.out.println("--------------------------------");
       String message=(Stock >=5)
        ?"There is stock"
        :"Less stock need to be ordered soon";
        System.out.print(message);
        System.out.println("");
        System.out.println("--------------------------------");
        String pres=(Pre.equals("Y"))
        ?"Need doctor prescription"
        :"No prescription required";
        
        System.out.print(pres);
        
        
        
        
        
        
        
    }
}