import java.util.Scanner;
public class ifstatements {
    public static void main(String[] args ){
        Scanner sc= new Scanner(System.in);
      
        
        String name;
        int age;
        boolean isStudent;

        System.out.print("enter your name ");
        name =sc.nextLine();

        System.out.print("enter yout age");
        age =sc.nextInt();
       
        System.out.print("are you a student (true/false)");
        isStudent=sc.nextBoolean();
      
      
      
      
      
        // group 1
        if(name.isEmpty()){
            System.out.println(" you did't enter your name");

        }
        else{
            System.out.print("hello"+ name);
        }
        



        // group 2
        
        
        if(age >= 18){
            System.out.println("you are a adult");

        }
        else if(age >=65){
            System.out.println("you are a senior");

        }
        else if(age == 0){
            System.out.println("you are a baby");
        }
        else if(age < 0){
            System.out.println("you have't been born yet!");
        }
        else{
            System.out.println("you are a child");
        }
        if(isStudent){
            System.out.println(" you are a student");
        }

        else{
            System.out.print("you are not a student");
        }
        
        
        
        sc.close();




   
   
   
   
   
   
   
    }


}
