import java.util.Scanner;

/**
 * Write a description of class RickshawFare here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class RickshawFare
{
   public static void main(String args[])
   {
       int base=100;
       int night=50;
    
       Scanner Scan= new Scanner(System.in);
       System.out.println("Enter your distance;\n");
Double dis=Scan.nextDouble();
System.out.println("Enter the time taken;\n");
Double time=Scan.nextDouble();
Scan.nextLine();

Double avgkm=dis*15;

Double avgtm=time*5;
Double avgp=(avgkm+avgtm)/2;
Double p=base+avgp;

Double pp=base+avgp;
Double ppp=pp-0.25*pp;
Double price=ppp+night;
Double price2=pp+night;
System.out.println("Enter if it is night (true or false);\n");
String nights=Scan.nextLine();

System.out.println("Enter if you are local(Y/N)\n");
String local=Scan.nextLine();

if (local.equals("Y")){ 
    Double final1=ppp;
    String pres= (nights.equals("true"))
?"your price is \t: Rs"+final1
        :"your price is \t: Rs"+ppp;
        System.out.println(pres);
    
}
else
{
   
    String pres= (nights.equals("true"))
?"your price is \t: Rs"+price2
        :"your price is \t: Rs"+pp; 
        System.out.println(pres);
}

  
}
    


   }
