import java.util.Scanner;

class swap2{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number : ");
        int a = sc.nextInt();
        System.out.println("Enter the second number : ");
        int b = sc.nextInt();

        a = b+a;
        b = a-b;
        a = a-b;

        System.out.println("First number : "+ a);
        System.out.println("First number : "+ b);
    }
}