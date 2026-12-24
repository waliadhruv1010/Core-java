import java.util.Scanner;
class time{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int sec = sc.nextInt();

        double hours = sec/3600;
        double minute = (sec%3600)/60;
        double remainingtime = sec%60;

        System.out.println(hours+" Hour "+minute+" minutes "+remainingtime+" remaining time");


    }
}