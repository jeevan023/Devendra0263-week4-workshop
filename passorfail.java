import java.util.*;

/**
 * Write a description of class student here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
/*1)Write a program to determine if a student has passed 
or failed an examination.*/

public class passorfail
{
    public static void main (String[] args)
    {
        Scanner s=new Scanner(System.in);
        int marks=s.nextInt();
        System.out.println("Your marks is :" +marks);
        
        if (marks>=40)
        {
            System.out.println("You have passed");
        }
        else
        {
           System.out.println("You have failed");
        }
        
    }
}