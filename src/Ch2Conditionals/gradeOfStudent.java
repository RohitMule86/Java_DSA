package Ch2Conditionals;
import java.util.Scanner;
public class gradeOfStudent
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks of DS: ");
        int ds = sc.nextInt();
        System.out.print("Enter marks of DEMP: ");
        int demp = sc.nextInt();
        System.out.print("Enter marks of DMS: ");
        int dms = sc.nextInt();
        int total_sub_marks = ds+demp+dms;
        float percentage = (total_sub_marks/300)*100;
        System.out.println("Total marks: "+total_sub_marks);
        System.out.println("Percentage: "+percentage);

    }
}
