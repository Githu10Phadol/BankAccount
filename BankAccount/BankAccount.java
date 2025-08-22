public class BankAccount{
    private long balance;
    public synchronized void desposit(long amount){
        balance =balance+amount;       
    }
    public synchronized void withdraw(long amount){
        if(balance>amount)
        balance=balance-amount;
    }
    public long getBalance(){
        return this.balance;
    }

}