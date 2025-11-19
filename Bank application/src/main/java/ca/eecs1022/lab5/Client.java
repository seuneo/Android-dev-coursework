package ca.eecs1022.lab5;

/**
 * Created by user on 4/1/18.
 */
public class Client
{

    String name;
    double balance, roundOff;
    int not;
    Bank bank;

    Transaction[] history;

    public Client(String n, double b)
    {
        this.name =n;
        this.balance = b;
        history = new Transaction[6];

    }
    void addTransaction(Transaction trc)
    {
        this.history[not] = trc;
        not++;

    }
    public int getNot()
    {
        return not;
    }
    public void setBalance(double balance)
    {

        this.balance = balance;
    }

    public String getName()
    {

        return name;
    }

    public double getBalance()
    {
     //  roundOff = Math.round(balance*100)/100;
        return balance;
    }

    @Override
    public String toString()
    {
        String roundedBalance = String.format("%.2f", getBalance());
        return this.name + ":$" + roundedBalance + "\n";
    }
}
