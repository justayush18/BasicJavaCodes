class Thread1 extends Thread{
    public void run(){
        int i = 0;
        while(i < 5000){
            System.out.println("i am a ayush");
            i++;
        }
    }
}

class Thread2 extends Thread{
    public void run(){
        int i = 0;
        while(i < 5000){
            System.out.println("i am a jack");
            i++;
        }
    }
}

public class ThreadPracSelf {
    public static void main(String[] args) {
        Thread1 t1 = new Thread1();
        Thread2 t2 = new Thread2();

        t1.start();
        t2.start();
    }
}
