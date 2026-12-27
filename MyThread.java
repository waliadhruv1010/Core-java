class main extends Thread {

    @Override
    public void run() {

        System.out.println("Thread is executing");

    }
}

public class MyThread {

    public static void main(String[] args) {

        main t1 = new main();

        t1.start();
    }
}