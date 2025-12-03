import java.util.*;

/**
 * Write a description of class Odd_Even here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Odd_Even
{
    public static void main (String[] args)
    {
        Scanner s=new Scanner(System.in);
        int number=s.nextInt();
        System.out.println("Your number is : " +number);
        
        if(number%2==0)
        {
            System.out.println("Your number is Even");
        }
        
        else
        {
            System.out.println("your number is Odd");
        }
        
    }
}