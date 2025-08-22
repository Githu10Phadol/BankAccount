
import java.util.ArrayList;

public class BankTest  {
    public static void main(String[] args) {
        BankAccount a = new BankAccount();
        ArrayList<Thread> t = new ArrayList<>();
        int NUM_DEPOSITER=3;
        int NUM_WITHDRAWER=0;
        int Value =100;
        int Round =10000;
        // create คนฝาก
        for(int i=0 ; i<NUM_DEPOSITER;i++){
            Thread x =new Thread(new Desposit(a, Value, Round));
            t.add(x);

        }
        // run section
        for(Thread thread: t){
            thread.start();
        }
        // run and done
        try{
            for(Thread thread :t){
                thread.join();
            }
                
            
        }catch(Exception e){
            System.out.println(e);
        }
        System.out.println("Excepted balance :"+(NUM_DEPOSITER-NUM_WITHDRAWER)*Value*Round);
        System.out.println("Final balance :"+a.getBalance());
    }
    
}
