import java.util.*;

/**
 * Write a description of class GPAtoGrade here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class GPAtoGrade
{
     public static void main(String[] args)
    { Scanner s = new Scanner(System.in);
        System.out.println("Enter the your GPA");
        float gpa = s.nextFloat();
        System.out.println("Your GPA is : "+gpa);
        if(gpa>3.6 && gpa<=4)
        {
            System.out.println("You have attained A+ Grade");
        }
        else if(gpa>3.2 && gpa<=3.6)
        {
            System.out.println("You have attained A Grade");
        }
        else if(gpa>2.8 && gpa<=3.2)
        {
            System.out.println("You have attained B+ Grade");
        }
        else if(gpa>2.4 && gpa<=2.8)
        {
            System.out.println("You have attained C+ Grade");
        }
        else if(gpa>2.0 && gpa<=2.4)
        {
            System.out.println("You have attained D+ Grade");
        }
        else if(gpa>1.6 && gpa<=2.0)
        {
            System.out.println("You have attained D Grade");
        }
        else if(gpa>0 && gpa<=1.6)
        {
            System.out.println("You have failed ");
        }
        else 
        {
            System.out.println("Invalid GPA");
        }
    }
}