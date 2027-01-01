import java.util.Scanner;
public class even {
       public static void main(String[] args ){
        Scanner sc =new Scanner(System.in)  ;
        
      
      System.out.println("enter your java mark");
     int java =sc.nextInt();

     System.out.println("enter your english mark");
     int english =sc.nextInt();

     System.out.println("enter your chemistry mark");
   int  chemistry =sc.nextInt();

      int total = java + english + chemistry;

       double percentage = (total * 300.0)/100;

      if(percentage >=40 && java >= 33 && english >= 33 && chemistry >=33){
            System.out.println("you pass");
      }
else{
      System.out.println("you failed");
}

          
          sc.close();

             }
        
        }
         