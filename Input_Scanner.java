package Hello;
import java.util.Scanner;
public class Input_Scanner {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        sc.nextLine(); 
        float b = sc.nextFloat();
         sc.nextLine();  
        String str = sc.nextLine();
        sc.nextLine(); 
        char ch = sc.next().charAt(0);
        boolean bool = sc.nextBoolean();
        System.out.println(a);
        System.out.println(b);
        System.out.println(str);
        System.out.println(ch);
        System.out.println(bool);

    }
}
