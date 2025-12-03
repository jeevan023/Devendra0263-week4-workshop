import java.util.*;

/**
 * Write a description of class scholarship here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class scholarship
{
    public static void main (String[] args)
    {
        Scanner s=new Scanner(System.in);
        System.out.println("Enter Your GPA");
        float gpa=s.nextFloat();
        
        System.out.println("Enter Your Attendence ");
        float attendence=s.nextFloat();
        
        System.out.println("Enter Your Attitude score(1-10)");
        int attitude=s.nextInt();
        
        if(gpa>=3.2)
        { 
            System.out.println("GPA>3.2");
            if(attendence>80)
            {
            System.out.println("You have attained A+ Grade");
            }
        }
    }    
}