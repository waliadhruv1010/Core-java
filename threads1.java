class threads1{
    public static void main(String[] args) throws InterruptedException {

        Thread t  = new Thread(() ->{
            System.out.println("Thread is running");
        });

        System.out.println(t.getState());

        t.start();

        t.join();

        System.out.println(t.getState());
        
    }
}