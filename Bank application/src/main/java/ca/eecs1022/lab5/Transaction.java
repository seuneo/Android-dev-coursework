package ca.eecs1022.lab5;

/**
 * Created by user on 5/8/18.
 */
public class Transaction
{
    String type;
    double amount;

    Transaction (String t, double a)
    {
        this.type = t;
        this.amount =a;
    }

    String getType()
    {
        return type;
    }
    double getAmount()
    {
        return amount;
    }

    @Override
    public String toString()
    {
        return "Transaction " + getType() + " Amount: $" + getAmount() ;
    }
}
