package ca.eecs1022.lab5;

/**
 * Created by user on 4/1/18.
 */
public class Bank
{
    Client[] clients;
    Client not;
    int noc, search;
    double trans, deposit,withdraw;
    final int MAX_NUM_CLIENT = 6;
    String clientName;
    double clientBalance;

    Bank()
    {
        clients = new Client[MAX_NUM_CLIENT];
        noc = 0;
    }
    String addClient(Client cr)
    {
        String name = cr.getName();

        int id = getSearch(name); //Gets the id of that name to if it belongs to the clients array

        if (noc > 5)
        {
            return "Error: Maximum Number of Clients Reached.";
        }

       if(id > -1)


       {
           if (name.equals(clients[id].getName()))
           {
               return "Client " + name + " Already exists.";
           }
       }
        if (cr.getBalance() <= 0)
        {
                return " Non-Positive Initial Balance";
        }
        if(id==-1)
        {
                this.clients[noc] = cr;
                noc++;
                return toString();
        }
       else
        {
            return " ";
        }


    }


    int getSearch(String name) // This is to search the client array to find id by name and -1 means the name was not found.
    {
        for(int i =0 ; i < noc; i ++)
        {
            if(name.equals(clients[i].getName()))
            {
                return i;
            }
        }

        return -1;
    }

    public String toTransaction(String service,String from, String to, double amount)
    {
        if (service.equals("Deposit"))
        {
            return   setDeposit(to,amount);
        }
        if(service.equals("Withdraw"))
        {
            return     setWithdraw(from, amount);
        }
        if(service.equals("Transfer"))
        {
            return    setTransfer(from, to, amount);
        }
      else
        {
            return " ";
        }
    }



    String setDeposit(String name, double amount) // y is the id here
    {
        int y = getSearch(name);
        if (y >= 0)
        {
            if (amount <= 0)
            {
                return "Error: Non-Positive Amount";

            }
            if (amount > 0)
            {

                deposit = clients[y].getBalance() + amount;
                clients[y].setBalance(deposit);

                Transaction transactionDeposited = new Transaction("Deposit", amount); /// Adds to Transaction
                clients[y].addTransaction(transactionDeposited);

                String roundedBalance = String.format("%.2f", clients[y].getBalance()); // rounding the balance

                return "Client " + clients[y].getName() + " (Current balance: $" + roundedBalance + ")" + "\n" +
                        "Transaction Depostited: $" + amount;


            }


        }
        return   "Error: Client " + name + " does not exist.";
    }
    String setWithdraw(String name, double amount)
    {
        int w = getSearch(name);

        if(w >= 0)
        {
            if (amount <= 0)
            {
                return "Error: Non-Positive Amount";

            }
            if( amount > clients[w].getBalance())
            {
                return "Error: Amount too large to withdraw.";
            }
            if( amount > 0 && amount < clients[w].getBalance())
            {
                withdraw = clients[w].getBalance() - amount;

                clients[w].setBalance(withdraw);
                Transaction traWithdraw = new Transaction("Withdraw", amount);

                clients[w].addTransaction(traWithdraw);

                String roundedBalance = String.format("%.2f", clients[w].getBalance());


                return "Client " + clients[w].getName() + "(Current balance: $" + roundedBalance + ")" + "\n" +
                        "Transaction Withdrawn: $" + amount;
            }
        }


            return "Error: Client " + name + " does not exist.";


    }
    String setTransfer(String from, String to, double amount)
    {
        int p1 = getSearch(from);
        int p2 = getSearch(to);
        if (p1 < 0)
        {
            return "Error: From-Client " + from + " does not exist.";
        }
      else  if(p2 < 0)
        {
            return "Error: To-Client " + to + " does not exist.";
        }


        if (p1 >= 0 && p2 >= 0)
        {
           if(amount <= 0)
           {
               return "Error: Non-Positive Amount";
           }
            if(amount >= clients[p1].getBalance()){

                return "Error: Amount too large to transfer.";
            }

            if(amount > 0 && amount <=clients[p1].getBalance() )
            {

                withdraw = clients[p1].getBalance() - amount;

                clients[p1].setBalance(withdraw);

                Transaction tranP1 = new Transaction("Withdrawn", amount);
                clients[p1].addTransaction(tranP1);

                deposit = clients[p2].getBalance() + amount;

                clients[p2].setBalance(deposit);

                Transaction tranP2 = new Transaction("Deposit", amount);
                clients[p2].addTransaction(tranP2);
            }
        }

        return " ";
    }

    String outPutStatement(String name)
    {
        int id = getSearch(name);
        String answer = " ", temp;
        if(clients[id].getNot() <= 0)
        {
            return "No Transaction Made";
        }

        for(int i = 0; i < clients[id].getNot(); i++) //clients[id].getNot() is to get the number of transaction a particular person has made
        {
            temp = clients[id].history[i].toString();

            answer = answer + "\n" + temp;
        }
        String roundedBalance = String.format("%.2f", clients[id].getBalance());
        return" Client " + clients[id].getName() + "(Current balance: $" + roundedBalance + ")" +answer ; // was just answer

    }





    @Override
    public String toString()
    {
        String s = "";

        for(int i =0; i < noc; i++)
        {
            if(this.clients[i] == null)
            {
                s+="null";
            }
            else
            {
                s+= this.clients[i].toString();
            }
        }

        return "Updated Balances of Clients "+"\n"+s;
    }

}
