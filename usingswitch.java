import java.util.*;

/**
 * Write a description of class usingswitch here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class usingswitch
{
     public static void main(String[] args)
    {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the category of item A to D");
        char item = s.next().charAt(0); 
        System.out.println("Enter the marked price of the item:");
        float mp = s.nextFloat();
        

        switch (item)
        {
            case 'A':
                System.out.println("You have 60% discount");
                System.out.println("Your price without discount is :"+mp);
                System.out.println("Your price with discount is :"+(mp-0.6*mp));
                break;
                
            case 'B':
                 System.out.println("You have 40% discount");
                System.out.println("Your price without discount is :"+mp);
                System.out.println("Your price with discount is :"+(mp-0.4*mp));
                break;
                
            case 'C':
                System.out.println("You have 20% discount");
                System.out.println("Your price without discount is :"+mp);
                System.out.println("Your price with discount is :"+(mp-0.2*mp));
                break;
                
            case 'D':
                System.out.println("You have 10% discount");
                System.out.println("Your price without discount is :"+mp);
                System.out.println("Your price with discount is :"+(mp-0.1*mp));
                
            default:
                System.out.println("You don't have any discount");
            System.out.println("Your price is :"+mp);
        }
    }
}