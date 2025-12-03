import java.util.*;

/**
 * Write a description of class discount here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class discount
{
     public static void main (String[] args)
    {
        Scanner s=new Scanner(System.in);
        System.out.println("Enter the category of item A to Z");
        char item=s.next().charAt(0);
        System.out.println("enter the marked price of the item ");
        float mp=s.nextFloat();
        if (item=='A')
        {
            System.out.println("You have 60% discount");
            System.out.println("Your price without discount is :"+mp);
            System.out.println("Your price with discount is :"+(mp-0.6*mp));
        }
        else if (item=='B')
        {
            System.out.println("You have 40% discount");
            System.out.println("Your price without discount is :"+mp);
            System.out.println("Your price with discount is :"+(mp-0.4*mp));
        }
        else if (item=='C')
        {
            System.out.println("You have 20% discount");
            System.out.println("Your price without discount is :"+mp);
            System.out.println("Your price with discount is :"+(mp-0.2*mp));
        }
        else if (item=='D')
        {
            System.out.println("You have 10% discount");
            System.out.println("Your price without discount is :"+mp);
            System.out.println("Your price with discount is :"+(mp-0.1*mp));
        }
        else
        {
            System.out.println("You don't have any discount");
            System.out.println("Your price is :"+mp);
        }
        
    }
}