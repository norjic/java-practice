import java.util.Scanner;
import java.util.Random;

public class guessgame {
     public static void main(String[]args){
        Scanner sc =new Scanner(System.in);
        Random random=new Random();
          
        int guess;
        int attempts = 0;
        int randomnumber= random.nextInt(1,21);

     System.out.println(" play number guess game");
     System.out.println("number between 1-20");
     do{
        System.out.print("Enter your guess number: ");
        guess =sc.nextInt();
        attempts++;

        if(guess < randomnumber){
            System.out.println("high");
        }
        else if(guess > randomnumber){
            System.out.println("low");
        }
        else{
            System.out.println("you won");
        }


     }while(guess !=randomnumber);
     
     System.out.println("total attempts: "+ attempts);
     
     
     sc.close();

     }
}
