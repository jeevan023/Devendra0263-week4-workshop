
import java.util.*;

/**
 * Write a description of class nestedif here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class nestedif
{
     public static void main(String[] args)
    {
        Scanner s=new Scanner(System.in);
        int number=s.nextInt();
        System.out.println("Your number is : "+number);
         
        if(number%3 ==0)
        {
            if(number%5 ==0)
            {
                System.out.println("Your number is divisible by 3 and 5");
            }
            else
            {
                System.out.println("Your number is divisible by 3 but not by 5");
            }
        }
        else if(number%5 ==0)
            {
                System.out.println("Your number is divisible by 5");
            }
        else
            {
                System.out.println("Your number is not divisible by both 3 and 5 ");
            }
        }
        
    }
