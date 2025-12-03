import java.util.*;

/**
 * Write a description of class positive_negative_zero here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class positive_negative_zero
{
    public static void main(String[] args)
    {
        Scanner s=new Scanner(System.in);
        int number=s.nextInt();
        System.out.println("Your number is : "+number);
        
        
        if(number>0)
        {
            System.out.println("Your number is positive");
        }
        
        else if(number==0)
        {
            System.out.println("Your number is Zero");
        }
        else
        {
            System.out.println("Your number is Negative");
        }
        
    }
}