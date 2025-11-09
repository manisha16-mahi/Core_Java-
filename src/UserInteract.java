import java.util.Scanner;

public class UserInteract {

    public static void main(String[] args) {
      Scanner sc =  new Scanner(System.in);
        System.out.print("Enter your name " );
        String name = sc.nextLine();
        System.out.print("enter your age ");
        int age = sc.nextInt();
        System.out.print("your name is " + name );
        System.out.println(" and your are " + age + " years old");
        sc.close();

    }
}
