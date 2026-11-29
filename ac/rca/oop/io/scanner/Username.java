package ac.rca.oop.io.scanner;
import java.util.Scanner;

public class Username {
    public static void main(String[] args){
        Scanner myObj = new Scanner(System.in);
        System.out.println("Enter your username: ");

        String username = myObj.nextLine();
        System.out.println("Username is: "+ username);
    }
}
