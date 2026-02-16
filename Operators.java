package Hello;

public class Operators {
    public static void main(String args[]){
        int a = 2;
        int b = 3;
        
        System.out.println("Arithematic Operators");
        System.out.println(+ a +" "+b );
        System.out.println("Add: "+(a+b));
        System.out.println("Sub: "+(a-b));
        System.out.println("Mul: "+(a*b));
        System.out.println("div: "+(a/b));
        System.out.println("Mod: "+(a%b));

        System.out.println(" ");
        System.out.println("Relational Operators");
        int num1 = 2;
        int num2 = 3;
        System.out.println("num1: " +num1+" "+"num2: "+num2);
        System.out.println("num1 is greater than num2: " + (num1>num2));
        System.out.println("num2 is greater than num1: " +(num1<num2));
        System.out.println("num1 is equal to num2: " +(num1==num2));
        System.out.println("num1 is not equal to num2: " +(num1!=num2));

       System.out.println(" ");
       System.out.println("Assignment Operators: ");
       int x = 3;
       System.out.println(x);
       System.out.println("add: "+(x+=4));
       System.out.println("mul: "+(x*=2));
       System.out.println("div: "+(x/=3));
       System.out.println("sub: "+(x-=1));

       System.out.println(" ");
       System.out.println("Increment & Decrement Operators: ");
       int g = 6;
       System.out.println("Post Increment: "+g++);
       System.out.println("Pre Increment: "+(++g));
       System.out.println("PostDecrement: "+(g--));
       System.out.println("PreDecrement: "+(--g));

       


    }
}
