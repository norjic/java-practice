import java.util.Scanner;
public class whileloop {
    public static void main(String[] args ){
    Scanner sc=new Scanner(System.in);

    String response = "";

    while(response.equals("Q")){

        System.out.println(" you playing a game ");
        System.out.println("press the  button for quit the game");
        response = sc.next().toUpperCase();
    }

    System.out.println("you quit the game");
    
    
    
    
    
        sc.close();
    
    }
    
}
