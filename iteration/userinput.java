import java.util.Scanner;

public class userinput {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter your value: ");
        int x= sc.nextInt();
        System.out.println("value enter by user: "+x);
        sc.nextLine();
        System.out.print("enter your name: ");
        String name=sc.nextLine();
        System.out.println("your name is: "+name);
        sc.close();

    }
}
