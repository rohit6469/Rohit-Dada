import java.util.*;
public class medicine
{
    
   public static void main (String[] arg)
   {
       Scanner sc= new Scanner(System.in);
       System.out.println("The medicine name is :");
       
       
       
       String medicinename=sc.nextLine();
       System.out.println(medicinename);
       
       System.out.println("What is the price of medicine per pic?");
       double price=sc.nextDouble();
       System.out.println("The price of medicine is"+" " +price+ "per pic");
       
       System.out.println("The number of  medicine available at store :");
       int stock =sc.nextInt();
       System.out.println(stock);
       
       
       if(stock>10)
       
       System.out.println("The stock level exceeds.");
       
       else
       {
       
       System.out.println("The medicine is available at store:"+ medicinename);
   
        sc.nextLine();
    String prescription =sc.nextLine();
        System.out.println(prescription);
    }
   
   }
}
    
    
