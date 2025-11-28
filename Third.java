//Write a program to determine if the number is positive, negative or zero
import java.util.*;
public class Third
{
    public void main(String[]args){
    Scanner root=new Scanner(System.in);
    System.out.println("Enter a number");
    int number=root.nextInt();
    
    if(number>0){
        System.out.println("Number negative xa hai");
    }else if(number<0){
        System.out.println("Number positive xa ");
    }else{
        System.out.println("Number Zero xa ");
    }
    }
}