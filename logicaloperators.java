import java.util.Scanner;
public class logicaloperators {
    public static void main(String[] args) {
    
    Scanner sc= new Scanner(System.in);

    String username;

    System.out.print("Enter your name ");
    username =sc.nextLine();

    if(username.length()<4 || username.length()>12){
        System.out.println("username must be between 4-12 charcters");

    }
    else if(username.contains(" ") || username.contains("-")){
        System.out.println("username not contains spaces or underscore ");

    }
    else{
        System.out.println("welcome"+ username);
    }

    
    
    
    }

}
