//class Thread5 extends Thread{
//    Thread5(String name){
//        super(name);
//    }
//
//    public void run(){
//        System.out.println("Thread is running..");
//    }
//}

// get name with argument in reference

//class Thread6 implements Runnable {
//    public void run(){}
//}

// to set priority of Thread

//class Thread7 extends Thread{
//    Thread7(String name){
//        super(name);
//    }
//    public void run(){
//        int i =  0;
//        while(i < 50){
//            System.out.println("i am thread and my name is " + getName());
//            i++;
//        }
//    }
//}

//sleep

//class Thread8 extends Thread{
//    public void run(){
//        int i = 0;
//        while(i < 250){
//            System.out.println("i am happy");
//            try {
//                Thread.sleep(20);
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
//
//            i++;
//        }
//    }
//}
//
//class Thread9 extends Thread{
//    public void run(){
//        int i = 0;
//        while(i < 250){
//            System.out.println("i am super");
//            i++;
//        }
//    }
//}

public class ThreadOtherSelf {
//    public static void main(String[] args) {
//        Thread5 t5 = new Thread5("ayush");
//        System.out.println(t5.threadId()+" id of this thread is " + " this is name of thread ");
//    }

//    public static void main(String[] args) {
//
//        Thread6 t6 = new Thread6();
//        Thread m1 = new Thread(t6, "ayush");
//        System.out.println(m1.threadId()+" id of this thread is " + " this is name of thread " + m1.getName());
//
//    }

//    public static void main(String[] args) {
//        Thread7 t7 = new Thread7("mukesh - 1");
//        Thread7 t7_2 = new Thread7("dipak - 2");
//        Thread7 t7_3 = new Thread7("mohan - 3");
//        Thread7 t7_4 = new Thread7("jayesh - 4");
//        Thread7 t7_5 = new Thread7("dalpat - 5");
//
//        t7.setPriority(Thread.MAX_PRIORITY);
//
//        t7.start();
//        t7_2.start();
//        t7_3.start();
//        t7_4.start();
//        t7_5.start();
//
//    }

//    public static void main(String[] args) {
//     Thread8 t8 = new Thread8();
//     Thread9 t9 = new Thread9();
//     t8.start();
//     t9.start();
//    }
}
