import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a name: ");
        String name = sc.nextLine();

        System.out.print(" enter your age");
        int age =sc.nextInt();

        System.out.print("enter your mark");
        double mark =sc.nextDouble();

        System.out.println("enter your  grade");
        char grade =sc.next().charAt(0);

        System.out.println("your name is "+ name);
        System.out.println("your age is "+age);
        System.out.println("your mark is "+ mark);
        System.out.println("your grade is "+grade);





         
         sc.close();


       





    }
}
  