import java.util.Scanner;

public class Student
{
    int rollno,m1,m2,m3;
    String name;
    int total;
    float average;

    void getdata()
    {
        Scanner scan=new Scanner(System.in);
        System.out.println("nmae");
        name=scan.nextLine();
    }       


//   void Cal()
//   {
       

//   }

   public static void main (String [] args)
        {
           Student r=new Student();
           r.getdata();
           System.out.println("Name:"+r.name);
        }

}