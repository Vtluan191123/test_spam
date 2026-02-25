package vn.vtluan.test_spam_warehouse;

public class MainTest {

    private final static long N = 1_000L;

    public static void main(String[] args) {


       Thread tr1 = new Thread(()->{
           int sum = 0;
           for(int i=0;i<N;i++){
               try {
                   Thread.sleep(100);
               } catch (InterruptedException e) {
                   throw new RuntimeException(e);
               }
               sum+=i;
           }
           System.out.println("Thread:" + Thread.currentThread().getName() + " sum:" + sum);
       });
       Thread tr2 = new Thread(()->{
           int sum = 0;
           for(int i=0;i<N;i++){
               try {
                   Thread.sleep(100);
               } catch (InterruptedException e) {
                   throw new RuntimeException(e);
               }
               sum+=i;
           }
           System.out.println("Thread:" + Thread.currentThread().getName() + " sum:" + sum);
       });
       Thread tr3 = new Thread(()->{
           int sum = 0;
           for(int i=0;i<N;i++){
               try {
                   Thread.sleep(100);
               } catch (InterruptedException e) {
                   throw new RuntimeException(e);
               }
               sum+=i;
           }
           System.out.println("Thread:" + Thread.currentThread().getName() + " sum:" + sum);
       });

       tr1.start();
       tr2.start();
       tr3.start();


    }
}
