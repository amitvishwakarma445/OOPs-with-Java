package Unit_2;
class Balance{
    double amt = 0;
    synchronized void deposite(int amount){
        System.out.println("your initial balance is : "+amt);
        amt += amount;
        System.out.println("after deposite the balance is : "+amt);
        notify();
    }
    synchronized void withdraw(int amount){
        try {
            wait();
        }catch (Exception ee){
            System.out.println(ee.getMessage());
        }
        System.out.println("your initial balance is : "+amt);
        amt -= amount;
        System.out.println("after withdraw the rest balance is : "+amt);
    }
}
class thread1 extends Thread {
    Balance bb;
    thread1(Balance b){
        bb = b;
    }
    public void run(){
        bb.withdraw(500);
    }

}
class thread2 extends Thread {
    Balance bb;
    thread2(Balance b){
        bb = b;
    }
    public void run(){
        bb.deposite(1000);
    }

}
public class InterCommunicationThread {
    public static void main(String[] args) {
        Balance b = new Balance();
        thread1 t1 = new thread1(b);
        thread2 t2 = new thread2(b);
        t1.start();
        t2.start();
    }

}
