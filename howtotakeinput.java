import java.util.Scanner;
public class howtotakeinput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // creates a scanner object
        System.out.println("Enter your name");
        String name = sc.nextLine();  //here nextline is for name with spaces
        System.out.println("Your name is "+name);

    }

}
