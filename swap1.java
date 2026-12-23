import java.util.Scanner;

class swap1{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number : ");
        int a = sc.nextInt();
        System.out.println("Enter the Second number : ");
        int b = sc.nextInt();
        int c = a ;
        a=b;
        b=c;
        System.out.println("a " + a);
        System.out.println("b " + b);

    }
}