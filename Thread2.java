class MyTask implements Runnable{
    @Override
    public void run(){
        System.out.println("Tadk is executing");
    }

}

class Thread2{
    public static void main(String[] args){
        MyTask task = new MyTask();
        Thread t1 = new Thread(task);
        t1.start();
    }
}