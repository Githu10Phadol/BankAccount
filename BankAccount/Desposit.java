
public class Desposit implements Runnable {
    BankAccount tmp;
    long Value;
    int round;
    public Desposit(BankAccount tmp,long Value, int round){
        this.Value=Value;
        this.tmp=tmp;
        this.round=round;
    }
    @Override
    public void run() {
        for (int i = 0; i < round ; i++) {
            tmp.desposit(Value);
        }
    }
}
