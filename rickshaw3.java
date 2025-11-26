1import java.util.Scanner;

/**
 * Write a description of class rickshaw3 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class rickshaw3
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
Double pp=(avgkm+avgtm)/2;
Double ppp=pp-0.25*pp;

System.out.println("Enter if it is night (true or false);\n");
String nights=Scan.nextLine();

System.out.println("Enter if you are local(Y/N)\n");
String local=Scan.nextLine();


if (local.equals("Y") && nights.equals("true")){ 
    
    Double price=ppp+night;
    if(price>base){
        System.out.println("Your price is Rs."+price);
    }
    else{
        System.out.println("Your price is Rs."+base);
    }
    }
   
    

else if(local.equals("Y") && nights.equals("false"))
{
   
    if(ppp>base){
        System.out.println("Your price is Rs."+ppp);
    }
    else{
        System.out.println("Your price is Rs."+base);
    }
    }
    
 else if(local.equals("N") && nights.equals("true"))
{
   Double price2=pp+night;
    if(price2>base){
        System.out.println("Your price is Rs."+price2);
    }
    else{
        System.out.println("Your price is Rs."+base);
    }
    }   

else
{
    if(pp>base){
        System.out.println("Your price is Rs."+pp);
    }
    else{
        System.out.println("Your price is Rs."+base);
    }
    }
    
}
  
}
